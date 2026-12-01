package H0;

import C.C0030p;
import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import p024j0.d0;
import p027k0.AbstractC0191a;

/* JADX INFO: loaded from: classes.dex */
public final class t extends k {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final p007c0.d f984A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public L.c f985B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public v1.c f986C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public v1.c f987D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public v1.c f988E;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final View f989z;

    public t(Context context, v1.c cVar, C0030p c0030p, L.d dVar, int i2, d0 d0Var) {
        View view = (View) cVar.j(context);
        p007c0.d dVar2 = new p007c0.d();
        super(context, c0030p, i2, dVar2, view, d0Var);
        this.f989z = view;
        this.f984A = dVar2;
        setClipChildren(false);
        String strValueOf = String.valueOf(i2);
        Object objA = dVar != null ? dVar.a(strValueOf) : null;
        SparseArray<Parcelable> sparseArray = objA instanceof SparseArray ? (SparseArray) objA : null;
        if (sparseArray != null) {
            view.restoreHierarchyState(sparseArray);
        }
        if (dVar != null) {
            setSavableRegistryEntry(dVar.b(strValueOf, new j(this, 2)));
        }
        b bVar = b.f917i;
        this.f986C = bVar;
        this.f987D = bVar;
        this.f988E = bVar;
    }

    public static final void f(t tVar) {
        tVar.setSavableRegistryEntry(null);
    }

    private final void setSavableRegistryEntry(L.c cVar) {
        L.c cVar2 = this.f985B;
        if (cVar2 != null) {
            ((A0.o) cVar2).s();
        }
        this.f985B = cVar;
    }

    public final p007c0.d getDispatcher() {
        return this.f984A;
    }

    public final v1.c getReleaseBlock() {
        return this.f988E;
    }

    public final v1.c getResetBlock() {
        return this.f987D;
    }

    public /* bridge */ /* synthetic */ AbstractC0191a getSubCompositionView() {
        return null;
    }

    public final v1.c getUpdateBlock() {
        return this.f986C;
    }

    public View getViewRoot() {
        return this;
    }

    public final void setReleaseBlock(v1.c cVar) {
        this.f988E = cVar;
        setRelease(new j(this, 3));
    }

    public final void setResetBlock(v1.c cVar) {
        this.f987D = cVar;
        setReset(new j(this, 4));
    }

    public final void setUpdateBlock(v1.c cVar) {
        this.f986C = cVar;
        setUpdate(new j(this, 5));
    }
}
