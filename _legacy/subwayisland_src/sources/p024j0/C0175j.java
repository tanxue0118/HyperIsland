package p024j0;

import java.util.LinkedHashMap;
import v1.a;
import w1.j;

/* JADX INFO: renamed from: j0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0175j extends j implements a {
    public static final C0175j f = new C0175j(0, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0175j f3208g = new C0175j(0, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3209e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0175j(int i2, int i3) {
        super(i2);
        this.f3209e = i3;
    }

    @Override // v1.a
    public final Object d() {
        switch (this.f3209e) {
            case 0:
                return new LinkedHashMap();
            default:
                return new C0190z(3, 0, false);
        }
    }
}
