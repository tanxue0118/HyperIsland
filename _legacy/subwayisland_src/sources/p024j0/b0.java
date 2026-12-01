package p024j0;

import java.util.Comparator;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements Comparator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b0 f3183b = new b0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3184a;

    public /* synthetic */ b0(int i2) {
        this.f3184a = i2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f3184a) {
            case 0:
                C0190z c0190z = (C0190z) obj;
                C0190z c0190z2 = (C0190z) obj2;
                int iF = i.f(c0190z2.f3259n, c0190z.f3259n);
                return iF != 0 ? iF : i.f(c0190z.hashCode(), c0190z2.hashCode());
            default:
                C0190z c0190z3 = (C0190z) obj;
                C0190z c0190z4 = (C0190z) obj2;
                int iF2 = i.f(c0190z3.f3259n, c0190z4.f3259n);
                return iF2 != 0 ? iF2 : i.f(c0190z3.hashCode(), c0190z4.hashCode());
        }
    }
}
