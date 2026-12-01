"""AMap dex scanner (read-only helper, lives under docs\\metro\\_scratch).

用法:
  py -3 amap_scan.py strings <dex|dir> <regex>            # 列出命中的字符串常量
  py -3 amap_scan.py classes <dex|dir> <regex>            # 列出命中的已定义类 (L...;)
  py -3 amap_scan.py refs    <dex|dir> <regex>            # 命中字符串被哪些 类->方法 引用
  py -3 amap_scan.py members <dex|dir> <regex>            # 命中字段名/方法名属于哪些类 (字段/方法名正则)
  py -3 amap_scan.py callers <dex|dir> <methodname-regex> # 哪些方法调用了这些方法名

flags: --limit N  (default 400)  --full (打印完整方法原型)
"""
import os
import re
import struct
import sys


def uleb(d, p):
    l = 0
    s = 0
    while True:
        b = d[p]
        p += 1
        l |= (b & 0x7f) << s
        s += 7
        if b < 0x80:
            return l, p


class Dex:
    def __init__(self, d):
        self.d = d
        (self.n_str, self.off_str) = struct.unpack_from('<II', d, 0x38)
        (self.n_type, self.off_type) = struct.unpack_from('<II', d, 0x40)
        (self.n_proto, self.off_proto) = struct.unpack_from('<II', d, 0x48)
        (self.n_field, self.off_field) = struct.unpack_from('<II', d, 0x50)
        (self.n_method, self.off_method) = struct.unpack_from('<II', d, 0x58)
        (self.n_class, self.off_class) = struct.unpack_from('<II', d, 0x60)

        self.strings = []
        for i in range(self.n_str):
            o = struct.unpack_from('<I', d, self.off_str + i * 4)[0]
            l, p = uleb(d, o)
            self.strings.append(d[p:p + l].decode('utf-8', 'replace'))

        self.types = []
        for i in range(self.n_type):
            idx = struct.unpack_from('<I', d, self.off_type + i * 4)[0]
            self.types.append(self.strings[idx])

        self.protos = []
        for i in range(self.n_proto):
            shorty, ret, poff = struct.unpack_from('<III', d, self.off_proto + i * 12)
            params = []
            if poff:
                n = struct.unpack_from('<I', d, poff)[0]
                for j in range(n):
                    t = struct.unpack_from('<H', d, poff + 4 + j * 2)[0]
                    params.append(self.types[t])
            self.protos.append('(%s)%s' % (''.join(params), self.types[ret]))

        self.methods = []
        for i in range(self.n_method):
            cls, proto, name = struct.unpack_from('<HHI', d, self.off_method + i * 8)
            self.methods.append((self.types[cls], self.strings[name], self.protos[proto]))

        self.fields = []
        for i in range(self.n_field):
            cls, typ, name = struct.unpack_from('<HHI', d, self.off_field + i * 8)
            self.fields.append((self.types[cls], self.strings[name], self.types[typ]))

        self.classes = []
        for i in range(self.n_class):
            vals = struct.unpack_from('<IIIIIIII', d, self.off_class + i * 32)
            self.classes.append(dict(name=self.types[vals[0]], data_off=vals[6]))

    def iter_methods_with_code(self):
        for c in self.classes:
            off = c['data_off']
            if off == 0:
                continue
            p = off
            static_fields, p = uleb(self.d, p)
            inst_fields, p = uleb(self.d, p)
            direct, p = uleb(self.d, p)
            virtual, p = uleb(self.d, p)
            for _ in range(static_fields + inst_fields):
                _, p = uleb(self.d, p)
                _, p = uleb(self.d, p)
            for count in (direct, virtual):
                midx = 0
                for i in range(count):
                    diff, p = uleb(self.d, p)
                    midx = midx + diff if i > 0 else diff
                    acc, p = uleb(self.d, p)
                    code_off, p = uleb(self.d, p)
                    if code_off:
                        yield (c['name'], midx, code_off)


def code_consts(dex, code_off):
    """返回 (const_string 索引集合, const-class/type 索引集合, invoke method 索引集合)"""
    d = dex.d
    strs = set()
    types = set()
    mths = set()
    try:
        insns_size = struct.unpack_from('<I', d, code_off + 12)[0]
        p = code_off + 16
        end = p + insns_size * 2
    except Exception:
        return strs, types, mths
    while p < end:
        u = struct.unpack_from('<H', d, p)[0]
        op = u & 0xff
        if op == 0x1a:
            strs.add(struct.unpack_from('<H', d, p + 2)[0])
            p += 4
        elif op == 0x1b:
            strs.add(struct.unpack_from('<I', d, p + 2)[0])
            p += 4
        elif op == 0x1c:  # const-class
            types.add(struct.unpack_from('<H', d, p + 2)[0])
            p += 4
        elif op in (0x6e, 0x6f, 0x70, 0x71, 0x72):  # invoke-*
            m = struct.unpack_from('<H', d, p + 2)[0]
            mths.add(m)
            p += 6
        elif op in (0x74, 0x75, 0x76, 0x77, 0x78):  # invoke-*/range
            m = struct.unpack_from('<H', d, p + 2)[0]
            mths.add(m)
            p += 6
        elif u == 0x0100 or u == 0x0200:
            size = struct.unpack_from('<H', d, p + 2)[0]
            p += size * 2
        elif u == 0x0300:
            w = struct.unpack_from('<H', d, p + 2)[0]
            cnt = struct.unpack_from('<H', d, p + 4)[0]
            p += 4 + w * cnt * 2
        else:
            p += 2
    return strs, types, mths


def dex_files(target):
    if os.path.isdir(target):
        for n in sorted(os.listdir(target)):
            if n.endswith('.dex'):
                yield n, os.path.join(target, n)
    else:
        yield os.path.basename(target), target


def short(t):
    return t


def main():
    args = [a for a in sys.argv[1:]]
    limit = 400
    full = False
    if '--limit' in args:
        i = args.index('--limit')
        limit = int(args[i + 1])
        del args[i:i + 2]
    if '--full' in args:
        full = True
        args.remove('--full')
    mode, target, pat = args[0], args[1], args[2]
    rx = re.compile(pat)

    for name, path in dex_files(target):
        dex = Dex(open(path, 'rb').read())
        hdr = '===== %s =====' % name
        out = []
        if mode == 'strings':
            for s in dex.strings:
                if rx.search(s):
                    out.append(repr(s))
        elif mode == 'classes':
            seen = set()
            for c in dex.classes:
                n = c['name']
                if n in seen:
                    continue
                seen.add(n)
                if rx.search(n):
                    out.append(n)
        elif mode == 'members':
            for (cn, mn, ft) in dex.fields:
                if rx.search(mn):
                    out.append('F %s . %s : %s' % (cn, mn, ft))
            for (cn, mn, pr) in dex.methods:
                if rx.search(mn):
                    out.append('M %s . %s %s' % (cn, mn, pr))
        elif mode == 'refs':
            want = {}
            for i, s in enumerate(dex.strings):
                if rx.search(s):
                    want[i] = s
            for cname, midx, code_off in dex.iter_methods_with_code():
                ss, _, _ = code_consts(dex, code_off)
                for i in ss:
                    if i in want:
                        cn, mn, pr = dex.methods[midx]
                        out.append('[%r] %s . %s %s' % (want[i], cn, mn, pr))
        elif mode == 'callers':
            wantm = {}
            for i, (cn, mn, pr) in enumerate(dex.methods):
                if rx.search(mn):
                    wantm.setdefault(mn, set()).add(pr)
            for cname, midx, code_off in dex.iter_methods_with_code():
                _, _, ms = code_consts(dex, code_off)
                for m in ms:
                    cn, mn, pr = dex.methods[m]
                    if mn in wantm:
                        cn2, mn2, pr2 = dex.methods[midx]
                        out.append('call-> %s . %s%s   from %s . %s %s' % (cn, mn, pr, cn2, mn2, pr2))
        else:
            print('unknown mode')
            return
        if out:
            print(hdr)
            for line in out[:limit]:
                print(line)
            if len(out) > limit:
                print('... (%d total, truncated to %d)' % (len(out), limit))


main()
