package p027k0;

import I0.v;
import T.b;
import T.h;
import U.d;
import V.AbstractC0106m;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import p004b0.a;
import p025j1.l;
import p028k1.w;
import v1.c;
import w1.i;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class r extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3575e;
    public final /* synthetic */ C0234w f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(C0234w c0234w, int i2) {
        super(1);
        this.f3575e = i2;
        this.f = c0234w;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        b bVar;
        switch (this.f3575e) {
            case 0:
                KeyEvent keyEvent = ((p004b0.b) obj).f2347a;
                C0234w c0234w = this.f;
                c0234w.getClass();
                long jC = w.c(keyEvent.getKeyCode());
                if (a.a(jC, a.f2339h)) {
                    bVar = new b(keyEvent.isShiftPressed() ? 2 : 1);
                } else if (a.a(jC, a.f)) {
                    bVar = new b(4);
                } else if (a.a(jC, a.f2337e)) {
                    bVar = new b(3);
                } else {
                    if (a.a(jC, a.f2335c) ? true : a.a(jC, a.f2342k)) {
                        bVar = new b(5);
                    } else {
                        if (a.a(jC, a.f2336d) ? true : a.a(jC, a.f2343l)) {
                            bVar = new b(6);
                        } else {
                            if (a.a(jC, a.f2338g) ? true : a.a(jC, a.f2340i) ? true : a.a(jC, a.f2344m)) {
                                bVar = new b(7);
                            } else {
                                bVar = a.a(jC, a.f2334b) ? true : a.a(jC, a.f2341j) ? new b(8) : null;
                            }
                        }
                    }
                }
                if (bVar == null || !p004b0.c.A(p004b0.c.E(keyEvent), 2)) {
                    return Boolean.FALSE;
                }
                d dVarV = c0234w.v();
                h focusOwner = c0234w.getFocusOwner();
                C0223q c0223q = new C0223q(bVar, 1);
                int i2 = bVar.f1634a;
                Boolean boolC = ((androidx.compose.ui.focus.b) focusOwner).c(i2, dVarV, c0223q);
                if (boolC != null ? boolC.booleanValue() : true) {
                    return Boolean.TRUE;
                }
                if (!(b.a(i2, 1) ? true : b.a(i2, 2))) {
                    return Boolean.FALSE;
                }
                Integer numI = T.d.I(i2);
                if (numI == null) {
                    throw new IllegalStateException("Invalid focus direction");
                }
                int iIntValue = numI.intValue();
                Rect rectY = dVarV != null ? AbstractC0106m.y(dVarV) : null;
                if (rectY == null) {
                    throw new IllegalStateException("Invalid rect");
                }
                View viewFindNextFocus = c0234w;
                while (true) {
                    if (viewFindNextFocus != null) {
                        FocusFinder focusFinder = FocusFinder.getInstance();
                        View rootView = c0234w.getRootView();
                        i.c(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
                        viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, viewFindNextFocus, iIntValue);
                        if (viewFindNextFocus != null) {
                            if (!viewFindNextFocus.equals(c0234w)) {
                                ViewParent parent = viewFindNextFocus.getParent();
                                while (true) {
                                    if (parent != null) {
                                        if (parent != c0234w) {
                                            parent = parent.getParent();
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        viewFindNextFocus = null;
                    }
                }
                if (i.a(viewFindNextFocus, c0234w)) {
                    viewFindNextFocus = null;
                }
                if ((viewFindNextFocus == null || !T.d.E(viewFindNextFocus, Integer.valueOf(iIntValue), rectY)) && ((androidx.compose.ui.focus.b) c0234w.getFocusOwner()).a(i2, false, false)) {
                    Boolean boolC2 = ((androidx.compose.ui.focus.b) c0234w.getFocusOwner()).c(i2, null, new C0223q(bVar, 0));
                    return Boolean.valueOf(boolC2 != null ? boolC2.booleanValue() : true);
                }
                return Boolean.TRUE;
            default:
                v1.a aVar = (v1.a) obj;
                C0234w c0234w2 = this.f;
                Handler handler = c0234w2.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    aVar.d();
                } else {
                    Handler handler2 = c0234w2.getHandler();
                    if (handler2 != null) {
                        handler2.post(new v(aVar, 1));
                    }
                }
                return l.f3281a;
        }
    }
}
