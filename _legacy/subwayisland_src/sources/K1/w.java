package K1;

import F1.n0;

/* JADX INFO: loaded from: classes.dex */
public final class w extends w1.j implements v1.e {
    public static final w f = new w(2, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final w f1339g = new w(2, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final w f1340h = new w(2, 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1341e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(int i2, int i3) {
        super(i2);
        this.f1341e = i3;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        switch (this.f1341e) {
            case 0:
                p035n1.g gVar = (p035n1.g) obj2;
                if (!(gVar instanceof n0)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? gVar : Integer.valueOf(iIntValue + 1);
            case 1:
                n0 n0Var = (n0) obj;
                p035n1.g gVar2 = (p035n1.g) obj2;
                if (n0Var != null) {
                    return n0Var;
                }
                if (gVar2 instanceof n0) {
                    return (n0) gVar2;
                }
                return null;
            default:
                return (y) obj;
        }
    }
}
