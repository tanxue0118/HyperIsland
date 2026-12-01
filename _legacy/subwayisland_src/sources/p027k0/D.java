package p027k0;

import U.d;
import java.util.Comparator;
import p025j1.f;
import p041q0.l;

/* JADX INFO: loaded from: classes.dex */
public final class D implements Comparator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final D f3306b = new D(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final D f3307c = new D(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final D f3308d = new D(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3309a;

    public /* synthetic */ D(int i2) {
        this.f3309a = i2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f3309a) {
            case 0:
                d dVarF = ((l) obj).f();
                d dVarF2 = ((l) obj2).f();
                int iCompare = Float.compare(dVarF.f1683a, dVarF2.f1683a);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompare2 = Float.compare(dVarF.f1684b, dVarF2.f1684b);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompare3 = Float.compare(dVarF.f1686d, dVarF2.f1686d);
                return iCompare3 != 0 ? iCompare3 : Float.compare(dVarF.f1685c, dVarF2.f1685c);
            case 1:
                d dVarF3 = ((l) obj).f();
                d dVarF4 = ((l) obj2).f();
                int iCompare4 = Float.compare(dVarF4.f1685c, dVarF3.f1685c);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                int iCompare5 = Float.compare(dVarF3.f1684b, dVarF4.f1684b);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                int iCompare6 = Float.compare(dVarF3.f1686d, dVarF4.f1686d);
                return iCompare6 != 0 ? iCompare6 : Float.compare(dVarF4.f1683a, dVarF3.f1683a);
            default:
                f fVar = (f) obj;
                f fVar2 = (f) obj2;
                int iCompare7 = Float.compare(((d) fVar.f3275d).f1684b, ((d) fVar2.f3275d).f1684b);
                return iCompare7 != 0 ? iCompare7 : Float.compare(((d) fVar.f3275d).f1686d, ((d) fVar2.f3275d).f1686d);
        }
    }
}
