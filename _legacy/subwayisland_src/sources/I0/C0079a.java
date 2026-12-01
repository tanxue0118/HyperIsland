package I0;

import java.util.UUID;

/* JADX INFO: renamed from: I0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0079a extends w1.j implements v1.a {
    public static final C0079a f = new C0079a(0, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0079a f1041g = new C0079a(0, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1042e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0079a(int i2, int i3) {
        super(i2);
        this.f1042e = i3;
    }

    @Override // v1.a
    public final Object d() {
        switch (this.f1042e) {
            case 0:
                return "DEFAULT_TEST_TAG";
            default:
                return UUID.randomUUID();
        }
    }
}
