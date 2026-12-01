package C;

/* JADX INFO: renamed from: C.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0016i extends w1.j implements v1.e {
    public static final C0016i f = new C0016i(2, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0016i f467g = new C0016i(2, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f468e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0016i(int i2, int i3) {
        super(i2);
        this.f468e = i3;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        switch (this.f468e) {
            case 0:
                r rVar = (r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.y()) {
                    rVar.L();
                }
                break;
            default:
                r rVar2 = (r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.y()) {
                    rVar2.L();
                }
                break;
        }
        return p025j1.l.f3281a;
    }
}
