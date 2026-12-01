package p038p;

import E0.i;
import F1.AbstractC0077y;
import F1.C0068o;
import O.n;
import U.c;
import U.d;
import U.f;
import p000a.a;
import p010d0.h;
import p018h0.j;
import p024j0.InterfaceC0172g;
import p024j0.X;
import p024j0.r;
import p028k1.w;

/* JADX INFO: renamed from: p.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0297k extends n implements r, InterfaceC0172g {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public M f4329q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final q0 f4330r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f4331s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public InterfaceC0288d f4332t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public j f4334v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public d f4335w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f4336x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f4338z;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final h f4333u = new h(1);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f4337y = 0;

    public C0297k(M m2, q0 q0Var, boolean z2, InterfaceC0288d interfaceC0288d) {
        this.f4329q = m2;
        this.f4330r = q0Var;
        this.f4331s = z2;
        this.f4332t = interfaceC0288d;
    }

    public static final float v0(C0297k c0297k, InterfaceC0288d interfaceC0288d) {
        d dVar;
        float fA;
        int iCompare;
        if (i.a(c0297k.f4337y, 0L)) {
            return 0.0f;
        }
        E.d dVar2 = c0297k.f4333u.f2444a;
        int i2 = dVar2.f;
        if (i2 > 0) {
            int i3 = i2 - 1;
            Object[] objArr = dVar2.f706d;
            dVar = null;
            do {
                d dVar3 = (d) ((C0294h) objArr[i3]).f4294a.d();
                if (dVar3 != null) {
                    long jC = a.c(dVar3.c(), dVar3.b());
                    long jQ = w.Q(c0297k.f4337y);
                    int iOrdinal = c0297k.f4329q.ordinal();
                    if (iOrdinal == 0) {
                        iCompare = Float.compare(f.b(jC), f.b(jQ));
                    } else {
                        if (iOrdinal != 1) {
                            throw new C0068o();
                        }
                        iCompare = Float.compare(f.d(jC), f.d(jQ));
                    }
                    if (iCompare > 0) {
                        if (dVar != null) {
                            break;
                        }
                        dVar = dVar3;
                        break;
                    }
                    dVar = dVar3;
                    i3--;
                } else {
                    i3--;
                }
            } while (i3 >= 0);
        } else {
            dVar = null;
        }
        if (dVar == null) {
            d dVarW0 = c0297k.f4336x ? c0297k.w0() : null;
            if (dVarW0 == null) {
                return 0.0f;
            }
            dVar = dVarW0;
        }
        long jQ2 = w.Q(c0297k.f4337y);
        int iOrdinal2 = c0297k.f4329q.ordinal();
        if (iOrdinal2 == 0) {
            float f = dVar.f1686d;
            float f2 = dVar.f1684b;
            fA = interfaceC0288d.a(f2, f - f2, f.b(jQ2));
        } else {
            if (iOrdinal2 != 1) {
                throw new C0068o();
            }
            float f3 = dVar.f1685c;
            float f4 = dVar.f1683a;
            fA = interfaceC0288d.a(f4, f3 - f4, f.d(jQ2));
        }
        return fA;
    }

    @Override // p024j0.r
    public final void T(long j2) {
        int iF;
        d dVarW0;
        long j3 = this.f4337y;
        this.f4337y = j2;
        int iOrdinal = this.f4329q.ordinal();
        if (iOrdinal == 0) {
            iF = w1.i.f((int) (j2 & 4294967295L), (int) (4294967295L & j3));
        } else {
            if (iOrdinal != 1) {
                throw new C0068o();
            }
            iF = w1.i.f((int) (j2 >> 32), (int) (j3 >> 32));
        }
        if (iF < 0 && (dVarW0 = w0()) != null) {
            d dVar = this.f4335w;
            if (dVar == null) {
                dVar = dVarW0;
            }
            if (!this.f4338z && !this.f4336x && x0(dVar, j3) && !x0(dVarW0, j2)) {
                this.f4336x = true;
                y0();
            }
            this.f4335w = dVarW0;
        }
    }

    @Override // O.n
    public final boolean l0() {
        return false;
    }

    public final d w0() {
        if (!this.f1557p) {
            return null;
        }
        X xK = a.K(this);
        j jVar = this.f4334v;
        if (jVar != null) {
            if (!jVar.F()) {
                jVar = null;
            }
            if (jVar != null) {
                return xK.N(jVar, false);
            }
        }
        return null;
    }

    public final boolean x0(d dVar, long j2) {
        long jZ0 = z0(dVar, j2);
        return Math.abs(c.d(jZ0)) <= 0.5f && Math.abs(c.e(jZ0)) <= 0.5f;
    }

    public final void y0() {
        InterfaceC0288d interfaceC0288d = this.f4332t;
        if (interfaceC0288d == null) {
            interfaceC0288d = (InterfaceC0288d) w.u(this, AbstractC0293g.f4288a);
        }
        if (this.f4338z) {
            throw new IllegalStateException("launchAnimation called when previous animation was running");
        }
        AbstractC0077y.o(k0(), null, 4, new C0296j(this, new E0(interfaceC0288d.b()), interfaceC0288d, null), 1);
    }

    public final long z0(d dVar, long j2) {
        long jQ = w.Q(j2);
        int iOrdinal = this.f4329q.ordinal();
        if (iOrdinal == 0) {
            InterfaceC0288d interfaceC0288d = this.f4332t;
            if (interfaceC0288d == null) {
                interfaceC0288d = (InterfaceC0288d) w.u(this, AbstractC0293g.f4288a);
            }
            float f = dVar.f1686d;
            float f2 = dVar.f1684b;
            return a.b(0.0f, interfaceC0288d.a(f2, f - f2, f.b(jQ)));
        }
        if (iOrdinal != 1) {
            throw new C0068o();
        }
        InterfaceC0288d interfaceC0288d2 = this.f4332t;
        if (interfaceC0288d2 == null) {
            interfaceC0288d2 = (InterfaceC0288d) w.u(this, AbstractC0293g.f4288a);
        }
        float f3 = dVar.f1685c;
        float f4 = dVar.f1683a;
        return a.b(interfaceC0288d2.a(f4, f3 - f4, f.d(jQ)), 0.0f);
    }
}
