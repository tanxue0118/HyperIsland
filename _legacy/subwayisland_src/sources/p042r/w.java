package p042r;

import O.n;
import p024j0.g0;

/* JADX INFO: loaded from: classes.dex */
public final class w extends n implements g0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f4665q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4666r;

    @Override // p024j0.g0
    public final Object K(Object obj) {
        B b2 = obj instanceof B ? (B) obj : null;
        if (b2 == null) {
            b2 = new B();
            b2.f4601a = 0.0f;
            b2.f4602b = true;
        }
        b2.f4601a = this.f4665q;
        b2.f4602b = this.f4666r;
        return b2;
    }
}
