package p033n;

import E0.j;
import F1.C0068o;
import O.n;
import U.e;
import V.A;
import V.AbstractC0106m;
import V.C;
import V.C0101h;
import V.I;
import V.q;
import V.z;
import X.b;
import X.d;
import X.f;
import p000a.a;
import p004b0.c;
import p024j0.B;
import p024j0.D;
import p024j0.InterfaceC0176k;
import p024j0.Z;
import w1.i;
import w1.t;

/* JADX INFO: renamed from: n.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0271o extends n implements InterfaceC0176k, Z {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f4026q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public AbstractC0106m f4027r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f4028s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public I f4029t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f4030u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public j f4031v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public C f4032w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public I f4033x;

    @Override // p024j0.Z
    public final void X() {
        this.f4030u = 9205357640488583168L;
        this.f4031v = null;
        this.f4032w = null;
        this.f4033x = null;
        a.x(this);
    }

    @Override // p024j0.InterfaceC0176k
    public final void b(B b2) {
        C0101h c0101h;
        C0101h c0101h2;
        if (this.f4029t == AbstractC0106m.f1767a) {
            if (!q.c(this.f4026q, q.f1774g)) {
                b2.r(this.f4026q, 0L, (58 & 4) != 0 ? d.g0(b2.a(), 0L) : 0L, 1.0f, f.f1934b, null, (58 & 64) != 0 ? 3 : 0);
            }
            AbstractC0106m abstractC0106m = this.f4027r;
            if (abstractC0106m != null) {
                d.v(b2, abstractC0106m, 0L, 0L, this.f4028s, null, 118);
            }
        } else {
            t tVar = new t();
            b bVar = b2.f3029d;
            if (U.f.a(bVar.a(), this.f4030u) && b2.getLayoutDirection() == this.f4031v && i.a(this.f4033x, this.f4029t)) {
                C c2 = this.f4032w;
                i.b(c2);
                tVar.f5165d = c2;
            } else {
                a.D(this, new D(tVar, this, b2, 3));
            }
            this.f4032w = (C) tVar.f5165d;
            this.f4030u = bVar.a();
            this.f4031v = b2.getLayoutDirection();
            this.f4033x = this.f4029t;
            Object obj = tVar.f5165d;
            i.b(obj);
            C c3 = (C) obj;
            boolean zC = q.c(this.f4026q, q.f1774g);
            f fVar = f.f1934b;
            if (!zC) {
                long j2 = this.f4026q;
                if (c3 instanceof A) {
                    U.d dVar = ((A) c3).f1696a;
                    b2.r(j2, a.b(dVar.f1683a, dVar.f1684b), a.c(dVar.c(), dVar.b()), 1.0f, fVar, null, 3);
                } else {
                    if (c3 instanceof V.B) {
                        V.B b3 = (V.B) c3;
                        C0101h c0101h3 = b3.f1698b;
                        if (c0101h3 != null) {
                            c0101h2 = c0101h3;
                        } else {
                            e eVar = b3.f1697a;
                            float fB = U.a.b(eVar.f1693h);
                            long jB = a.b(eVar.f1687a, eVar.f1688b);
                            long jC = a.c(eVar.b(), eVar.a());
                            long jC2 = c.c(fB, fB);
                            bVar.f1930d.f1928c.o(U.c.d(jB), U.c.e(jB), U.f.d(jC) + U.c.d(jB), U.f.b(jC) + U.c.e(jB), U.a.b(jC2), U.a.c(jC2), b.b(bVar, j2, fVar, 1.0f, null, 3));
                        }
                    } else {
                        if (!(c3 instanceof z)) {
                            throw new C0068o();
                        }
                        c0101h2 = ((z) c3).f1787a;
                    }
                    b2.f(c0101h2, j2, 1.0f, fVar, null, 3);
                }
            }
            AbstractC0106m abstractC0106m2 = this.f4027r;
            if (abstractC0106m2 != null) {
                float f = this.f4028s;
                if (c3 instanceof A) {
                    U.d dVar2 = ((A) c3).f1696a;
                    b2.g(abstractC0106m2, a.b(dVar2.f1683a, dVar2.f1684b), a.c(dVar2.c(), dVar2.b()), f, fVar, null, 3);
                } else {
                    if (c3 instanceof V.B) {
                        V.B b4 = (V.B) c3;
                        c0101h = b4.f1698b;
                        if (c0101h == null) {
                            e eVar2 = b4.f1697a;
                            float fB2 = U.a.b(eVar2.f1693h);
                            b2.h(abstractC0106m2, a.b(eVar2.f1687a, eVar2.f1688b), a.c(eVar2.b(), eVar2.a()), c.c(fB2, fB2), f, fVar, null, 3);
                        }
                    } else {
                        if (!(c3 instanceof z)) {
                            throw new C0068o();
                        }
                        c0101h = ((z) c3).f1787a;
                    }
                    b2.i(c0101h, abstractC0106m2, f, fVar, null, 3);
                }
            }
        }
        b2.b();
    }
}
