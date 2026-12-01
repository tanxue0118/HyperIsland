package p003b;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import v1.a;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f2324a = new p();

    public final OnBackInvokedCallback a(a aVar) {
        i.e(aVar, "onBackInvoked");
        return new I0.p(aVar, 1);
    }

    public final void b(Object obj, int i2, Object obj2) {
        i.e(obj, "dispatcher");
        i.e(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i2, (OnBackInvokedCallback) obj2);
    }

    public final void c(Object obj, Object obj2) {
        i.e(obj, "dispatcher");
        i.e(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
