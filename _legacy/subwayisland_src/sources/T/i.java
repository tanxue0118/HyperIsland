package T;

/* JADX INFO: loaded from: classes.dex */
public final class i extends w1.j implements v1.c {
    public static final i f = new i(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f1644g = new i(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i f1645h = new i(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final i f1646i = new i(1, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final i f1647j = new i(1, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1648e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(int i2, int i3) {
        super(i2);
        this.f1648e = i3;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f1648e) {
            case 0:
                ((j) obj).c(false);
                return p025j1.l.f3281a;
            case 1:
                int i2 = ((b) obj).f1634a;
                return o.f1660b;
            case 2:
                int i3 = ((b) obj).f1634a;
                return o.f1660b;
            case 3:
                return Boolean.valueOf(d.B((s) obj));
            default:
                return Boolean.valueOf(d.B((s) obj));
        }
    }
}
