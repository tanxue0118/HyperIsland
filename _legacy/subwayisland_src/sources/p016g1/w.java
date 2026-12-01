package p016g1;

import java.util.Comparator;
import java.util.Map;
import p032m1.b;
import p045s0.C0324d;

/* JADX INFO: loaded from: classes.dex */
public final class w implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2710a;

    public /* synthetic */ w(int i2) {
        this.f2710a = i2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f2710a) {
            case 0:
                return b.f(Long.valueOf(((v) ((Map.Entry) obj2).getValue()).f2709c), Long.valueOf(((v) ((Map.Entry) obj).getValue()).f2709c));
            default:
                return b.f(Integer.valueOf(((C0324d) obj).f4744b), Integer.valueOf(((C0324d) obj2).f4744b));
        }
    }
}
