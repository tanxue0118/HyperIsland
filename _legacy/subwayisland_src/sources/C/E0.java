package C;

import M.C0089b;
import android.os.Trace;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class E0 extends w1.j implements v1.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ G0 f285e;
    public final /* synthetic */ p023j.D f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p023j.D f286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f287h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f288i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p023j.D f289j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ List f290k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p023j.D f291l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Set f292m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E0(G0 g0, p023j.D d2, p023j.D d3, List list, List list2, p023j.D d4, List list3, p023j.D d5, Set set) {
        super(1);
        this.f285e = g0;
        this.f = d2;
        this.f286g = d3;
        this.f287h = list;
        this.f288i = list2;
        this.f289j = d4;
        this.f290k = list3;
        this.f291l = d5;
        this.f292m = set;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0171  */
    /* JADX WARN: Code duplicated, block: B:110:0x0182  */
    /* JADX WARN: Code duplicated, block: B:113:0x018e A[Catch: all -> 0x01b4, Exception -> 0x01b6, TryCatch #4 {Exception -> 0x01b6, blocks: (B:108:0x0179, B:111:0x0183, B:113:0x018e, B:115:0x019c, B:117:0x01a4), top: B:230:0x0179, outer: #11 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x019c A[Catch: all -> 0x01b4, Exception -> 0x01b6, TryCatch #4 {Exception -> 0x01b6, blocks: (B:108:0x0179, B:111:0x0183, B:113:0x018e, B:115:0x019c, B:117:0x01a4), top: B:230:0x0179, outer: #11 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x01a4 A[Catch: all -> 0x01b4, Exception -> 0x01b6, TRY_LEAVE, TryCatch #4 {Exception -> 0x01b6, blocks: (B:108:0x0179, B:111:0x0183, B:113:0x018e, B:115:0x019c, B:117:0x01a4), top: B:230:0x0179, outer: #11 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:130:0x01ca A[LOOP:2: B:111:0x0183->B:130:0x01ca, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:137:0x01e6 A[Catch: all -> 0x00d8, TryCatch #12 {all -> 0x00d8, blocks: (B:29:0x0067, B:30:0x006c, B:40:0x008a, B:41:0x008b, B:42:0x0091, B:44:0x0098, B:47:0x00a3, B:61:0x00d4, B:70:0x00f1, B:102:0x0168, B:99:0x0158, B:106:0x0173, B:131:0x01cd, B:137:0x01e6, B:138:0x01e8, B:140:0x01ec, B:141:0x01ed, B:144:0x0201, B:145:0x0202, B:135:0x01e2, B:136:0x01e5, B:134:0x01dd, B:103:0x016d, B:104:0x0170, B:68:0x00ed, B:69:0x00f0, B:66:0x00e5, B:208:0x02f3, B:162:0x0231, B:164:0x023a, B:190:0x02a4, B:192:0x02aa, B:193:0x02ad, B:195:0x02b3, B:196:0x02be, B:198:0x02c4, B:199:0x02d1, B:204:0x02db, B:166:0x0242, B:167:0x0244, B:189:0x02a3, B:205:0x02e7, B:206:0x02e8, B:212:0x02fb, B:213:0x02fe, B:214:0x02ff, B:215:0x0300, B:31:0x006d, B:33:0x0073, B:34:0x0076, B:39:0x0085, B:168:0x0245, B:170:0x0250, B:172:0x025c, B:174:0x0262, B:177:0x0269, B:178:0x026c, B:180:0x0274, B:182:0x0280, B:184:0x0286, B:187:0x0296, B:186:0x028e, B:188:0x029a, B:50:0x00aa, B:52:0x00b1, B:57:0x00c1, B:59:0x00c8, B:108:0x0179, B:111:0x0183, B:113:0x018e, B:115:0x019c, B:117:0x01a4, B:133:0x01d1, B:146:0x0203, B:148:0x020a, B:150:0x0212, B:152:0x0218, B:157:0x0223, B:207:0x02e9, B:65:0x00db, B:73:0x00ff, B:76:0x010b, B:84:0x0131, B:101:0x015c, B:139:0x01e9), top: B:244:0x0067, inners: #0, #3, #5, #10, #11, #13, #14, #16, #17 }] */
    /* JADX WARN: Code duplicated, block: B:230:0x0179 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x00ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x01e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x01cd A[EDGE_INSN: B:257:0x01cd->B:131:0x01cd BREAK  A[LOOP:2: B:111:0x0183->B:130:0x01ca], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x01cd A[EDGE_INSN: B:258:0x01cd->B:131:0x01cd BREAK  A[LOOP:2: B:111:0x0183->B:130:0x01ca], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x0158 A[EDGE_INSN: B:260:0x0158->B:99:0x0158 BREAK  A[LOOP:4: B:76:0x010b->B:95:0x014d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x0158 A[EDGE_INSN: B:261:0x0158->B:99:0x0158 BREAK  A[LOOP:4: B:76:0x010b->B:95:0x014d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x010a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0118  */
    /* JADX WARN: Code duplicated, block: B:81:0x0126  */
    /* JADX WARN: Code duplicated, block: B:83:0x012e  */
    /* JADX WARN: Code duplicated, block: B:94:0x014b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x014d A[LOOP:4: B:76:0x010b->B:95:0x014d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x0156  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [int] */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r10v4, types: [int] */
    /* JADX WARN: Type inference failed for: r10v5, types: [int] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [int] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v4, types: [int] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [int] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.List] */
    @Override // v1.c
    public final Object j(Object obj) {
        boolean zU;
        p023j.D d2;
        p023j.D d3;
        Object[] objArr;
        long[] jArr;
        int length;
        int i2;
        long j2;
        int i3;
        long j3;
        int i4;
        Object[] objArr2;
        long[] jArr2;
        int length2;
        int i5;
        long j4;
        int i6;
        long j5;
        int i7;
        boolean z2;
        long jLongValue = ((Number) obj).longValue();
        G0 g0 = this.f285e;
        synchronized (g0.f308b) {
            zU = g0.u();
        }
        boolean z3 = false;
        if (zU) {
            G0 g2 = this.f285e;
            Trace.beginSection("Recomposer:animation");
            try {
                g2.f307a.e(jLongValue);
                synchronized (M.p.f1419b) {
                    p023j.D d4 = ((C0089b) M.p.f1425i.get()).f1386h;
                    z2 = d4 != null && d4.h();
                }
                if (z2) {
                    M.p.a();
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        G0 g3 = this.f285e;
        p023j.D d5 = this.f;
        p023j.D d6 = this.f286g;
        ?? r2 = this.f287h;
        List list = this.f288i;
        p023j.D d7 = this.f289j;
        ?? r14 = this.f290k;
        p023j.D d8 = this.f291l;
        Set set = this.f292m;
        Trace.beginSection("Recomposer:recompose");
        try {
            G0.q(g3);
            synchronized (g3.f308b) {
                try {
                    E.d dVar = g3.f313h;
                    int i8 = dVar.f;
                    if (i8 > 0) {
                        Object[] objArr3 = dVar.f706d;
                        int i9 = 0;
                        do {
                            r2.add((C0045x) objArr3[i9]);
                            i9++;
                        } while (i9 < i8);
                    }
                    g3.f313h.g();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            d5.b();
            d6.b();
            while (true) {
                if (r2.isEmpty() && list.isEmpty()) {
                    break;
                }
                boolean z4 = z3;
                p023j.D d9 = d5;
                try {
                    try {
                        int size = r2.size();
                        for (?? r7 = z4; r7 < size; r7++) {
                            C0045x c0045x = (C0045x) r2.get(r7);
                            d2 = d9;
                            try {
                                C0045x c0045xP = G0.p(g3, c0045x, d2);
                                if (c0045xP != null) {
                                    r14.add(c0045xP);
                                }
                                d6.a(c0045x);
                                d9 = d2;
                            } catch (Exception e2) {
                                e = e2;
                                G0.A(g3, e, true, 2);
                                F0.m(g3, r2, list, r14, d7, d8, d2, d6);
                                r2.clear();
                                Trace.endSection();
                                return p025j1.l.f3281a;
                            }
                        }
                        d5 = d9;
                        r2.clear();
                        if (d5.h() || g3.f313h.k()) {
                            synchronized (g3.f308b) {
                                try {
                                    ?? W2 = g3.w();
                                    int size2 = W2.size();
                                    for (?? r10 = z4; r10 < size2; r10++) {
                                        C0045x c0045x2 = (C0045x) W2.get(r10);
                                        if (!d6.c(c0045x2) && c0045x2.q(set)) {
                                            r2.add(c0045x2);
                                        }
                                    }
                                    E.d dVar2 = g3.f313h;
                                    int i10 = dVar2.f;
                                    boolean z5 = z4;
                                    ?? r11 = z5;
                                    ?? r12 = z5;
                                    while (r12 < i10) {
                                        C0045x c0045x3 = (C0045x) dVar2.f706d[r12];
                                        if (!d6.c(c0045x3) && !r2.contains(c0045x3)) {
                                            r2.add(c0045x3);
                                            r11++;
                                        } else if (r11 > 0) {
                                            Object[] objArr4 = dVar2.f706d;
                                            objArr4[r12 - r11] = objArr4[r12];
                                        }
                                        r12++;
                                        r11 = r11;
                                    }
                                    ?? r13 = i10 - r11;
                                    p028k1.k.f0(dVar2.f706d, r13, i10);
                                    dVar2.f = r13;
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                            }
                        }
                        if (r2.isEmpty()) {
                            try {
                                F0.n(list, g3);
                                while (!list.isEmpty()) {
                                    List listY = g3.y(list, d5);
                                    d7.getClass();
                                    for (Object obj2 : listY) {
                                        d7.f2939b[d7.d(obj2)] = obj2;
                                    }
                                    F0.n(list, g3);
                                }
                            } catch (Exception e3) {
                                G0.A(g3, e3, true, 2);
                                F0.m(g3, r2, list, r14, d7, d8, d5, d6);
                            }
                        }
                        z3 = false;
                    } catch (Exception e4) {
                        e = e4;
                        d2 = d9;
                    }
                } catch (Throwable th4) {
                    r2.clear();
                    throw th4;
                }
                Trace.endSection();
                return p025j1.l.f3281a;
            }
            if (r14.isEmpty()) {
                if (d7.h()) {
                    d8.i(d7);
                    objArr = d7.f2939b;
                    jArr = d7.f2938a;
                    length = jArr.length - 2;
                    if (length >= 0) {
                        i2 = 0;
                        while (true) {
                            j2 = jArr[i2];
                            d3 = d5;
                            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                if (i2 != length) {
                                    break;
                                    break;
                                }
                                i2++;
                                d5 = d3;
                            } else {
                                i3 = 8 - ((~(i2 - length)) >>> 31);
                                j3 = j2;
                                for (i4 = 0; i4 < i3; i4++) {
                                    if ((j3 & 255) < 128) {
                                        ((C0045x) objArr[(i2 << 3) + i4]).f();
                                    }
                                    j3 >>= 8;
                                }
                                if (i3 == 8) {
                                    break;
                                    break;
                                }
                                if (i2 != length) {
                                    break;
                                    break;
                                }
                                i2++;
                                d5 = d3;
                            }
                        }
                    } else {
                        d3 = d5;
                    }
                    d7.b();
                } else {
                    d3 = d5;
                }
                if (d8.h()) {
                    objArr2 = d8.f2939b;
                    jArr2 = d8.f2938a;
                    length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        i5 = 0;
                        while (true) {
                            j4 = jArr2[i5];
                            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                i6 = 8 - ((~(i5 - length2)) >>> 31);
                                j5 = j4;
                                for (i7 = 0; i7 < i6; i7++) {
                                    if ((j5 & 255) < 128) {
                                        ((C0045x) objArr2[(i5 << 3) + i7]).g();
                                    }
                                    j5 >>= 8;
                                }
                                if (i6 == 8) {
                                    break;
                                    break;
                                }
                            }
                            if (i5 != length2) {
                                break;
                                break;
                            }
                            i5++;
                        }
                    }
                    d8.b();
                    synchronized (g3.f308b) {
                        g3.t();
                        M.p.k().m();
                        d6.b();
                        d3.b();
                        g3.f319n = null;
                    }
                } else {
                    synchronized (g3.f308b) {
                        g3.t();
                        M.p.k().m();
                        d6.b();
                        d3.b();
                        g3.f319n = null;
                    }
                }
            } else {
                try {
                    try {
                        int size3 = r14.size();
                        for (?? r5 = z3; r5 < size3; r5++) {
                            d8.a((C0045x) r14.get(r5));
                        }
                        int size4 = r14.size();
                        for (?? r6 = z3; r6 < size4; r6++) {
                            ((C0045x) r14.get(r6)).d();
                        }
                        r14.clear();
                        if (d7.h()) {
                            try {
                                try {
                                    d8.i(d7);
                                    objArr = d7.f2939b;
                                    jArr = d7.f2938a;
                                    length = jArr.length - 2;
                                    if (length >= 0) {
                                        i2 = 0;
                                        while (true) {
                                            j2 = jArr[i2];
                                            d3 = d5;
                                            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                if (i2 != length) {
                                                    break;
                                                    break;
                                                }
                                                i2++;
                                                d5 = d3;
                                            } else {
                                                i3 = 8 - ((~(i2 - length)) >>> 31);
                                                j3 = j2;
                                                while (i4 < i3) {
                                                    if ((j3 & 255) < 128) {
                                                        try {
                                                            ((C0045x) objArr[(i2 << 3) + i4]).f();
                                                        } catch (Exception e5) {
                                                            e = e5;
                                                            G0.A(g3, e, false, 6);
                                                            F0.m(g3, r2, list, r14, d7, d8, d3, d6);
                                                            d7.b();
                                                            Trace.endSection();
                                                            return p025j1.l.f3281a;
                                                        }
                                                    }
                                                    j3 >>= 8;
                                                }
                                                if (i3 == 8) {
                                                    break;
                                                }
                                                if (i2 != length) {
                                                    break;
                                                }
                                                i2++;
                                                d5 = d3;
                                            }
                                        }
                                    } else {
                                        d3 = d5;
                                    }
                                    d7.b();
                                } catch (Exception e6) {
                                    e = e6;
                                    d3 = d5;
                                }
                            } catch (Throwable th5) {
                                d7.b();
                                throw th5;
                            }
                        } else {
                            d3 = d5;
                        }
                        if (d8.h()) {
                            try {
                                try {
                                    objArr2 = d8.f2939b;
                                    jArr2 = d8.f2938a;
                                    length2 = jArr2.length - 2;
                                    if (length2 >= 0) {
                                        i5 = 0;
                                        while (true) {
                                            j4 = jArr2[i5];
                                            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                i6 = 8 - ((~(i5 - length2)) >>> 31);
                                                j5 = j4;
                                                while (i7 < i6) {
                                                    if ((j5 & 255) < 128) {
                                                        ((C0045x) objArr2[(i5 << 3) + i7]).g();
                                                    }
                                                    j5 >>= 8;
                                                }
                                                if (i6 == 8) {
                                                    break;
                                                }
                                            }
                                            if (i5 != length2) {
                                                break;
                                            }
                                            i5++;
                                        }
                                    }
                                    d8.b();
                                    synchronized (g3.f308b) {
                                        g3.t();
                                    }
                                    M.p.k().m();
                                    d6.b();
                                    d3.b();
                                    g3.f319n = null;
                                } catch (Exception e7) {
                                    G0.A(g3, e7, false, 6);
                                    F0.m(g3, r2, list, r14, d7, d8, d3, d6);
                                    d8.b();
                                }
                            } catch (Throwable th6) {
                                d8.b();
                                throw th6;
                            }
                        } else {
                            synchronized (g3.f308b) {
                                g3.t();
                                M.p.k().m();
                                d6.b();
                                d3.b();
                                g3.f319n = null;
                            }
                        }
                    } catch (Exception e8) {
                        G0.A(g3, e8, z3, 6);
                        F0.m(g3, r2, list, r14, d7, d8, d5, d6);
                        r14.clear();
                    }
                } catch (Throwable th7) {
                    r14.clear();
                    throw th7;
                }
            }
            Trace.endSection();
            return p025j1.l.f3281a;
        } catch (Throwable th8) {
            Trace.endSection();
            throw th8;
        }
    }
}
