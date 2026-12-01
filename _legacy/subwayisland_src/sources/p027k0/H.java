package p027k0;

import java.util.Comparator;
import p023j.u;
import p024j0.C0190z;
import p032m1.b;
import p041q0.l;

/* JADX INFO: loaded from: classes.dex */
public final class H implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3326b;

    public /* synthetic */ H(int i2, Object obj) {
        this.f3325a = i2;
        this.f3326b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f3325a) {
            case 0:
                int iCompare = ((Comparator) this.f3326b).compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                return C0190z.f3238N.compare(((l) obj).f4549c, ((l) obj2).f4549c);
            case 1:
                int iCompare2 = ((H) this.f3326b).compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : b.f(Integer.valueOf(((l) obj).f4552g), Integer.valueOf(((l) obj2).f4552g));
            default:
                long jLongValue = ((Number) obj).longValue();
                u uVar = (u) this.f3326b;
                return b.f(Integer.valueOf(uVar.b(jLongValue)), Integer.valueOf(uVar.b(((Number) obj2).longValue())));
        }
    }

    public H(Comparator comparator) {
        this.f3325a = 0;
        this.f3326b = comparator;
    }
}
