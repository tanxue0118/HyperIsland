package V0;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f1833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t f1834b;

    public s(int i2) {
        this.f1833a = new SparseArray(i2);
    }

    public final void a(t tVar, int i2, int i3) {
        int iA = tVar.a(i2);
        SparseArray sparseArray = this.f1833a;
        s sVar = sparseArray == null ? null : (s) sparseArray.get(iA);
        if (sVar == null) {
            sVar = new s(1);
            sparseArray.put(tVar.a(i2), sVar);
        }
        if (i3 > i2) {
            sVar.a(tVar, i2 + 1, i3);
        } else {
            sVar.f1834b = tVar;
        }
    }
}
