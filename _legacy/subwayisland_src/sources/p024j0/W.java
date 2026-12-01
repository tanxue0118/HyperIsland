package p024j0;

import O.n;
import p025j1.l;
import p028k1.w;
import v1.a;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class W extends j implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3149e;
    public final /* synthetic */ X f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n f3150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ U f3151h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f3152i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0179n f3153j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f3154k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f3155l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ float f3156m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ W(X x2, n nVar, U u2, long j2, C0179n c0179n, boolean z2, boolean z3, float f, int i2) {
        super(0);
        this.f3149e = i2;
        this.f = x2;
        this.f3150g = nVar;
        this.f3151h = u2;
        this.f3152i = j2;
        this.f3153j = c0179n;
        this.f3154k = z2;
        this.f3155l = z3;
        this.f3156m = f;
    }

    @Override // v1.a
    public final Object d() {
        switch (this.f3149e) {
            case 0:
                n nVarG = w.g(this.f3150g, this.f3151h.a());
                boolean z2 = this.f3155l;
                X x2 = this.f;
                U u2 = this.f3151h;
                long j2 = this.f3152i;
                C0179n c0179n = this.f3153j;
                boolean z3 = this.f3154k;
                if (nVarG == null) {
                    x2.H0(u2, j2, c0179n, z3, z2);
                } else {
                    x2.getClass();
                    float f = this.f3156m;
                    c0179n.b(nVarG, f, z2, new W(x2, nVarG, u2, j2, c0179n, z3, z2, f, 0));
                }
                break;
            default:
                this.f.S0(w.g(this.f3150g, this.f3151h.a()), this.f3151h, this.f3152i, this.f3153j, this.f3154k, this.f3155l, this.f3156m);
                break;
        }
        return l.f3281a;
    }
}
