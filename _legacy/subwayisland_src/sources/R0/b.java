package R0;

import S0.j;
import android.view.View;
import android.view.accessibility.AccessibilityNodeProvider;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final View.AccessibilityDelegate f1603c = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View.AccessibilityDelegate f1604a = f1603c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f1605b = new a(this);

    public A0.i a(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f1604a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new A0.i(11, accessibilityNodeProvider);
        }
        return null;
    }

    public void b(View view, j jVar) {
        this.f1604a.onInitializeAccessibilityNodeInfo(view, jVar.f1628a);
    }
}
