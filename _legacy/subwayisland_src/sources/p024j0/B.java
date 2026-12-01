package p024j0;

import E0.j;
import O.n;
import U.f;
import V.AbstractC0106m;
import V.C0101h;
import V.C0103j;
import V.D;
import V.o;
import X.b;
import X.c;
import X.d;
import p000a.a;
import p027k0.C0234w;
import p028k1.w;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class B implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f3029d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC0176k f3030e;

    @Override // E0.b
    public final float C() {
        return this.f3029d.C();
    }

    @Override // E0.b
    public final long G(float f) {
        return this.f3029d.G(f);
    }

    @Override // X.d
    public final long O() {
        return this.f3029d.O();
    }

    @Override // X.d
    public final void S(long j2, float f, long j3, float f2, c cVar, C0103j c0103j, int i2) {
        this.f3029d.S(j2, f, j3, f2, cVar, c0103j, i2);
    }

    @Override // E0.b
    public final float V(long j2) {
        return this.f3029d.V(j2);
    }

    @Override // E0.b
    public final float W(float f) {
        return f / this.f3029d.c();
    }

    @Override // E0.b
    public final long Z(long j2) {
        return this.f3029d.Z(j2);
    }

    @Override // X.d
    public final long a() {
        return this.f3029d.a();
    }

    public final void b() {
        b bVar = this.f3029d;
        o oVarF = bVar.f1931e.f();
        InterfaceC0173h interfaceC0173h = this.f3030e;
        i.b(interfaceC0173h);
        n nVar = (n) interfaceC0173h;
        n nVarE = nVar.f1546d.f1550i;
        if (nVarE != null && (nVarE.f1548g & 4) != 0) {
            while (true) {
                if (nVarE != null) {
                    int i2 = nVarE.f;
                    if ((i2 & 2) == 0) {
                        if ((i2 & 4) != 0) {
                            break;
                        } else {
                            nVarE = nVarE.f1550i;
                        }
                    }
                }
                nVarE = null;
                break;
            }
        } else {
            nVarE = null;
            break;
        }
        if (nVarE == null) {
            X xJ = a.J(interfaceC0173h, 4);
            if (xJ.C0() == nVar.f1546d) {
                xJ = xJ.f3169p;
                i.b(xJ);
            }
            xJ.O0(oVarF, (Y.c) bVar.f1931e.f41b);
            return;
        }
        E.d dVar = null;
        while (nVarE != null) {
            if (nVarE instanceof InterfaceC0176k) {
                InterfaceC0176k interfaceC0176k = (InterfaceC0176k) nVarE;
                Y.c cVar = (Y.c) bVar.f1931e.f41b;
                X xJ2 = a.J(interfaceC0176k, 4);
                long jQ = w.Q(xJ2.f);
                C0190z c0190z = xJ2.f3168o;
                c0190z.getClass();
                ((C0234w) C.a(c0190z)).getSharedDrawScope().e(oVarF, jQ, xJ2, interfaceC0176k, cVar);
            } else if ((nVarE.f & 4) != 0 && (nVarE instanceof AbstractC0174i)) {
                int i3 = 0;
                for (n nVar2 = ((AbstractC0174i) nVarE).f3207r; nVar2 != null; nVar2 = nVar2.f1550i) {
                    if ((nVar2.f & 4) != 0) {
                        i3++;
                        if (i3 == 1) {
                            nVarE = nVar2;
                        } else {
                            if (dVar == null) {
                                dVar = new E.d(new n[16]);
                            }
                            if (nVarE != null) {
                                dVar.b(nVarE);
                                nVarE = null;
                            }
                            dVar.b(nVar2);
                        }
                    }
                }
                if (i3 == 1) {
                }
            }
            nVarE = a.e(dVar);
        }
    }

    @Override // E0.b
    public final float c() {
        return this.f3029d.c();
    }

    @Override // E0.b
    public final float d(long j2) {
        return this.f3029d.d(j2);
    }

    @Override // E0.b
    public final long d0(float f) {
        return this.f3029d.d0(f);
    }

    public final void e(o oVar, long j2, X x2, InterfaceC0176k interfaceC0176k, Y.c cVar) {
        InterfaceC0176k interfaceC0176k2 = this.f3030e;
        this.f3030e = interfaceC0176k;
        j jVar = x2.f3168o.f3267v;
        b bVar = this.f3029d;
        E0.b bVarG = bVar.f1931e.g();
        A0.o oVar2 = bVar.f1931e;
        j jVarH = oVar2.h();
        o oVarF = oVar2.f();
        long jI = oVar2.i();
        Y.c cVar2 = (Y.c) oVar2.f41b;
        oVar2.p(x2);
        oVar2.q(jVar);
        oVar2.o(oVar);
        oVar2.r(j2);
        oVar2.f41b = cVar;
        oVar.i();
        try {
            interfaceC0176k.b(this);
            oVar.a();
            oVar2.p(bVarG);
            oVar2.q(jVarH);
            oVar2.o(oVarF);
            oVar2.r(jI);
            oVar2.f41b = cVar2;
            this.f3030e = interfaceC0176k2;
        } catch (Throwable th) {
            oVar.a();
            oVar2.p(bVarG);
            oVar2.q(jVarH);
            oVar2.o(oVarF);
            oVar2.r(jI);
            oVar2.f41b = cVar2;
            throw th;
        }
    }

    public final void f(C0101h c0101h, long j2, float f, c cVar, C0103j c0103j, int i2) {
        b bVar = this.f3029d;
        bVar.f1930d.f1928c.l(c0101h, b.b(bVar, j2, cVar, f, c0103j, i2));
    }

    @Override // E0.b
    public final long f0(long j2) {
        return this.f3029d.f0(j2);
    }

    public final void g(AbstractC0106m abstractC0106m, long j2, long j3, float f, c cVar, C0103j c0103j, int i2) {
        b bVar = this.f3029d;
        bVar.f1930d.f1928c.q(U.c.d(j2), U.c.e(j2), f.d(j3) + U.c.d(j2), f.b(j3) + U.c.e(j2), bVar.e(abstractC0106m, cVar, f, c0103j, i2, 1));
    }

    public final j getLayoutDirection() {
        return this.f3029d.f1930d.f1927b;
    }

    public final void h(AbstractC0106m abstractC0106m, long j2, long j3, long j4, float f, c cVar, C0103j c0103j, int i2) {
        b bVar = this.f3029d;
        bVar.f1930d.f1928c.o(U.c.d(j2), U.c.e(j2), f.d(j3) + U.c.d(j2), f.b(j3) + U.c.e(j2), U.a.b(j4), U.a.c(j4), bVar.e(abstractC0106m, cVar, f, c0103j, i2, 1));
    }

    @Override // X.d
    public final void i(D d2, AbstractC0106m abstractC0106m, float f, c cVar, C0103j c0103j, int i2) {
        this.f3029d.i(d2, abstractC0106m, f, cVar, c0103j, i2);
    }

    @Override // X.d
    public final void j(long j2, long j3, long j4, float f, int i2, float f2, C0103j c0103j, int i3) {
        this.f3029d.j(j2, j3, j4, f, i2, f2, c0103j, i3);
    }

    @Override // E0.b
    public final float j0(float f) {
        return this.f3029d.c() * f;
    }

    @Override // E0.b
    public final int l(float f) {
        return this.f3029d.l(f);
    }

    @Override // X.d
    public final void r(long j2, long j3, long j4, float f, c cVar, C0103j c0103j, int i2) {
        this.f3029d.r(j2, j3, j4, f, cVar, c0103j, i2);
    }

    @Override // X.d
    public final A0.o x() {
        return this.f3029d.f1931e;
    }
}
