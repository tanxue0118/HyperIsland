package p010d0;

import C.C0003b0;
import C.G;
import E.d;
import E0.b;
import F1.AbstractC0077y;
import F1.C0059f;
import F1.l0;
import O.n;
import java.util.ArrayList;
import p000a.a;
import p024j0.i0;
import p025j1.l;
import p033n.AbstractC0278w;
import p035n1.k;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class D extends n implements b, i0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Object f2414q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Object f2415r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Object[] f2416s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public e f2417t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public l0 f2418u;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public i f2422y;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public i f2419v = y.f2491a;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final d f2420w = new d(new B[16]);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final d f2421x = new d(new B[16]);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f2423z = 0;

    public D(Object obj, Object obj2, Object[] objArr, e eVar) {
        this.f2414q = obj;
        this.f2415r = obj2;
        this.f2416s = objArr;
        this.f2417t = eVar;
    }

    @Override // E0.b
    public final float C() {
        return a.L(this).f3266u.C();
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.List] */
    @Override // p024j0.i0
    public final void J(i iVar, j jVar, long j2) {
        this.f2423z = j2;
        if (jVar == j.f2449d) {
            this.f2419v = iVar;
        }
        if (this.f2418u == null) {
            this.f2418u = AbstractC0077y.o(k0(), null, 4, new C(this, null), 1);
        }
        w0(iVar, jVar);
        ?? r5 = iVar.f2445a;
        int size = r5.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!q.c((s) r5.get(i2))) {
                this.f2422y = iVar;
            }
        }
        iVar = null;
        this.f2422y = iVar;
    }

    @Override // E0.b
    public final float c() {
        return a.L(this).f3266u.c();
    }

    @Override // p024j0.i0
    public final void i0() {
        x0();
    }

    @Override // p024j0.i0
    public final void m() {
        x0();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // p024j0.i0
    public final void n() {
        i iVar = this.f2422y;
        if (iVar == null) {
            return;
        }
        ?? r2 = iVar.f2445a;
        int size = r2.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((s) r2.get(i2)).f2463d) {
                ArrayList arrayList = new ArrayList(r2.size());
                int size2 = r2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    s sVar = (s) r2.get(i3);
                    long j2 = sVar.f2460a;
                    boolean z2 = sVar.f2463d;
                    long j3 = sVar.f2461b;
                    long j4 = sVar.f2462c;
                    arrayList.add(new s(j2, j3, j4, false, sVar.f2464e, j3, j4, z2, z2, 1, 0L));
                }
                i iVar2 = new i(arrayList, null);
                this.f2419v = iVar2;
                w0(iVar2, j.f2449d);
                w0(iVar2, j.f2450e);
                w0(iVar2, j.f);
                this.f2422y = null;
                return;
            }
        }
    }

    @Override // O.n
    public final void p0() {
        x0();
    }

    public final Object v0(e eVar, p035n1.d dVar) {
        C0059f c0059f = new C0059f(1, AbstractC0278w.k(dVar));
        c0059f.r();
        B b2 = new B(this, c0059f);
        synchronized (this.f2420w) {
            this.f2420w.b(b2);
            new k(AbstractC0278w.k(AbstractC0278w.d(b2, b2, eVar))).e(l.f3281a);
        }
        c0059f.t(new G(12, b2));
        return c0059f.p();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x003c A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:6:0x000d, B:13:0x001b, B:15:0x0021, B:16:0x0024, B:18:0x002c, B:20:0x0030, B:21:0x0035, B:26:0x003c, B:28:0x0042, B:29:0x0045, B:31:0x004d, B:33:0x0051), top: B:45:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0042 A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:6:0x000d, B:13:0x001b, B:15:0x0021, B:16:0x0024, B:18:0x002c, B:20:0x0030, B:21:0x0035, B:26:0x003c, B:28:0x0042, B:29:0x0045, B:31:0x004d, B:33:0x0051), top: B:45:0x000d }] */
    public final void w0(i iVar, j jVar) {
        d dVar;
        int i2;
        Object[] objArr;
        int i3;
        B b2;
        C0059f c0059f;
        C0059f c0059f2;
        synchronized (this.f2420w) {
            d dVar2 = this.f2421x;
            dVar2.c(dVar2.f, this.f2420w);
        }
        try {
            int iOrdinal = jVar.ordinal();
            if (iOrdinal == 0) {
                dVar = this.f2421x;
                i2 = dVar.f;
                if (i2 > 0) {
                    objArr = dVar.f706d;
                    i3 = 0;
                    do {
                        b2 = (B) objArr[i3];
                        if (jVar == b2.f2410g && (c0059f = b2.f) != null) {
                            b2.f = null;
                            c0059f.e(iVar);
                        }
                        i3++;
                    } while (i3 < i2);
                }
            } else if (iOrdinal == 1) {
                d dVar3 = this.f2421x;
                int i4 = dVar3.f;
                if (i4 > 0) {
                    int i5 = i4 - 1;
                    Object[] objArr2 = dVar3.f706d;
                    do {
                        B b3 = (B) objArr2[i5];
                        if (jVar == b3.f2410g && (c0059f2 = b3.f) != null) {
                            b3.f = null;
                            c0059f2.e(iVar);
                        }
                        i5--;
                    } while (i5 >= 0);
                }
            } else if (iOrdinal == 2) {
                dVar = this.f2421x;
                i2 = dVar.f;
                if (i2 > 0) {
                    objArr = dVar.f706d;
                    i3 = 0;
                    do {
                        b2 = (B) objArr[i3];
                        if (jVar == b2.f2410g) {
                            b2.f = null;
                            c0059f.e(iVar);
                        }
                        i3++;
                    } while (i3 < i2);
                }
            }
        } finally {
            this.f2421x.g();
        }
    }

    public final void x0() {
        l0 l0Var = this.f2418u;
        if (l0Var != null) {
            l0Var.F(new C0003b0("Pointer input was reset", 3));
            this.f2418u = null;
        }
    }
}
