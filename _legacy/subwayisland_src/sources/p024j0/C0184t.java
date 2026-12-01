package p024j0;

import E0.a;
import p018h0.f;
import p018h0.v;
import p028k1.w;
import w1.i;

/* JADX INFO: renamed from: j0.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0184t extends L {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ C0185u f3231u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0184t(C0185u c0185u) {
        super(c0185u);
        this.f3231u = c0185u;
    }

    @Override // p018h0.m
    public final int J(int i2) {
        C0185u c0185u = this.f3231u;
        InterfaceC0183s interfaceC0183s = c0185u.f3233L;
        X x2 = c0185u.f3169p;
        i.b(x2);
        L lA0 = x2.A0();
        i.b(lA0);
        return interfaceC0183s.o(this, lA0, i2);
    }

    @Override // p018h0.m
    public final int L(int i2) {
        C0185u c0185u = this.f3231u;
        InterfaceC0183s interfaceC0183s = c0185u.f3233L;
        X x2 = c0185u.f3169p;
        i.b(x2);
        L lA0 = x2.A0();
        i.b(lA0);
        return interfaceC0183s.N(this, lA0, i2);
    }

    @Override // p024j0.K
    public final int X(f fVar) {
        int iD = w.d(this, fVar);
        this.f3124t.put(fVar, Integer.valueOf(iD));
        return iD;
    }

    @Override // p018h0.m
    public final v f(long j2) {
        U(j2);
        new a(j2);
        C0185u c0185u = this.f3231u;
        c0185u.getClass();
        InterfaceC0183s interfaceC0183s = c0185u.f3233L;
        X x2 = c0185u.f3169p;
        i.b(x2);
        L lA0 = x2.A0();
        i.b(lA0);
        L.q0(this, interfaceC0183s.g(this, lA0, j2));
        return this;
    }

    @Override // p018h0.m
    public final int g(int i2) {
        C0185u c0185u = this.f3231u;
        InterfaceC0183s interfaceC0183s = c0185u.f3233L;
        X x2 = c0185u.f3169p;
        i.b(x2);
        L lA0 = x2.A0();
        i.b(lA0);
        return interfaceC0183s.Y(this, lA0, i2);
    }

    @Override // p018h0.m
    public final int q(int i2) {
        C0185u c0185u = this.f3231u;
        InterfaceC0183s interfaceC0183s = c0185u.f3233L;
        X x2 = c0185u.f3169p;
        i.b(x2);
        L lA0 = x2.A0();
        i.b(lA0);
        return interfaceC0183s.E(this, lA0, i2);
    }
}
