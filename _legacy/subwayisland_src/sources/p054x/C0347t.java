package p054x;

import v1.a;
import w1.j;

/* JADX INFO: renamed from: x.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0347t extends j implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0342n f5344e;
    public final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0347t(C0342n c0342n, int i2) {
        super(0);
        this.f5344e = c0342n;
        this.f = i2;
    }

    @Override // v1.a
    public final Object d() {
        return Integer.valueOf(this.f5344e.f.e(this.f));
    }
}
