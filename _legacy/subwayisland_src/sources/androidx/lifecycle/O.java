package androidx.lifecycle;

import android.view.View;
import com.subwayisland.R;

/* JADX INFO: loaded from: classes.dex */
public final class O extends w1.j implements v1.c {
    public static final O f = new O(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final O f2239g = new O(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final O f2240h = new O(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final O f2241i = new O(1, 3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2242e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O(int i2, int i3) {
        super(i2);
        this.f2242e = i3;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f2242e) {
            case 0:
                View view = (View) obj;
                w1.i.e(view, "currentView");
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            case 1:
                View view2 = (View) obj;
                w1.i.e(view2, "viewParent");
                Object tag = view2.getTag(R.id.view_tree_lifecycle_owner);
                if (tag instanceof t) {
                    return (t) tag;
                }
                return null;
            case 2:
                View view3 = (View) obj;
                w1.i.e(view3, "view");
                Object parent2 = view3.getParent();
                if (parent2 instanceof View) {
                    return (View) parent2;
                }
                return null;
            default:
                View view4 = (View) obj;
                w1.i.e(view4, "view");
                Object tag2 = view4.getTag(R.id.view_tree_view_model_store_owner);
                if (tag2 instanceof N) {
                    return (N) tag2;
                }
                return null;
        }
    }
}
