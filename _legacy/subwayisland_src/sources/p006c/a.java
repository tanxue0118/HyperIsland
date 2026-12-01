package p006c;

import D1.i;
import android.R;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.H;
import androidx.lifecycle.N;
import androidx.lifecycle.O;
import p003b.l;
import p027k0.C0210j0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ViewGroup.LayoutParams f2362a = new ViewGroup.LayoutParams(-2, -2);

    public static void a(l lVar, K.a aVar) {
        View childAt = ((ViewGroup) lVar.getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        C0210j0 c0210j0 = childAt instanceof C0210j0 ? (C0210j0) childAt : null;
        if (c0210j0 != null) {
            c0210j0.setParentCompositionContext(null);
            c0210j0.setContent(aVar);
            return;
        }
        C0210j0 c0210j1 = new C0210j0(lVar);
        c0210j1.setParentCompositionContext(null);
        c0210j1.setContent(aVar);
        View decorView = lVar.getWindow().getDecorView();
        if (H.b(decorView) == null) {
            H.c(decorView, lVar);
        }
        if (((N) i.X(i.Z(i.Y(decorView, O.f2240h), O.f2241i))) == null) {
            decorView.setTag(com.subwayisland.R.id.view_tree_view_model_store_owner, lVar);
        }
        if (p000a.a.s(decorView) == null) {
            decorView.setTag(com.subwayisland.R.id.view_tree_saved_state_registry_owner, lVar);
        }
        lVar.setContentView(c0210j1, f2362a);
    }
}
