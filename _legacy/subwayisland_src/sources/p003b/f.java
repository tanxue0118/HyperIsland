package p003b;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.EnumC0121n;
import androidx.lifecycle.r;
import androidx.lifecycle.t;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f2285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f2286e;

    public /* synthetic */ f(s sVar, l lVar) {
        this.f2285d = sVar;
        this.f2286e = lVar;
    }

    @Override // androidx.lifecycle.r
    public final void d(t tVar, EnumC0121n enumC0121n) {
        s sVar = this.f2285d;
        l lVar = this.f2286e;
        i.e(lVar, "this$0");
        if (enumC0121n == EnumC0121n.ON_CREATE) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = g.f2287a.a(lVar);
            i.e(onBackInvokedDispatcherA, "invoker");
            OnBackInvokedCallback onBackInvokedCallback = sVar.f2332c;
            if (onBackInvokedCallback != null) {
                p pVar = p.f2324a;
                if (sVar.f2333d) {
                    pVar.c(onBackInvokedDispatcherA, onBackInvokedCallback);
                    sVar.f2333d = false;
                }
            }
        }
    }
}
