package D1;

/* JADX INFO: loaded from: classes.dex */
public final class m extends w1.j implements v1.c {
    public static final m f = new m(1, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f698e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(int i2, int i3) {
        super(i2);
        this.f698e = i3;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f698e) {
            case 0:
                return Boolean.valueOf(obj == null);
            default:
                w1.i.e(obj, "it");
                return p011e.f.f2506e.d();
        }
    }
}
