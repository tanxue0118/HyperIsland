package p033n;

import C.AbstractC0002b;
import C.C0006d;
import C.C0025m0;
import C.G;
import C.L;
import C.Q0;
import I1.i;
import L.k;
import M.p;
import o1.a;
import p025j1.l;
import p031m0.b;
import p038p.j0;
import p038p.p0;
import p1.c;

/* JADX INFO: loaded from: classes.dex */
public final class n0 implements j0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final i f4018i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0025m0 f4019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0025m0 f4020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p040q.i f4021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0025m0 f4022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4023e;
    public final b f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final L f4024g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final L f4025h;

    static {
        l0 l0Var = l0.f4008e;
        C0273q c0273q = C0273q.f4042h;
        i iVar = k.f1363a;
        f4018i = new i(l0Var, 2, c0273q);
    }

    public n0(int i2) {
        int i3 = AbstractC0002b.f442b;
        this.f4019a = new C0025m0(i2);
        this.f4020b = new C0025m0(0);
        this.f4021c = new p040q.i();
        this.f4022d = new C0025m0(Integer.MAX_VALUE);
        this.f = new b(new G(23, this));
        this.f4024g = C0006d.y(new m0(this, 1));
        this.f4025h = C0006d.y(new m0(this, 0));
    }

    @Override // p038p.j0
    public final boolean a() {
        return ((Boolean) this.f4024g.getValue()).booleanValue();
    }

    @Override // p038p.j0
    public final boolean b() {
        return this.f.b();
    }

    @Override // p038p.j0
    public final float c(float f) {
        return this.f.c(f);
    }

    @Override // p038p.j0
    public final boolean d() {
        return ((Boolean) this.f4025h.getValue()).booleanValue();
    }

    @Override // p038p.j0
    public final Object e(int i2, p0 p0Var, c cVar) {
        Object objE = this.f.e(i2, p0Var, cVar);
        return objE == a.f4158d ? objE : l.f3281a;
    }

    public final int f() {
        C0025m0 c0025m0 = this.f4019a;
        return ((Q0) p.t(c0025m0.f476e, c0025m0)).f400c;
    }
}
