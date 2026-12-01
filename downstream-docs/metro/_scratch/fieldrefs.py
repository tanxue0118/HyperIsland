"""按字段名反查读写点：扫描所有 dex 的 code item，解析 iget/iput/sget/sput，
输出 字段名 -> 方法(owner.name proto)。

用法: py -3 fieldrefs.py <dexdir|dex> <字段名正则>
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
            e = d.index(b'\x00', p)
            self.strings.append(d[p:e].decode('utf-8', 'replace'))

        self.types = []
        for i in range(self.n_type):
            idx = struct.unpack_from('<I', d, self.off_type + i * 4)[0]
            self.types.append(self.strings[idx])

        self.protos = []
        for i in range(self.n_proto):
            _, ret, poff = struct.unpack_from('<III', d, self.off_proto + i * 12)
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
            sf, p = uleb(self.d, p)
            inf, p = uleb(self.d, p)
            direct, p = uleb(self.d, p)
            virtual, p = uleb(self.d, p)
            for _ in range(sf + inf):
                _, p = uleb(self.d, p)
                _, p = uleb(self.d, p)
            for count in (direct, virtual):
                midx = 0
                for i in range(count):
                    diff, p = uleb(self.d, p)
                    midx = midx + diff if i > 0 else diff
                    _, p = uleb(self.d, p)
                    code_off, p = uleb(self.d, p)
                    if code_off:
                        yield (c['name'], midx, code_off)


IGET = set(range(0x52, 0x59))
IPUT = set(range(0x59, 0x60))
SGET = set(range(0x60, 0x67))
SPUT = set(range(0x67, 0x6e))


def code_field_refs(dex, code_off):
    d = dex.d
    out = set()
    try:
        insns_size = struct.unpack_from('<I', d, code_off + 12)[0]
        p = code_off + 16
        end = p + insns_size * 2
    except Exception:
        return out
    while p < end:
        u = struct.unpack_from('<H', d, p)[0]
        op = u & 0xff
        if op in IGET or op in IPUT or op in SGET or op in SPUT:
            out.add(struct.unpack_from('<H', d, p + 2)[0])
            p += 4
        elif u == 0x0100 or u == 0x0200:
            size = struct.unpack_from('<H', d, p + 2)[0]
            p += size * 2
        elif u == 0x0300:
            w = struct.unpack_from('<H', d, p + 2)[0]
            cnt = struct.unpack_from('<H', d, p + 4)[0]
            p += 4 + w * cnt * 2
        elif op in (0x6e, 0x6f, 0x70, 0x71, 0x72, 0x74, 0x75, 0x76, 0x77, 0x78):
            p += 6
        elif op in (0x1a, 0x1c, 0x20, 0x22, 0x23):
            p += 4
        elif op == 0x1b:
            p += 4
        else:
            p += 2
    return out


def dex_files(target):
    if os.path.isdir(target):
        for n in sorted(os.listdir(target)):
            if n.endswith('.dex'):
                yield n, os.path.join(target, n)
    else:
        yield os.path.basename(target), target


def main():
    target = sys.argv[1]
    rx = re.compile(sys.argv[2])
    for name, path in dex_files(target):
        dex = Dex(open(path, 'rb').read())
        want = {}
        for i, (cn, fn, ft) in enumerate(dex.fields):
            if rx.search(fn):
                want[i] = (cn, fn, ft)
        if not want:
            continue
        for cname, midx, code_off in dex.iter_methods_with_code():
            refs = code_field_refs(dex, code_off)
            for i in refs:
                if i in want:
                    cn, mn, pr = dex.methods[midx]
                    print('%s\t%s . %s%s\t%s . %s : %s' % (
                        name, cn, mn, pr, want[i][0], want[i][1], want[i][2]))


main()
