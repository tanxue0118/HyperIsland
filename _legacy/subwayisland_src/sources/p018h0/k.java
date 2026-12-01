package p018h0;

import E0.j;
import p024j0.K;
import p027k0.C0234w;

/* JADX INFO: loaded from: classes.dex */
public final class k extends u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2752c;

    public /* synthetic */ k(int i2, Object obj) {
        this.f2751b = i2;
        this.f2752c = obj;
    }

    @Override // p018h0.u
    public final j b() {
        switch (this.f2751b) {
            case 0:
                return ((K) this.f2752c).getLayoutDirection();
            default:
                return ((C0234w) this.f2752c).getLayoutDirection();
        }
    }

    @Override // p018h0.u
    public final int c() {
        switch (this.f2751b) {
            case 0:
                return ((K) this.f2752c).P();
            default:
                return ((C0234w) this.f2752c).getRoot().f3239A.f3096q.f2760d;
        }
    }
}
