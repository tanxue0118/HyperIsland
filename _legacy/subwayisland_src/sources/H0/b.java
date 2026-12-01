package H0;

/* JADX INFO: loaded from: classes.dex */
public final class b extends w1.j implements v1.c {
    public static final b f = new b(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f915g = new b(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f916h = new b(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f917i = new b(1, 3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f918e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i2, int i3) {
        super(i2);
        this.f918e = i3;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f918e) {
            case 0:
                k kVar = (k) obj;
                kVar.getHandler().post(new a(1, kVar.f950q));
                break;
            case 1:
                break;
            case 2:
                break;
            default:
                break;
        }
        return p025j1.l.f3281a;
    }
}
