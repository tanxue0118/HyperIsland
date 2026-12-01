package androidx.lifecycle;

import android.app.Activity;
import android.app.FragmentManager;

/* JADX INFO: loaded from: classes.dex */
public abstract class B {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, EnumC0121n enumC0121n) {
        v vVarA;
        w1.i.e(activity, "activity");
        w1.i.e(enumC0121n, "event");
        if (!(activity instanceof t) || (vVarA = ((t) activity).a()) == null) {
            return;
        }
        vVarA.d(enumC0121n);
    }

    public static void b(Activity activity) {
        w1.i.e(activity, "activity");
        D.a.Companion.getClass();
        activity.registerActivityLifecycleCallbacks(new D.a());
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new D(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
