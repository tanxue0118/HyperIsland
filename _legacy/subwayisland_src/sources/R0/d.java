package R0;

import android.view.View;
import com.subwayisland.R;
import java.util.Objects;
import p023j.H;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static void a(View view, f fVar) {
        H h2 = (H) view.getTag(R.id.tag_unhandled_key_listeners);
        if (h2 == null) {
            h2 = new H();
            view.setTag(R.id.tag_unhandled_key_listeners, h2);
        }
        Objects.requireNonNull(fVar);
        View.OnUnhandledKeyEventListener cVar = new c();
        h2.put(fVar, cVar);
        view.addOnUnhandledKeyEventListener(cVar);
    }

    public static CharSequence b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    public static boolean c(View view) {
        return view.isAccessibilityHeading();
    }

    public static boolean d(View view) {
        return view.isScreenReaderFocusable();
    }

    public static void e(View view, f fVar) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        H h2 = (H) view.getTag(R.id.tag_unhandled_key_listeners);
        if (h2 == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) h2.get(fVar)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    public static <T> T f(View view, int i2) {
        return (T) view.requireViewById(i2);
    }

    public static void g(View view, boolean z2) {
        view.setAccessibilityHeading(z2);
    }

    public static void h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void i(View view, T0.a aVar) {
        view.setAutofillId(null);
    }

    public static void j(View view, boolean z2) {
        view.setScreenReaderFocusable(z2);
    }
}
