package H0;

import android.os.Parcelable;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class j extends w1.j implements v1.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f937e;
    public final /* synthetic */ t f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(t tVar, int i2) {
        super(0);
        this.f937e = i2;
        this.f = tVar;
    }

    @Override // v1.a
    public final Object d() {
        switch (this.f937e) {
            case 0:
                this.f.getLayoutNode().v();
                return p025j1.l.f3281a;
            case 1:
                t tVar = this.f;
                if (tVar.f941h && tVar.isAttachedToWindow() && tVar.getView().getParent() == tVar) {
                    tVar.getSnapshotObserver().a(tVar, b.f, tVar.getUpdate());
                }
                return p025j1.l.f3281a;
            case 2:
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                this.f.f989z.saveHierarchyState(sparseArray);
                return sparseArray;
            case 3:
                t tVar2 = this.f;
                tVar2.getReleaseBlock().j(tVar2.f989z);
                t.f(tVar2);
                return p025j1.l.f3281a;
            case 4:
                t tVar3 = this.f;
                tVar3.getResetBlock().j(tVar3.f989z);
                return p025j1.l.f3281a;
            default:
                t tVar4 = this.f;
                tVar4.getUpdateBlock().j(tVar4.f989z);
                return p025j1.l.f3281a;
        }
    }
}
