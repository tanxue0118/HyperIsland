package C;

import android.os.Looper;

/* JADX INFO: renamed from: C.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0000a extends w1.j implements v1.a {
    public static final C0000a f = new C0000a(0, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0000a f438g = new C0000a(0, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f439e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0000a(int i2, int i3) {
        super(i2);
        this.f439e = i3;
    }

    @Override // v1.a
    public final Object d() {
        switch (this.f439e) {
            case 0:
                return Looper.getMainLooper() != null ? I.f329d : K0.f344d;
            default:
                C0006d.t("Unexpected call to default provider");
                throw null;
        }
    }
}
