package p024j0;

import O.n;
import V.AbstractC0106m;
import V.C0099f;
import V.o;
import V.q;
import Y.c;
import p018h0.f;
import p018h0.v;
import p027k0.C0234w;
import p028k1.w;
import w1.i;

/* JADX INFO: renamed from: j0.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0185u extends X {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final C0099f f3232N;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public InterfaceC0183s f3233L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public C0184t f3234M;

    static {
        C0099f c0099fF = AbstractC0106m.f();
        c0099fF.e(q.f1773e);
        c0099fF.f1753a.setStrokeWidth(1.0f);
        c0099fF.j(1);
        f3232N = c0099fF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0185u(C0190z c0190z, InterfaceC0183s interfaceC0183s) {
        super(c0190z);
        this.f3233L = interfaceC0183s;
        this.f3234M = c0190z.f != null ? new C0184t(this) : null;
        if ((((n) interfaceC0183s).f1546d.f & 512) != 0) {
            throw new ClassCastException();
        }
    }

    @Override // p024j0.X
    public final L A0() {
        return this.f3234M;
    }

    @Override // p024j0.X
    public final n C0() {
        return ((n) this.f3233L).f1546d;
    }

    @Override // p018h0.m
    public final int J(int i2) {
        InterfaceC0183s interfaceC0183s = this.f3233L;
        X x2 = this.f3169p;
        i.b(x2);
        return interfaceC0183s.o(this, x2, i2);
    }

    @Override // p018h0.m
    public final int L(int i2) {
        InterfaceC0183s interfaceC0183s = this.f3233L;
        X x2 = this.f3169p;
        i.b(x2);
        return interfaceC0183s.N(this, x2, i2);
    }

    @Override // p024j0.X
    public final void O0(o oVar, c cVar) {
        X x2 = this.f3169p;
        i.b(x2);
        x2.u0(oVar, cVar);
        if (((C0234w) C.a(this.f3168o)).getShowLayoutBounds()) {
            v0(oVar, f3232N);
        }
    }

    @Override // p018h0.v
    public final void R(long j2, float f, v1.c cVar) {
        P0(j2, f, cVar);
        if (this.f3114j) {
            return;
        }
        N0();
        l0().f();
        i.b(this.f3169p);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W0(InterfaceC0183s interfaceC0183s) {
        if (!interfaceC0183s.equals(this.f3233L) && (((n) interfaceC0183s).f1546d.f & 512) != 0) {
            throw new ClassCastException();
        }
        this.f3233L = interfaceC0183s;
    }

    @Override // p024j0.K
    public final int X(f fVar) {
        C0184t c0184t = this.f3234M;
        if (c0184t == null) {
            return w.d(this, fVar);
        }
        Integer num = (Integer) c0184t.f3124t.get(fVar);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // p018h0.m
    public final v f(long j2) {
        U(j2);
        InterfaceC0183s interfaceC0183s = this.f3233L;
        X x2 = this.f3169p;
        i.b(x2);
        R0(interfaceC0183s.g(this, x2, j2));
        M0();
        return this;
    }

    @Override // p018h0.m
    public final int g(int i2) {
        InterfaceC0183s interfaceC0183s = this.f3233L;
        X x2 = this.f3169p;
        i.b(x2);
        return interfaceC0183s.Y(this, x2, i2);
    }

    @Override // p018h0.m
    public final int q(int i2) {
        InterfaceC0183s interfaceC0183s = this.f3233L;
        X x2 = this.f3169p;
        i.b(x2);
        return interfaceC0183s.E(this, x2, i2);
    }

    @Override // p024j0.X
    public final void x0() {
        if (this.f3234M == null) {
            this.f3234M = new C0184t(this);
        }
    }
}
