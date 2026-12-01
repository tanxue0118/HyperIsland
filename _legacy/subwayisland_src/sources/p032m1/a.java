package p032m1;

import C.C0;
import java.io.Serializable;
import java.util.Comparator;
import v1.c;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Serializable f3874b;

    public /* synthetic */ a(int i2, Serializable serializable) {
        this.f3873a = i2;
        this.f3874b = serializable;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f3873a) {
            case 0:
                for (c cVar : (c[]) this.f3874b) {
                    int iF = b.f((Comparable) cVar.j(obj), (Comparable) cVar.j(obj2));
                    if (iF != 0) {
                        return iF;
                    }
                }
                return 0;
            default:
                return ((Number) ((C0) this.f3874b).g(obj, obj2)).intValue();
        }
    }
}
