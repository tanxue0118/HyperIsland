package androidx.lifecycle;

import android.view.View;
import com.subwayisland.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final G f2225a = new G();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G f2226b = new G();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final G f2227c = new G();

    public static final void a(K k2, p005b1.e eVar, v vVar) {
        AutoCloseable autoCloseable;
        w1.i.e(eVar, "registry");
        w1.i.e(vVar, "lifecycle");
        Z0.a aVar = k2.f2233a;
        if (aVar != null) {
            synchronized (aVar.f1997a) {
                autoCloseable = (AutoCloseable) aVar.f1998b.get("androidx.lifecycle.savedstate.vm.tag");
            }
        } else {
            autoCloseable = null;
        }
    }

    public static final t b(View view) {
        w1.i.e(view, "<this>");
        return (t) D1.i.X(D1.i.Z(D1.i.Y(view, O.f), O.f2239g));
    }

    public static final void c(View view, t tVar) {
        w1.i.e(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, tVar);
    }
}
