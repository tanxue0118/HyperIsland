package p027k0;

import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g1 f3521a = new g1();

    public final void a(C0234w c0234w) {
        ViewParent parent = c0234w.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(c0234w, c0234w);
        }
    }
}
