package p003b;

import android.view.View;
import android.view.Window;
import androidx.lifecycle.EnumC0121n;
import androidx.lifecycle.K;
import androidx.lifecycle.r;
import androidx.lifecycle.t;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p005b1.e;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2281e;

    public /* synthetic */ c(int i2, Object obj) {
        this.f2280d = i2;
        this.f2281e = obj;
    }

    @Override // androidx.lifecycle.r
    public final void d(t tVar, EnumC0121n enumC0121n) {
        Window window;
        View viewPeekDecorView;
        switch (this.f2280d) {
            case 0:
                l lVar = (l) this.f2281e;
                i.e(lVar, "this$0");
                if (enumC0121n == EnumC0121n.ON_STOP && (window = lVar.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                    viewPeekDecorView.cancelPendingInputEvents();
                    break;
                }
                break;
            case 1:
                l lVar2 = (l) this.f2281e;
                i.e(lVar2, "this$0");
                if (enumC0121n == EnumC0121n.ON_DESTROY) {
                    lVar2.f2303e.f2404b = null;
                    if (!lVar2.isChangingConfigurations()) {
                        LinkedHashMap linkedHashMap = (LinkedHashMap) lVar2.c().f33e;
                        Iterator it = linkedHashMap.values().iterator();
                        while (it.hasNext()) {
                            ((K) it.next()).a();
                        }
                        linkedHashMap.clear();
                    }
                    i iVar = lVar2.f2306i;
                    l lVar3 = iVar.f2291g;
                    lVar3.getWindow().getDecorView().removeCallbacks(iVar);
                    lVar3.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(iVar);
                }
                break;
            default:
                e eVar = (e) this.f2281e;
                i.e(eVar, "this$0");
                if (enumC0121n == EnumC0121n.ON_START) {
                    eVar.f = true;
                } else if (enumC0121n == EnumC0121n.ON_STOP) {
                    eVar.f = false;
                }
                break;
        }
    }
}
