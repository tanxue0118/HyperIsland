package F1;

/* JADX INFO: renamed from: F1.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0069p extends w1.j implements v1.e {
    public static final C0069p f = new C0069p(2, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0069p f834g = new C0069p(2, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f835e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0069p(int i2, int i3) {
        super(i2);
        this.f835e = i3;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        switch (this.f835e) {
            case 0:
                return ((p035n1.i) obj).t((p035n1.g) obj2);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            default:
                return ((p035n1.i) obj).t((p035n1.g) obj2);
        }
    }
}
