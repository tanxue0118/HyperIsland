package p056y;

import E0.b;
import F1.AbstractC0077y;
import O.n;
import Y.a;
import p023j.z;
import p024j0.B;
import p024j0.InterfaceC0172g;
import p024j0.InterfaceC0176k;
import p024j0.r;
import p028k1.k;
import p040q.i;
import p040q.j;
import p040q.l;
import p040q.m;

/* JADX INFO: loaded from: classes.dex */
public abstract class w extends n implements InterfaceC0172g, InterfaceC0176k, r {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final i f5472q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f5473r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f5474s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final A0.i f5475t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final p058z.n f5476u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public a f5477v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f5478w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f5480y;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f5479x = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final z f5481z = new z();

    public w(i iVar, boolean z2, float f, A0.i iVar2, p058z.n nVar) {
        this.f5472q = iVar;
        this.f5473r = z2;
        this.f5474s = f;
        this.f5475t = iVar2;
        this.f5476u = nVar;
    }

    @Override // p024j0.r
    public final void T(long j2) {
        this.f5480y = true;
        b bVar = p000a.a.L(this).f3266u;
        this.f5479x = p028k1.w.Q(j2);
        float f = this.f5474s;
        this.f5478w = Float.isNaN(f) ? q.a(bVar, this.f5473r, this.f5479x) : bVar.j0(f);
        z zVar = this.f5481z;
        Object[] objArr = zVar.f3020a;
        int i2 = zVar.f3021b;
        for (int i3 = 0; i3 < i2; i3++) {
            x0((m) objArr[i3]);
        }
        k.f0(zVar.f3020a, 0, zVar.f3021b);
        zVar.f3021b = 0;
    }

    @Override // p024j0.InterfaceC0176k
    public final void b(B b2) {
        b2.b();
        a aVar = this.f5477v;
        if (aVar != null) {
            aVar.a(b2, this.f5478w, this.f5475t.v());
        }
        w0(b2);
    }

    @Override // O.n
    public final boolean l0() {
        return false;
    }

    @Override // O.n
    public final void o0() {
        AbstractC0077y.o(k0(), null, 0, new v(this, null), 3);
    }

    public abstract void v0(p040q.k kVar, long j2, float f);

    public abstract void w0(B b2);

    public final void x0(m mVar) {
        if (mVar instanceof p040q.k) {
            v0((p040q.k) mVar, this.f5479x, this.f5478w);
        } else if (mVar instanceof l) {
            y0(((l) mVar).f4506a);
        } else if (mVar instanceof j) {
            y0(((j) mVar).f4504a);
        }
    }

    public abstract void y0(p040q.k kVar);
}
