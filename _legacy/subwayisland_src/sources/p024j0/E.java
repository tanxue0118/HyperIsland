package p024j0;

import p004b0.c;
import p018h0.u;
import p025j1.l;
import p027k0.C0234w;
import v1.a;
import w1.i;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class E extends j implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H f3035e;
    public final /* synthetic */ d0 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f3036g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(H h2, d0 d0Var, long j2) {
        super(0);
        this.f3035e = h2;
        this.f = d0Var;
        this.f3036g = j2;
    }

    @Override // v1.a
    public final Object d() {
        L lA0;
        H h2 = this.f3035e;
        u placementScope = null;
        if (c.J(h2.f3081a)) {
            X x2 = h2.a().f3170q;
            if (x2 != null) {
                placementScope = x2.f3116l;
            }
        } else {
            X x3 = h2.a().f3170q;
            if (x3 != null && (lA0 = x3.A0()) != null) {
                placementScope = lA0.f3116l;
            }
        }
        if (placementScope == null) {
            placementScope = ((C0234w) this.f).getPlacementScope();
        }
        L lA1 = h2.a().A0();
        i.b(lA1);
        u.e(placementScope, lA1, this.f3036g);
        return l.f3281a;
    }
}
