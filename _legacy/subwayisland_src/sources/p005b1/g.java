package p005b1;

import android.view.View;
import com.subwayisland.R;
import v1.c;
import w1.i;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class g extends j implements c {
    public static final g f = new g(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g f2360g = new g(1, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2361e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(int i2, int i3) {
        super(i2);
        this.f2361e = i3;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f2361e) {
            case 0:
                View view = (View) obj;
                i.e(view, "view");
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            default:
                View view2 = (View) obj;
                i.e(view2, "view");
                Object tag = view2.getTag(R.id.view_tree_saved_state_registry_owner);
                if (tag instanceof f) {
                    return (f) tag;
                }
                return null;
        }
    }
}
