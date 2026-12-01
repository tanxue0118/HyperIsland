package p003b;

import android.window.OnBackInvokedCallback;
import v1.a;
import v1.c;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f2329a = new r();

    public final OnBackInvokedCallback a(c cVar, c cVar2, a aVar, a aVar2) {
        i.e(cVar, "onBackStarted");
        i.e(cVar2, "onBackProgressed");
        i.e(aVar, "onBackInvoked");
        i.e(aVar2, "onBackCancelled");
        return new q(cVar, cVar2, aVar, aVar2);
    }
}
