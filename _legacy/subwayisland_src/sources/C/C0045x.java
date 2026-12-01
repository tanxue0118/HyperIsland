package C;

import D.C0051a;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: C.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0045x implements InterfaceC0037t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC0039u f558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final A0.o f559e;
    public final AtomicReference f = new AtomicReference(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f560g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p023j.C f561h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final M0 f562i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final A0.i f563j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p023j.D f564k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p023j.D f565l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final A0.i f566m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0051a f567n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0051a f568o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final A0.i f569p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public A0.i f570q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f571r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final B f572s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final r f573t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f574u;

    public C0045x(AbstractC0039u abstractC0039u, A0.o oVar) {
        this.f558d = abstractC0039u;
        this.f559e = oVar;
        p023j.C c2 = new p023j.C(new p023j.D());
        this.f561h = c2;
        M0 m2 = new M0();
        if (abstractC0039u.c()) {
            m2.f369m = new p023j.s();
        }
        if (abstractC0039u.e()) {
            m2.b();
        }
        this.f562i = m2;
        this.f563j = new A0.i(4);
        this.f564k = new p023j.D();
        this.f565l = new p023j.D();
        this.f566m = new A0.i(4);
        C0051a c0051a = new C0051a();
        this.f567n = c0051a;
        C0051a c0051a2 = new C0051a();
        this.f568o = c0051a2;
        this.f569p = new A0.i(4);
        this.f570q = new A0.i(4);
        B b2 = new B();
        b2.f270a = false;
        this.f572s = b2;
        r rVar = new r(oVar, abstractC0039u, m2, c2, c0051a, c0051a2, this);
        abstractC0039u.k(rVar);
        this.f573t = rVar;
        boolean z2 = abstractC0039u instanceof G0;
        K.a aVar = AbstractC0018j.f469a;
    }

    public final void a() {
        this.f.set(null);
        this.f567n.f611a.a0();
        this.f568o.f611a.a0();
        p023j.C c2 = this.f561h;
        if (c2.f2936d.g()) {
            return;
        }
        new ArrayList();
        new ArrayList();
        new ArrayList();
        new ArrayList();
        if (c2.f2936d.g()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = c2.iterator();
            while (((D1.h) ((D1.e) it).f688e).hasNext()) {
                H0 h2 = (H0) ((D1.h) ((D1.e) it).f688e).next();
                ((D1.e) it).remove();
                h2.d();
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final void b(Object obj, boolean z2) {
        Object objE = ((p023j.A) this.f563j.f33e).e(obj);
        if (objE == null) {
            return;
        }
        boolean z3 = objE instanceof p023j.D;
        p023j.D d2 = this.f564k;
        p023j.D d3 = this.f565l;
        A0.i iVar = this.f569p;
        if (!z3) {
            C0046x0 c0046x0 = (C0046x0) objE;
            if (iVar.y(obj, c0046x0) || c0046x0.c(obj) == 1) {
                return;
            }
            if (c0046x0.f580g == null || z2) {
                d2.a(c0046x0);
                return;
            } else {
                d3.a(c0046x0);
                return;
            }
        }
        p023j.D d4 = (p023j.D) objE;
        Object[] objArr = d4.f2939b;
        long[] jArr = d4.f2938a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j2) < 128) {
                        C0046x0 c0046x1 = (C0046x0) objArr[(i2 << 3) + i4];
                        if (!iVar.y(obj, c0046x1) && c0046x1.c(obj) != 1) {
                            if (c0046x1.f580g == null || z2) {
                                d2.a(c0046x1);
                            } else {
                                d3.a(c0046x1);
                            }
                        }
                    }
                    j2 >>= 8;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:194:0x00d4 A[EDGE_INSN: B:194:0x00d4->B:37:0x00d4 BREAK  A[LOOP:2: B:24:0x007b->B:35:0x00bf], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0194 A[EDGE_INSN: B:216:0x0194->B:72:0x0194 BREAK  A[LOOP:13: B:59:0x0150->B:70:0x018c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00bf A[LOOP:2: B:24:0x007b->B:35:0x00bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x018a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x018c A[LOOP:13: B:59:0x0150->B:70:0x018c, LOOP_END] */
    public final void c(Set set, boolean z2) {
        A0.i iVar;
        long[] jArr;
        String str;
        int i2;
        String str2;
        boolean zC;
        Object[] objArr;
        String str3;
        Object[] objArr2;
        String str4;
        long[] jArr2;
        int i3;
        String str5;
        long[] jArr3;
        int i4;
        int i5;
        long j2;
        boolean zG;
        long[] jArr4;
        Object[] objArr3;
        long[] jArr5;
        Object[] objArr4;
        Object[] objArr5;
        A0.i iVar2;
        Object[] objArr6;
        A0.i iVar3;
        int i6;
        int i7;
        int i8;
        boolean z3 = set instanceof E.f;
        A0.i iVar4 = this.f566m;
        char c2 = 7;
        long j3 = -9187201950435737472L;
        int i9 = 8;
        if (z3) {
            p023j.D d2 = ((E.f) set).f717d;
            Object[] objArr7 = d2.f2939b;
            long[] jArr6 = d2.f2938a;
            int length = jArr6.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j4 = jArr6[i10];
                    if ((((~j4) << c2) & j4 & j3) != j3) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        int i12 = 0;
                        while (i12 < i11) {
                            if ((j4 & 255) < 128) {
                                Object obj = objArr7[(i10 << 3) + i12];
                                if (obj instanceof C0046x0) {
                                    ((C0046x0) obj).c(null);
                                } else {
                                    b(obj, z2);
                                    Object objE = ((p023j.A) iVar4.f33e).e(obj);
                                    if (objE != null) {
                                        if (objE instanceof p023j.D) {
                                            p023j.D d3 = (p023j.D) objE;
                                            Object[] objArr8 = d3.f2939b;
                                            long[] jArr7 = d3.f2938a;
                                            int length2 = jArr7.length - 2;
                                            if (length2 >= 0) {
                                                objArr6 = objArr7;
                                                iVar3 = iVar4;
                                                int i13 = 0;
                                                while (true) {
                                                    long j5 = jArr7[i13];
                                                    i6 = i11;
                                                    i7 = i12;
                                                    if ((((~j5) << c2) & j5 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                        if (i13 != length2) {
                                                            break;
                                                            break;
                                                        }
                                                        i13++;
                                                        i11 = i6;
                                                        i12 = i7;
                                                        c2 = 7;
                                                    } else {
                                                        int i14 = 8 - ((~(i13 - length2)) >>> 31);
                                                        for (int i15 = 0; i15 < i14; i15++) {
                                                            if ((j5 & 255) < 128) {
                                                                b((L) objArr8[(i13 << 3) + i15], z2);
                                                            }
                                                            j5 >>= 8;
                                                        }
                                                        if (i14 != 8) {
                                                            break;
                                                        }
                                                        if (i13 != length2) {
                                                            break;
                                                        }
                                                        i13++;
                                                        i11 = i6;
                                                        i12 = i7;
                                                        c2 = 7;
                                                    }
                                                }
                                            }
                                        } else {
                                            objArr6 = objArr7;
                                            iVar3 = iVar4;
                                            i6 = i11;
                                            i7 = i12;
                                            b((L) objE, z2);
                                        }
                                    }
                                    i8 = 8;
                                }
                                objArr6 = objArr7;
                                iVar3 = iVar4;
                                i6 = i11;
                                i7 = i12;
                                i8 = 8;
                            } else {
                                objArr6 = objArr7;
                                iVar3 = iVar4;
                                i6 = i11;
                                i7 = i12;
                                i8 = i9;
                            }
                            j4 >>= i8;
                            i12 = i7 + 1;
                            i9 = i8;
                            iVar4 = iVar3;
                            i11 = i6;
                            c2 = 7;
                            objArr7 = objArr6;
                        }
                        objArr5 = objArr7;
                        iVar2 = iVar4;
                        if (i11 != i9) {
                            break;
                        }
                    } else {
                        objArr5 = objArr7;
                        iVar2 = iVar4;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                    objArr7 = objArr5;
                    iVar4 = iVar2;
                    c2 = 7;
                    j3 = -9187201950435737472L;
                    i9 = 8;
                }
            }
        } else {
            A0.i iVar5 = iVar4;
            for (Object obj2 : set) {
                if (obj2 instanceof C0046x0) {
                    ((C0046x0) obj2).c(null);
                    iVar = iVar5;
                } else {
                    b(obj2, z2);
                    iVar = iVar5;
                    Object objE2 = ((p023j.A) iVar.f33e).e(obj2);
                    if (objE2 != null) {
                        if (objE2 instanceof p023j.D) {
                            p023j.D d4 = (p023j.D) objE2;
                            Object[] objArr9 = d4.f2939b;
                            long[] jArr8 = d4.f2938a;
                            int length3 = jArr8.length - 2;
                            if (length3 >= 0) {
                                int i16 = 0;
                                while (true) {
                                    long j6 = jArr8[i16];
                                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i16 != length3) {
                                            break;
                                            break;
                                        }
                                        i16++;
                                    } else {
                                        int i17 = 8 - ((~(i16 - length3)) >>> 31);
                                        for (int i18 = 0; i18 < i17; i18++) {
                                            if ((j6 & 255) < 128) {
                                                b((L) objArr9[(i16 << 3) + i18], z2);
                                            }
                                            j6 >>= 8;
                                        }
                                        if (i17 != 8) {
                                            break;
                                        } else if (i16 != length3) {
                                            break;
                                        } else {
                                            i16++;
                                        }
                                    }
                                }
                            }
                        } else {
                            b((L) objE2, z2);
                        }
                    }
                }
                iVar5 = iVar;
            }
        }
        String str6 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>";
        A0.i iVar6 = this.f563j;
        p023j.D d5 = this.f564k;
        if (z2) {
            p023j.D d6 = this.f565l;
            if (d6.h()) {
                p023j.A a2 = (p023j.A) iVar6.f33e;
                long[] jArr9 = a2.f2920a;
                int length4 = jArr9.length - 2;
                if (length4 >= 0) {
                    int i19 = 0;
                    while (true) {
                        long j7 = jArr9[i19];
                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i20 = 8 - ((~(i19 - length4)) >>> 31);
                            int i21 = 0;
                            while (i21 < i20) {
                                if ((j7 & 255) < 128) {
                                    int i22 = (i19 << 3) + i21;
                                    Object obj3 = a2.f2921b[i22];
                                    Object obj4 = a2.f2922c[i22];
                                    if (obj4 instanceof p023j.D) {
                                        w1.i.c(obj4, str6);
                                        p023j.D d7 = (p023j.D) obj4;
                                        Object[] objArr10 = d7.f2939b;
                                        long[] jArr10 = d7.f2938a;
                                        jArr3 = jArr9;
                                        int length5 = jArr10.length - 2;
                                        str5 = str6;
                                        i4 = length4;
                                        i5 = i19;
                                        if (length5 >= 0) {
                                            int i23 = 0;
                                            while (true) {
                                                long j8 = jArr10[i23];
                                                j2 = j7;
                                                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i24 = 8 - ((~(i23 - length5)) >>> 31);
                                                    int i25 = 0;
                                                    while (i25 < i24) {
                                                        if ((j8 & 255) < 128) {
                                                            jArr5 = jArr10;
                                                            int i26 = (i23 << 3) + i25;
                                                            objArr4 = objArr10;
                                                            C0046x0 c0046x0 = (C0046x0) objArr10[i26];
                                                            if (d6.c(c0046x0) || d5.c(c0046x0)) {
                                                                d7.k(i26);
                                                            }
                                                        } else {
                                                            jArr5 = jArr10;
                                                            objArr4 = objArr10;
                                                        }
                                                        j8 >>= 8;
                                                        i25++;
                                                        jArr10 = jArr5;
                                                        objArr10 = objArr4;
                                                    }
                                                    jArr4 = jArr10;
                                                    objArr3 = objArr10;
                                                    if (i24 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr4 = jArr10;
                                                    objArr3 = objArr10;
                                                }
                                                if (i23 == length5) {
                                                    break;
                                                }
                                                i23++;
                                                j7 = j2;
                                                jArr10 = jArr4;
                                                objArr10 = objArr3;
                                            }
                                        } else {
                                            j2 = j7;
                                        }
                                        zG = d7.g();
                                    } else {
                                        str5 = str6;
                                        jArr3 = jArr9;
                                        i4 = length4;
                                        i5 = i19;
                                        j2 = j7;
                                        w1.i.c(obj4, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                        C0046x0 c0046x1 = (C0046x0) obj4;
                                        zG = d6.c(c0046x1) || d5.c(c0046x1);
                                    }
                                    if (zG) {
                                        a2.h(i22);
                                    }
                                } else {
                                    str5 = str6;
                                    jArr3 = jArr9;
                                    i4 = length4;
                                    i5 = i19;
                                    j2 = j7;
                                }
                                j7 = j2 >> 8;
                                i21++;
                                length4 = i4;
                                jArr9 = jArr3;
                                str6 = str5;
                                i19 = i5;
                            }
                            str4 = str6;
                            jArr2 = jArr9;
                            int i27 = length4;
                            int i28 = i19;
                            if (i20 != 8) {
                                break;
                            }
                            length4 = i27;
                            i3 = i28;
                        } else {
                            str4 = str6;
                            jArr2 = jArr9;
                            i3 = i19;
                        }
                        if (i3 == length4) {
                            break;
                        }
                        i19 = i3 + 1;
                        jArr9 = jArr2;
                        str6 = str4;
                    }
                }
                d6.b();
                h();
                return;
            }
        }
        String str7 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>";
        if (d5.h()) {
            p023j.A a3 = (p023j.A) iVar6.f33e;
            long[] jArr11 = a3.f2920a;
            int length6 = jArr11.length - 2;
            if (length6 >= 0) {
                int i29 = 0;
                while (true) {
                    long j9 = jArr11[i29];
                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i30 = 8 - ((~(i29 - length6)) >>> 31);
                        int i31 = 0;
                        while (i31 < i30) {
                            if ((j9 & 255) < 128) {
                                int i32 = (i29 << 3) + i31;
                                Object obj5 = a3.f2921b[i32];
                                Object obj6 = a3.f2922c[i32];
                                if (obj6 instanceof p023j.D) {
                                    String str8 = str7;
                                    w1.i.c(obj6, str8);
                                    p023j.D d8 = (p023j.D) obj6;
                                    Object[] objArr11 = d8.f2939b;
                                    long[] jArr12 = d8.f2938a;
                                    int length7 = jArr12.length - 2;
                                    if (length7 >= 0) {
                                        int i33 = 0;
                                        while (true) {
                                            long j10 = jArr12[i33];
                                            long[] jArr13 = jArr12;
                                            i2 = i30;
                                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i34 = 8 - ((~(i33 - length7)) >>> 31);
                                                int i35 = 0;
                                                while (i35 < i34) {
                                                    if ((j10 & 255) < 128) {
                                                        str3 = str8;
                                                        int i36 = (i33 << 3) + i35;
                                                        objArr2 = objArr11;
                                                        if (d5.c((C0046x0) objArr11[i36])) {
                                                            d8.k(i36);
                                                        }
                                                    } else {
                                                        str3 = str8;
                                                        objArr2 = objArr11;
                                                    }
                                                    j10 >>= 8;
                                                    i35++;
                                                    str8 = str3;
                                                    objArr11 = objArr2;
                                                }
                                                str2 = str8;
                                                objArr = objArr11;
                                                if (i34 != 8) {
                                                    break;
                                                }
                                            } else {
                                                str2 = str8;
                                                objArr = objArr11;
                                            }
                                            if (i33 == length7) {
                                                break;
                                            }
                                            i33++;
                                            i30 = i2;
                                            jArr12 = jArr13;
                                            str8 = str2;
                                            objArr11 = objArr;
                                        }
                                    } else {
                                        str2 = str8;
                                        i2 = i30;
                                    }
                                    zC = d8.g();
                                } else {
                                    i2 = i30;
                                    str2 = str7;
                                    w1.i.c(obj6, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                    zC = d5.c((C0046x0) obj6);
                                }
                                if (zC) {
                                    a3.h(i32);
                                }
                            } else {
                                jArr11 = jArr11;
                                i29 = i29;
                                i2 = i30;
                                str2 = str7;
                                i31 = i31;
                            }
                            j9 >>= 8;
                            i31++;
                            i29 = i29;
                            jArr11 = jArr11;
                            i30 = i2;
                            str7 = str2;
                        }
                        jArr = jArr11;
                        int i37 = i29;
                        str = str7;
                        if (i30 != 8) {
                            break;
                        } else {
                            i29 = i37;
                        }
                    } else {
                        jArr = jArr11;
                        str = str7;
                    }
                    if (i29 == length6) {
                        break;
                    }
                    i29++;
                    jArr11 = jArr;
                    str7 = str;
                }
            }
            h();
            d5.b();
        }
    }

    public final void d() {
        synchronized (this.f560g) {
            try {
                e(this.f567n);
                k();
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.f561h.f2936d.g()) {
                            p023j.C c2 = this.f561h;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c2.f2936d.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = c2.iterator();
                                    while (((D1.h) ((D1.e) it).f688e).hasNext()) {
                                        H0 h2 = (H0) ((D1.h) ((D1.e) it).f688e).next();
                                        ((D1.e) it).remove();
                                        h2.d();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e2) {
                        a();
                        throw e2;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01f1  */
    public final void e(C0051a c0051a) throws Throwable {
        C0043w c0043w;
        long[] jArr;
        int i2;
        C0043w c0043w2;
        long[] jArr2;
        int i3;
        int i4;
        char c2;
        long j2;
        int i5;
        boolean zG;
        long[] jArr3;
        long[] jArr4;
        A0.o oVar = this.f559e;
        C0051a c0051a2 = this.f568o;
        C0043w c0043w3 = new C0043w(this.f561h);
        try {
            if (c0051a.f611a.c0()) {
                if (c0051a2.f611a.c0()) {
                    c0043w3.d();
                    return;
                }
                return;
            }
            try {
                Trace.beginSection("Compose:applyChanges");
                try {
                    O0 o0D = this.f562i.d();
                    int i6 = 0;
                    try {
                        c0051a.f611a.b0(oVar, o0D, c0043w3);
                        o0D.e(true);
                        oVar.l();
                        Trace.endSection();
                        c0043w3.e();
                        ArrayList arrayList = (ArrayList) c0043w3.f551e;
                        if (!arrayList.isEmpty()) {
                            Trace.beginSection("Compose:sideeffects");
                            try {
                                int size = arrayList.size();
                                for (int i7 = 0; i7 < size; i7++) {
                                    ((v1.a) arrayList.get(i7)).d();
                                }
                                arrayList.clear();
                                Trace.endSection();
                            } catch (Throwable th) {
                                Trace.endSection();
                                throw th;
                            }
                        }
                        if (this.f571r) {
                            Trace.beginSection("Compose:unobserve");
                            try {
                                this.f571r = false;
                                p023j.A a2 = (p023j.A) this.f563j.f33e;
                                long[] jArr5 = a2.f2920a;
                                int length = jArr5.length - 2;
                                if (length >= 0) {
                                    int i8 = 0;
                                    while (true) {
                                        long j3 = jArr5[i8];
                                        char c3 = 7;
                                        long j4 = -9187201950435737472L;
                                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i9 = 8;
                                            int i10 = 8 - ((~(i8 - length)) >>> 31);
                                            int i11 = i6;
                                            while (i11 < i10) {
                                                if ((j3 & 255) < 128) {
                                                    int i12 = (i8 << 3) + i11;
                                                    Object obj = a2.f2921b[i12];
                                                    Object obj2 = a2.f2922c[i12];
                                                    if (obj2 instanceof p023j.D) {
                                                        w1.i.c(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                                        p023j.D d2 = (p023j.D) obj2;
                                                        Object[] objArr = d2.f2939b;
                                                        long[] jArr6 = d2.f2938a;
                                                        int length2 = jArr6.length - 2;
                                                        c0043w2 = c0043w3;
                                                        jArr2 = jArr5;
                                                        if (length2 >= 0) {
                                                            int i13 = 0;
                                                            while (true) {
                                                                try {
                                                                    long j5 = jArr6[i13];
                                                                    i3 = length;
                                                                    i4 = i8;
                                                                    c2 = 7;
                                                                    j2 = -9187201950435737472L;
                                                                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                        int i14 = 8 - ((~(i13 - length2)) >>> 31);
                                                                        int i15 = 0;
                                                                        while (i15 < i14) {
                                                                            if ((j5 & 255) < 128) {
                                                                                jArr4 = jArr6;
                                                                                int i16 = (i13 << 3) + i15;
                                                                                if (!((C0046x0) objArr[i16]).b()) {
                                                                                    d2.k(i16);
                                                                                }
                                                                            } else {
                                                                                jArr4 = jArr6;
                                                                            }
                                                                            j5 >>= 8;
                                                                            i15++;
                                                                            jArr6 = jArr4;
                                                                        }
                                                                        jArr3 = jArr6;
                                                                        if (i14 != 8) {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        jArr3 = jArr6;
                                                                    }
                                                                    if (i13 == length2) {
                                                                        break;
                                                                    }
                                                                    i13++;
                                                                    length = i3;
                                                                    i8 = i4;
                                                                    jArr6 = jArr3;
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    Trace.endSection();
                                                                    throw th;
                                                                }
                                                            }
                                                        } else {
                                                            i3 = length;
                                                            i4 = i8;
                                                            j2 = -9187201950435737472L;
                                                            c2 = 7;
                                                        }
                                                        zG = d2.g();
                                                    } else {
                                                        c0043w2 = c0043w3;
                                                        jArr2 = jArr5;
                                                        i3 = length;
                                                        i4 = i8;
                                                        c2 = c3;
                                                        j2 = -9187201950435737472L;
                                                        w1.i.c(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                                        zG = !((C0046x0) obj2).b();
                                                    }
                                                    if (zG) {
                                                        a2.h(i12);
                                                    }
                                                    i5 = 8;
                                                } else {
                                                    c0043w2 = c0043w3;
                                                    jArr2 = jArr5;
                                                    i3 = length;
                                                    i4 = i8;
                                                    c2 = c3;
                                                    j2 = j4;
                                                    i5 = i9;
                                                }
                                                j3 >>= i5;
                                                i11++;
                                                i9 = i5;
                                                j4 = j2;
                                                c3 = c2;
                                                c0043w3 = c0043w2;
                                                jArr5 = jArr2;
                                                length = i3;
                                                i8 = i4;
                                            }
                                            c0043w = c0043w3;
                                            jArr = jArr5;
                                            int i17 = length;
                                            int i18 = i8;
                                            if (i10 != i9) {
                                                break;
                                            }
                                            length = i17;
                                            i2 = i18;
                                        } else {
                                            c0043w = c0043w3;
                                            jArr = jArr5;
                                            i2 = i8;
                                        }
                                        if (i2 == length) {
                                            break;
                                        }
                                        i8 = i2 + 1;
                                        c0043w3 = c0043w;
                                        jArr5 = jArr;
                                        i6 = 0;
                                    }
                                } else {
                                    c0043w = c0043w3;
                                }
                                h();
                                Trace.endSection();
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            c0043w = c0043w3;
                        }
                        if (c0051a2.f611a.c0()) {
                            c0043w.d();
                        }
                    } catch (Throwable th4) {
                        try {
                            o0D.e(false);
                            throw th4;
                        } catch (Throwable th5) {
                            th = th5;
                            Trace.endSection();
                            throw th;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                if (c0051a2.f611a.c0()) {
                    c0043w3.d();
                }
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            if (c0051a2.f611a.c0()) {
                c0043w3.d();
            }
            throw th;
        }
    }

    public final void f() {
        synchronized (this.f560g) {
            try {
                if (this.f568o.f611a.d0()) {
                    e(this.f568o);
                }
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.f561h.f2936d.g()) {
                            p023j.C c2 = this.f561h;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c2.f2936d.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = c2.iterator();
                                    while (((D1.h) ((D1.e) it).f688e).hasNext()) {
                                        H0 h2 = (H0) ((D1.h) ((D1.e) it).f688e).next();
                                        ((D1.e) it).remove();
                                        h2.d();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e2) {
                        a();
                        throw e2;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public final void g() {
        synchronized (this.f560g) {
            try {
                this.f573t.f527u = null;
                if (!this.f561h.f2936d.g()) {
                    p023j.C c2 = this.f561h;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!c2.f2936d.g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = c2.iterator();
                            while (((D1.h) ((D1.e) it).f688e).hasNext()) {
                                H0 h2 = (H0) ((D1.h) ((D1.e) it).f688e).next();
                                ((D1.e) it).remove();
                                h2.d();
                            }
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                try {
                    try {
                        if (!this.f561h.f2936d.g()) {
                            p023j.C c3 = this.f561h;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c3.f2936d.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it2 = c3.iterator();
                                    while (((D1.h) ((D1.e) it2).f688e).hasNext()) {
                                        H0 h3 = (H0) ((D1.h) ((D1.e) it2).f688e).next();
                                        ((D1.e) it2).remove();
                                        h3.d();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th3) {
                                    Trace.endSection();
                                    throw th3;
                                }
                            }
                        }
                        throw th2;
                    } catch (Exception e2) {
                        a();
                        throw e2;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    public final void h() {
        long[] jArr;
        long[] jArr2;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean zG;
        Object[] objArr;
        long[] jArr3;
        Object[] objArr2;
        long[] jArr4;
        C0045x c0045x = this;
        p023j.A a2 = (p023j.A) c0045x.f566m.f33e;
        long[] jArr5 = a2.f2920a;
        int length = jArr5.length - 2;
        long j2 = 255;
        char c2 = 7;
        long j3 = -9187201950435737472L;
        int i6 = 8;
        if (length >= 0) {
            int i7 = 0;
            while (true) {
                long j4 = jArr5[i7];
                if ((((~j4) << c2) & j4 & j3) != j3) {
                    int i8 = 8 - ((~(i7 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j4 & j2) < 128) {
                            int i10 = (i7 << 3) + i9;
                            Object obj = a2.f2921b[i10];
                            Object obj2 = a2.f2922c[i10];
                            boolean z2 = obj2 instanceof p023j.D;
                            A0.i iVar = c0045x.f563j;
                            if (z2) {
                                w1.i.c(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                p023j.D d2 = (p023j.D) obj2;
                                Object[] objArr3 = d2.f2939b;
                                long[] jArr6 = d2.f2938a;
                                int length2 = jArr6.length - 2;
                                jArr2 = jArr5;
                                i2 = length;
                                if (length2 >= 0) {
                                    int i11 = 0;
                                    while (true) {
                                        long j5 = jArr6[i11];
                                        i3 = i8;
                                        i4 = i9;
                                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i12 = 8 - ((~(i11 - length2)) >>> 31);
                                            int i13 = 0;
                                            while (i13 < i12) {
                                                if ((j5 & 255) < 128) {
                                                    jArr4 = jArr6;
                                                    int i14 = (i11 << 3) + i13;
                                                    objArr2 = objArr3;
                                                    if (!((p023j.A) iVar.f33e).b((L) objArr3[i14])) {
                                                        d2.k(i14);
                                                    }
                                                } else {
                                                    objArr2 = objArr3;
                                                    jArr4 = jArr6;
                                                }
                                                j5 >>= 8;
                                                i13++;
                                                jArr6 = jArr4;
                                                objArr3 = objArr2;
                                            }
                                            objArr = objArr3;
                                            jArr3 = jArr6;
                                            if (i12 != 8) {
                                                break;
                                            }
                                        } else {
                                            objArr = objArr3;
                                            jArr3 = jArr6;
                                        }
                                        if (i11 == length2) {
                                            break;
                                        }
                                        i11++;
                                        i8 = i3;
                                        i9 = i4;
                                        jArr6 = jArr3;
                                        objArr3 = objArr;
                                    }
                                } else {
                                    i3 = i8;
                                    i4 = i9;
                                }
                                zG = d2.g();
                            } else {
                                jArr2 = jArr5;
                                i2 = length;
                                i3 = i8;
                                i4 = i9;
                                w1.i.c(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                zG = !((p023j.A) iVar.f33e).b((L) obj2);
                            }
                            if (zG) {
                                a2.h(i10);
                            }
                            i5 = 8;
                        } else {
                            jArr2 = jArr5;
                            i2 = length;
                            i3 = i8;
                            i4 = i9;
                            i5 = i6;
                        }
                        j4 >>= i5;
                        i9 = i4 + 1;
                        i6 = i5;
                        jArr5 = jArr2;
                        length = i2;
                        i8 = i3;
                        j2 = 255;
                        c0045x = this;
                    }
                    jArr = jArr5;
                    int i15 = length;
                    if (i8 != i6) {
                        break;
                    } else {
                        length = i15;
                    }
                } else {
                    jArr = jArr5;
                }
                if (i7 == length) {
                    break;
                }
                i7++;
                c0045x = this;
                jArr5 = jArr;
                j2 = 255;
                c2 = 7;
                j3 = -9187201950435737472L;
                i6 = 8;
            }
        }
        p023j.D d3 = this.f565l;
        if (!d3.h()) {
            return;
        }
        Object[] objArr4 = d3.f2939b;
        long[] jArr7 = d3.f2938a;
        int length3 = jArr7.length - 2;
        if (length3 < 0) {
            return;
        }
        int i16 = 0;
        while (true) {
            long j6 = jArr7[i16];
            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i17 = 8 - ((~(i16 - length3)) >>> 31);
                for (int i18 = 0; i18 < i17; i18++) {
                    if ((j6 & 255) < 128) {
                        int i19 = (i16 << 3) + i18;
                        if (!(((C0046x0) objArr4[i19]).f580g != null)) {
                            d3.k(i19);
                        }
                    }
                    j6 >>= 8;
                }
                if (i17 != 8) {
                    return;
                }
            }
            if (i16 == length3) {
                return;
            } else {
                i16++;
            }
        }
    }

    public final void i(K.a aVar) throws Exception {
        try {
            synchronized (this.f560g) {
                j();
                A0.i iVar = this.f570q;
                this.f570q = new A0.i(4);
                try {
                    p();
                    r rVar = this.f573t;
                    if (!rVar.f512e.f611a.c0()) {
                        C0006d.s("Expected applyChanges() to have been called");
                        throw null;
                    }
                    rVar.o(iVar, aVar);
                } catch (Exception e2) {
                    this.f570q = iVar;
                    throw e2;
                }
            }
        } catch (Throwable th) {
            try {
                if (!this.f561h.f2936d.g()) {
                    p023j.C c2 = this.f561h;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!c2.f2936d.g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = c2.iterator();
                            while (((D1.h) ((D1.e) it).f688e).hasNext()) {
                                H0 h2 = (H0) ((D1.h) ((D1.e) it).f688e).next();
                                ((D1.e) it).remove();
                                h2.d();
                            }
                            Trace.endSection();
                        } catch (Throwable th2) {
                            Trace.endSection();
                            throw th2;
                        }
                    }
                }
                throw th;
            } catch (Exception e3) {
                a();
                throw e3;
            }
        }
    }

    public final void j() {
        AtomicReference atomicReference = this.f;
        Object obj = C0006d.f455g;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                C0006d.t("pending composition has not been applied");
                throw null;
            }
            if (andSet instanceof Set) {
                c((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                C0006d.t("corrupt pendingModifications drain: " + atomicReference);
                throw null;
            }
            for (Set set : (Set[]) andSet) {
                c(set, true);
            }
        }
    }

    public final void k() {
        AtomicReference atomicReference = this.f;
        Object andSet = atomicReference.getAndSet(null);
        if (w1.i.a(andSet, C0006d.f455g)) {
            return;
        }
        if (andSet instanceof Set) {
            c((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                c(set, false);
            }
            return;
        }
        if (andSet == null) {
            C0006d.t("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw null;
        }
        C0006d.t("corrupt pendingModifications drain: " + atomicReference);
        throw null;
    }

    public final void l(ArrayList arrayList) throws Exception {
        if (arrayList.size() > 0) {
            ((AbstractC0013g0) ((p025j1.f) arrayList.get(0)).f3275d).getClass();
            throw null;
        }
        C0006d.J(true);
        try {
            r rVar = this.f573t;
            rVar.getClass();
            try {
                rVar.z(arrayList);
                rVar.i();
            } catch (Throwable th) {
                rVar.a();
                throw th;
            }
        } catch (Throwable th2) {
            p023j.C c2 = this.f561h;
            try {
                if (!c2.f2936d.g()) {
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!c2.f2936d.g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = c2.iterator();
                            while (((D1.h) ((D1.e) it).f688e).hasNext()) {
                                H0 h2 = (H0) ((D1.h) ((D1.e) it).f688e).next();
                                ((D1.e) it).remove();
                                h2.d();
                            }
                            Trace.endSection();
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    }
                }
                throw th2;
            } catch (Exception e2) {
                a();
                throw e2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00e2 A[Catch: all -> 0x007a, LOOP:0: B:52:0x00a8->B:64:0x00e2, LOOP_END, TryCatch #0 {all -> 0x007a, blocks: (B:28:0x0052, B:30:0x0059, B:37:0x0068, B:39:0x006d, B:42:0x007d, B:44:0x0081, B:45:0x008d, B:47:0x0099, B:49:0x009d, B:52:0x00a8, B:54:0x00b8, B:56:0x00c4, B:58:0x00ce, B:61:0x00d9, B:64:0x00e2, B:65:0x00e6, B:68:0x00eb), top: B:79:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x00eb A[Catch: all -> 0x007a, EDGE_INSN: B:68:0x00eb->B:69:0x00f0 BREAK  A[LOOP:0: B:52:0x00a8->B:64:0x00e2], TRY_LEAVE, TryCatch #0 {all -> 0x007a, blocks: (B:28:0x0052, B:30:0x0059, B:37:0x0068, B:39:0x006d, B:42:0x007d, B:44:0x0081, B:45:0x008d, B:47:0x0099, B:49:0x009d, B:52:0x00a8, B:54:0x00b8, B:56:0x00c4, B:58:0x00ce, B:61:0x00d9, B:64:0x00e2, B:65:0x00e6, B:68:0x00eb), top: B:79:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x00eb A[SYNTHETIC] */
    public final int m(C0046x0 c0046x0, Object obj) {
        int iK;
        int i2 = c0046x0.f575a;
        if ((i2 & 2) != 0) {
            c0046x0.f575a = i2 | 4;
        }
        C0004c c0004c = c0046x0.f577c;
        if (c0004c != null && c0004c.a()) {
            M0 m2 = this.f562i;
            m2.getClass();
            if (!(c0004c.a() && (iK = C0006d.K(m2.f367k, c0004c.f444a, m2.f362e)) >= 0 && w1.i.a(m2.f367k.get(iK), c0004c))) {
                synchronized (this.f560g) {
                }
                return 1;
            }
            if (c0046x0.f578d != null) {
                synchronized (this.f560g) {
                    try {
                        r rVar = this.f573t;
                        if (rVar.f496C && rVar.U(c0046x0, obj)) {
                            return 4;
                        }
                        p();
                        if (obj == null) {
                            ((p023j.A) this.f570q.f33e).i(c0046x0, C0005c0.f447h);
                        } else if (obj instanceof L) {
                            Object objE = ((p023j.A) this.f570q.f33e).e(c0046x0);
                            if (objE == null) {
                                this.f570q.n(c0046x0, obj);
                                break;
                            }
                            if (objE instanceof p023j.D) {
                                p023j.D d2 = (p023j.D) objE;
                                Object[] objArr = d2.f2939b;
                                long[] jArr = d2.f2938a;
                                int length = jArr.length - 2;
                                if (length < 0) {
                                    this.f570q.n(c0046x0, obj);
                                    break;
                                }
                                int i3 = 0;
                                loop0: while (true) {
                                    long j2 = jArr[i3];
                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                                        for (int i5 = 0; i5 < i4; i5++) {
                                            if ((j2 & 255) < 128 && objArr[(i3 << 3) + i5] == C0005c0.f447h) {
                                                break loop0;
                                            }
                                            j2 >>= 8;
                                        }
                                        if (i4 == 8) {
                                            if (i3 == length) {
                                                i3++;
                                            }
                                        }
                                        this.f570q.n(c0046x0, obj);
                                        break;
                                    }
                                    if (i3 == length) {
                                        this.f570q.n(c0046x0, obj);
                                        break;
                                    }
                                    i3++;
                                }
                            } else {
                                if (objE != C0005c0.f447h) {
                                    this.f570q.n(c0046x0, obj);
                                    break;
                                }
                            }
                        } else {
                            ((p023j.A) this.f570q.f33e).i(c0046x0, C0005c0.f447h);
                        }
                        this.f558d.i(this);
                        return this.f573t.f496C ? 3 : 2;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return 1;
    }

    public final void n() {
        C0045x c0045x;
        synchronized (this.f560g) {
            try {
                for (Object obj : this.f562i.f) {
                    C0046x0 c0046x0 = obj instanceof C0046x0 ? (C0046x0) obj : null;
                    if (c0046x0 != null && (c0045x = c0046x0.f576b) != null) {
                        c0045x.m(c0046x0, null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o(Object obj) {
        Object objE = ((p023j.A) this.f563j.f33e).e(obj);
        if (objE == null) {
            return;
        }
        boolean z2 = objE instanceof p023j.D;
        A0.i iVar = this.f569p;
        if (!z2) {
            C0046x0 c0046x0 = (C0046x0) objE;
            if (c0046x0.c(obj) == 4) {
                iVar.n(obj, c0046x0);
                return;
            }
            return;
        }
        p023j.D d2 = (p023j.D) objE;
        Object[] objArr = d2.f2939b;
        long[] jArr = d2.f2938a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j2) < 128) {
                        C0046x0 c0046x1 = (C0046x0) objArr[(i2 << 3) + i4];
                        if (c0046x1.c(obj) == 4) {
                            iVar.n(obj, c0046x1);
                        }
                    }
                    j2 >>= 8;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    public final void p() {
        if (this.f572s.f270a) {
            return;
        }
        w1.i.a(null, null);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0063 A[LOOP:0: B:7:0x001c->B:21:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x008b A[SYNTHETIC] */
    public final boolean q(Set set) {
        boolean z2 = set instanceof E.f;
        A0.i iVar = this.f566m;
        A0.i iVar2 = this.f563j;
        if (z2) {
            p023j.D d2 = ((E.f) set).f717d;
            Object[] objArr = d2.f2939b;
            long[] jArr = d2.f2938a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                loop0: while (true) {
                    long j2 = jArr[i2];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j2) < 128) {
                                Object obj = objArr[(i2 << 3) + i4];
                                if (((p023j.A) iVar2.f33e).b(obj) || ((p023j.A) iVar.f33e).b(obj)) {
                                    break loop0;
                                }
                            }
                            j2 >>= 8;
                        }
                        if (i3 == 8) {
                            if (i2 != length) {
                                i2++;
                            }
                        }
                    } else if (i2 != length) {
                        i2++;
                    }
                }
                return true;
            }
        } else {
            for (Object obj2 : set) {
                if (((p023j.A) iVar2.f33e).b(obj2) || ((p023j.A) iVar.f33e).b(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean r() {
        boolean zC;
        synchronized (this.f560g) {
            try {
                j();
                try {
                    A0.i iVar = this.f570q;
                    this.f570q = new A0.i(4);
                    try {
                        p();
                        zC = this.f573t.C(iVar);
                        if (!zC) {
                            k();
                        }
                    } catch (Exception e2) {
                        this.f570q = iVar;
                        throw e2;
                    }
                } catch (Throwable th) {
                    try {
                        if (!this.f561h.f2936d.g()) {
                            p023j.C c2 = this.f561h;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c2.f2936d.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = c2.iterator();
                                    while (((D1.h) ((D1.e) it).f688e).hasNext()) {
                                        H0 h2 = (H0) ((D1.h) ((D1.e) it).f688e).next();
                                        ((D1.e) it).remove();
                                        h2.d();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e3) {
                        a();
                        throw e3;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return zC;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s(E.f fVar) {
        Object obj;
        while (true) {
            Object obj2 = this.f.get();
            if (obj2 == null ? true : obj2.equals(C0006d.f455g)) {
                obj = fVar;
            } else if (obj2 instanceof Set) {
                obj = new Set[]{obj2, fVar};
            } else {
                if (!(obj2 instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.f).toString());
                }
                w1.i.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.collections.Set<kotlin.Any>>");
                Set[] setArr = (Set[]) obj2;
                w1.i.e(setArr, "<this>");
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = fVar;
                obj = objArrCopyOf;
            }
            AtomicReference atomicReference = this.f;
            do {
                if (atomicReference.compareAndSet(obj2, obj)) {
                    if (obj2 == null) {
                        synchronized (this.f560g) {
                            k();
                        }
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00bb A[LOOP:0: B:28:0x0070->B:43:0x00bb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x00be A[EDGE_INSN: B:50:0x00be->B:44:0x00be BREAK  A[LOOP:0: B:28:0x0070->B:43:0x00bb], SYNTHETIC] */
    public final void t(Object obj) {
        C0046x0 c0046x0W;
        int i2;
        int i3;
        r rVar = this.f573t;
        if (rVar.f530x <= 0 && (c0046x0W = rVar.w()) != null) {
            int i4 = c0046x0W.f575a | 1;
            c0046x0W.f575a = i4;
            if ((i4 & 32) == 0) {
                p023j.y yVar = c0046x0W.f;
                if (yVar == null) {
                    yVar = new p023j.y();
                    c0046x0W.f = yVar;
                }
                int i5 = c0046x0W.f579e;
                int iB = yVar.b(obj);
                if (iB < 0) {
                    iB = ~iB;
                    i3 = -1;
                } else {
                    i3 = yVar.f3017c[iB];
                }
                yVar.f3016b[iB] = obj;
                yVar.f3017c[iB] = i5;
                if (i3 == c0046x0W.f579e) {
                    return;
                }
            }
            if (obj instanceof M.A) {
                ((M.A) obj).f(1);
            }
            this.f563j.n(obj, c0046x0W);
            if (obj instanceof L) {
                L l2 = (L) obj;
                J jH = l2.h();
                A0.i iVar = this.f566m;
                iVar.z(obj);
                p023j.y yVar2 = jH.f336e;
                Object[] objArr = yVar2.f3016b;
                long[] jArr = yVar2.f3015a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i6 = 0;
                    while (true) {
                        long j2 = jArr[i6];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i6 != length) {
                                break;
                                break;
                            }
                            i6++;
                        } else {
                            int i7 = 8;
                            int i8 = 8 - ((~(i6 - length)) >>> 31);
                            int i9 = 0;
                            while (i9 < i8) {
                                if ((j2 & 255) < 128) {
                                    M.z zVar = (M.z) objArr[(i6 << 3) + i9];
                                    if (zVar instanceof M.A) {
                                        ((M.A) zVar).f(1);
                                    }
                                    iVar.n(zVar, obj);
                                    i2 = 8;
                                } else {
                                    i2 = i7;
                                }
                                j2 >>= i2;
                                i9++;
                                i7 = i2;
                            }
                            if (i8 != i7) {
                                break;
                            } else if (i6 != length) {
                                break;
                            } else {
                                i6++;
                            }
                        }
                    }
                }
                Object obj2 = jH.f;
                p023j.A a2 = c0046x0W.f580g;
                if (a2 == null) {
                    a2 = new p023j.A();
                    c0046x0W.f580g = a2;
                }
                a2.i(l2, obj2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x005d A[Catch: all -> 0x0053, LOOP:0: B:11:0x0023->B:23:0x005d, LOOP_END, TryCatch #0 {all -> 0x0053, blocks: (B:4:0x0003, B:6:0x0012, B:8:0x0016, B:11:0x0023, B:13:0x0033, B:15:0x003f, B:17:0x0048, B:20:0x0055, B:23:0x005d, B:24:0x0060), top: B:29:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0065 A[EDGE_INSN: B:31:0x0065->B:25:0x0065 BREAK  A[LOOP:0: B:11:0x0023->B:23:0x005d], SYNTHETIC] */
    public final void u(Object obj) {
        synchronized (this.f560g) {
            try {
                o(obj);
                Object objE = ((p023j.A) this.f566m.f33e).e(obj);
                if (objE != null) {
                    if (objE instanceof p023j.D) {
                        p023j.D d2 = (p023j.D) objE;
                        Object[] objArr = d2.f2939b;
                        long[] jArr = d2.f2938a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i2 = 0;
                            while (true) {
                                long j2 = jArr[i2];
                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i2 != length) {
                                        break;
                                        break;
                                    }
                                    i2++;
                                } else {
                                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                                    for (int i4 = 0; i4 < i3; i4++) {
                                        if ((255 & j2) < 128) {
                                            o((L) objArr[(i2 << 3) + i4]);
                                        }
                                        j2 >>= 8;
                                    }
                                    if (i3 != 8) {
                                        break;
                                    } else if (i2 != length) {
                                        break;
                                    } else {
                                        i2++;
                                    }
                                }
                            }
                        }
                    } else {
                        o((L) objE);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
