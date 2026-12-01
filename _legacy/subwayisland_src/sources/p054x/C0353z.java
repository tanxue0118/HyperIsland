package p054x;

import v1.a;
import w1.j;

/* JADX INFO: renamed from: x.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0353z extends j implements a {
    public static final C0353z f = new C0353z(0, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0353z f5356g = new C0353z(0, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0353z f5357h = new C0353z(0, 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5358e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0353z(int i2, int i3) {
        super(i2);
        this.f5358e = i3;
    }

    @Override // v1.a
    public final Object d() {
        switch (this.f5358e) {
            case 0:
                return new d0(1L);
            case 1:
                return null;
            default:
                return i0.f5308b;
        }
    }
}
