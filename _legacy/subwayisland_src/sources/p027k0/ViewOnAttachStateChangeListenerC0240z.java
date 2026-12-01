package p027k0;

import F1.l0;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import com.subwayisland.R;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import w1.i;

/* JADX INFO: renamed from: k0.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC0240z implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3699e;

    public /* synthetic */ ViewOnAttachStateChangeListenerC0240z(int i2, Object obj) {
        this.f3698d = i2;
        this.f3699e = obj;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.f3698d) {
            case 0:
                J j2 = (J) this.f3699e;
                AccessibilityManager accessibilityManager = j2.f3347g;
                accessibilityManager.addAccessibilityStateChangeListener(j2.f3349i);
                accessibilityManager.addTouchExplorationStateChangeListener(j2.f3350j);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) throws IllegalAccessException, InvocationTargetException {
        boolean z2;
        switch (this.f3698d) {
            case 0:
                J j2 = (J) this.f3699e;
                j2.f3352l.removeCallbacks(j2.f3342K);
                AccessibilityManager accessibilityManager = j2.f3347g;
                accessibilityManager.removeAccessibilityStateChangeListener(j2.f3349i);
                accessibilityManager.removeTouchExplorationStateChangeListener(j2.f3350j);
                break;
            case 1:
                AbstractC0191a abstractC0191a = (AbstractC0191a) this.f3699e;
                i.e(abstractC0191a, "<this>");
                Iterator it = D1.i.Y(abstractC0191a.getParent(), R0.i.f1607l).iterator();
                while (true) {
                    z2 = false;
                    if (it.hasNext()) {
                        Object obj = (ViewParent) it.next();
                        if (obj instanceof View) {
                            View view2 = (View) obj;
                            i.e(view2, "<this>");
                            Object tag = view2.getTag(R.id.is_pooling_container_tag);
                            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                            if (bool != null ? bool.booleanValue() : false) {
                                z2 = true;
                            }
                        }
                    }
                }
                if (!z2) {
                    f1 f1Var = abstractC0191a.f;
                    if (f1Var != null) {
                        f1Var.e();
                    }
                    abstractC0191a.f = null;
                    abstractC0191a.requestLayout();
                }
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((l0) this.f3699e).a(null);
                break;
        }
    }
}
