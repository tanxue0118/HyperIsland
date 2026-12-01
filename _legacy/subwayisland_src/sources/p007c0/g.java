package p007c0;

import C.C0034r0;
import F1.InterfaceC0075w;
import O.n;
import o1.a;
import p024j0.n0;
import p035n1.d;
import p1.c;

/* JADX INFO: loaded from: classes.dex */
public final class g extends n implements n0, a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public a f2383q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public d f2384r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f2385s;

    public g(a aVar, d dVar) {
        this.f2383q = aVar;
        this.f2384r = dVar == null ? new d() : dVar;
        this.f2385s = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    @Override // p024j0.n0
    public final Object M() {
        return this.f2385s;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // p007c0.a
    public final Object a0(long j2, long j3, d dVar) {
        e eVar;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        g gVar = this;
        if (dVar instanceof e) {
            eVar = (e) dVar;
            int i2 = eVar.f2377l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eVar.f2377l = i2 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, (c) dVar);
            }
        } else {
            eVar = new e(this, (c) dVar);
        }
        Object objA0 = eVar.f2375j;
        a aVar = a.f4158d;
        int i3 = eVar.f2377l;
        if (i3 != 0) {
            if (i3 == 1) {
                long j9 = eVar.f2374i;
                long j10 = eVar.f2373h;
                gVar = eVar.f2372g;
                p000a.a.V(objA0);
                j5 = j9;
                j4 = j10;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j8 = eVar.f2373h;
                p000a.a.V(objA0);
            }
            j7 = ((E0.n) objA0).f739a;
            j6 = j8;
            return new E0.n(E0.n.e(j6, j7));
        }
        p000a.a.V(objA0);
        a aVar2 = gVar.f2383q;
        eVar.f2372g = gVar;
        j4 = j2;
        eVar.f2373h = j4;
        j5 = j3;
        eVar.f2374i = j5;
        eVar.f2377l = 1;
        objA0 = aVar2.a0(j2, j3, eVar);
        if (objA0 == aVar) {
            return aVar;
        }
        j6 = ((E0.n) objA0).f739a;
        boolean z2 = gVar.f1557p;
        g gVar2 = (z2 && z2) ? (g) p000a.a.r(gVar) : null;
        if (gVar2 != null) {
            long jE = E0.n.e(j4, j6);
            long jD = E0.n.d(j5, j6);
            eVar.f2372g = null;
            eVar.f2373h = j6;
            eVar.f2377l = 2;
            objA0 = gVar2.a0(jE, jD, eVar);
            if (objA0 == aVar) {
                return aVar;
            }
            j8 = j6;
            j7 = ((E0.n) objA0).f739a;
            j6 = j8;
        } else {
            j7 = 0;
        }
        return new E0.n(E0.n.e(j6, j7));
    }

    @Override // p007c0.a
    public final long e0(long j2, long j3, int i2) {
        long jE0 = this.f2383q.e0(j2, j3, i2);
        boolean z2 = this.f1557p;
        g gVar = null;
        if (z2 && z2) {
            gVar = (g) p000a.a.r(this);
        }
        g gVar2 = gVar;
        return U.c.h(jE0, gVar2 != null ? gVar2.e0(U.c.h(j2, jE0), U.c.g(j3, jE0), i2) : 0L);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p007c0.a
    public final Object f(long j2, d dVar) {
        f fVar;
        long j3;
        long j4;
        if (dVar instanceof f) {
            fVar = (f) dVar;
            int i2 = fVar.f2382k;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fVar.f2382k = i2 - Integer.MIN_VALUE;
            } else {
                fVar = new f(this, (c) dVar);
            }
        } else {
            fVar = new f(this, (c) dVar);
        }
        Object objF = fVar.f2380i;
        a aVar = a.f4158d;
        int i3 = fVar.f2382k;
        if (i3 != 0) {
            if (i3 == 1) {
                j2 = fVar.f2379h;
                this = fVar.f2378g;
                p000a.a.V(objF);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j4 = fVar.f2379h;
                p000a.a.V(objF);
            }
            return new E0.n(E0.n.e(j4, ((E0.n) objF).f739a));
        }
        p000a.a.V(objF);
        boolean z2 = this.f1557p;
        g gVar = (z2 && z2) ? (g) p000a.a.r(this) : null;
        if (gVar != null) {
            fVar.f2378g = this;
            fVar.f2379h = j2;
            fVar.f2382k = 1;
            objF = gVar.f(j2, fVar);
            if (objF == aVar) {
                return aVar;
            }
        } else {
            j3 = 0;
        }
        long j5 = j2;
        g gVar2 = this;
        j4 = j3;
        a aVar2 = gVar2.f2383q;
        long jD = E0.n.d(j5, j4);
        fVar.f2378g = null;
        fVar.f2379h = j4;
        fVar.f2382k = 2;
        objF = aVar2.f(jD, fVar);
        if (objF == aVar) {
            return aVar;
        }
        return new E0.n(E0.n.e(j4, ((E0.n) objF).f739a));
        j3 = ((E0.n) objF).f739a;
        long j6 = j2;
        g gVar3 = this;
        j4 = j3;
        a aVar3 = gVar3.f2383q;
        long jD2 = E0.n.d(j6, j4);
        fVar.f2378g = null;
        fVar.f2379h = j4;
        fVar.f2382k = 2;
        objF = aVar3.f(jD2, fVar);
        if (objF == aVar) {
            return aVar;
        }
        return new E0.n(E0.n.e(j4, ((E0.n) objF).f739a));
    }

    @Override // O.n
    public final void o0() {
        d dVar = this.f2384r;
        dVar.f2369a = this;
        dVar.f2370b = new C0034r0(8, this);
        dVar.f2371c = k0();
    }

    @Override // O.n
    public final void p0() {
        d dVar = this.f2384r;
        if (dVar.f2369a == this) {
            dVar.f2369a = null;
        }
    }

    public final InterfaceC0075w v0() {
        g gVar = this.f1557p ? (g) p000a.a.r(this) : null;
        if (gVar != null) {
            return gVar.v0();
        }
        InterfaceC0075w interfaceC0075w = this.f2384r.f2371c;
        if (interfaceC0075w != null) {
            return interfaceC0075w;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    @Override // p007c0.a
    public final long z(long j2, int i2) {
        boolean z2 = this.f1557p;
        g gVar = null;
        if (z2 && z2) {
            gVar = (g) p000a.a.r(this);
        }
        long jZ = gVar != null ? gVar.z(j2, i2) : 0L;
        return U.c.h(jZ, this.f2383q.z(U.c.g(j2, jZ), i2));
    }
}
