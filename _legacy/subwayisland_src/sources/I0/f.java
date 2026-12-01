package I0;

/* JADX INFO: loaded from: classes.dex */
public final class f extends w1.j implements v1.c {
    public static final f f = new f(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f1053g = new f(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f f1054h = new f(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f f1055i = new f(1, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final f f1056j = new f(1, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1057e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i2, int i3) {
        super(i2);
        this.f1057e = i3;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        p025j1.l lVar = p025j1.l.f3281a;
        switch (this.f1057e) {
            case 0:
                ((Number) obj).longValue();
                break;
            case 1:
                break;
            case 2:
                C1.c[] cVarArr = p041q0.q.f4596a;
                ((p041q0.h) obj).c(p041q0.o.f4585q, lVar);
                break;
            case 3:
                break;
            default:
                x xVar = (x) obj;
                if (xVar.isAttachedToWindow()) {
                    xVar.l();
                }
                break;
        }
        return lVar;
    }
}
