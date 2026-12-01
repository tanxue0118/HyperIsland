package A0;

import V.AbstractC0106m;
import V.G;
import p024j0.H;
import p024j0.L;

/* JADX INFO: loaded from: classes.dex */
public final class e extends w1.j implements v1.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f20e;
    public final /* synthetic */ long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f21g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(Object obj, long j2, int i2) {
        super(0);
        this.f20e = i2;
        this.f21g = obj;
        this.f = j2;
    }

    @Override // v1.a
    public final Object d() {
        switch (this.f20e) {
            case 0:
                return ((G) ((AbstractC0106m) this.f21g)).D(this.f);
            default:
                L lA0 = ((H) this.f21g).a().A0();
                w1.i.b(lA0);
                lA0.f(this.f);
                return p025j1.l.f3281a;
        }
    }
}
