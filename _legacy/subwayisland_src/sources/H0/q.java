package H0;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import p027k0.C0234w;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q extends w1.g implements v1.c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f982l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(int i2, Object obj, Class cls, String str, String str2, int i3, int i4) {
        super(i2, obj, cls, str, str2, i3);
        this.f982l = i4;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f982l) {
            case 0:
                int i2 = ((T.b) obj).f1634a;
                r rVar = (r) this.f5148e;
                rVar.getClass();
                View viewC = l.c(rVar);
                if (viewC.isFocused() || viewC.hasFocus()) {
                    return T.o.f1660b;
                }
                return T.d.E(viewC, T.d.I(i2), l.b(((C0234w) p000a.a.M(rVar)).getFocusOwner(), (View) p000a.a.M(rVar), viewC)) ? T.o.f1660b : T.o.f1661c;
            case 1:
                int i3 = ((T.b) obj).f1634a;
                r rVar2 = (r) this.f5148e;
                rVar2.getClass();
                View viewC2 = l.c(rVar2);
                if (!viewC2.hasFocus()) {
                    return T.o.f1660b;
                }
                T.h focusOwner = ((C0234w) p000a.a.M(rVar2)).getFocusOwner();
                View view = (View) p000a.a.M(rVar2);
                if (!(viewC2 instanceof ViewGroup)) {
                    if (view.requestFocus()) {
                        return T.o.f1660b;
                    }
                    throw new IllegalStateException("host view did not take focus");
                }
                Rect rectB = l.b(focusOwner, view, viewC2);
                Integer numI = T.d.I(i3);
                int iIntValue = numI != null ? numI.intValue() : 130;
                FocusFinder focusFinder = FocusFinder.getInstance();
                View view2 = rVar2.f983q;
                View viewFindNextFocus = view2 != null ? focusFinder.findNextFocus((ViewGroup) view, view2, iIntValue) : focusFinder.findNextFocusFromRect((ViewGroup) view, rectB, iIntValue);
                if (viewFindNextFocus != null && l.a(viewC2, viewFindNextFocus)) {
                    viewFindNextFocus.requestFocus(iIntValue, rectB);
                    return T.o.f1661c;
                }
                if (view.requestFocus()) {
                    return T.o.f1660b;
                }
                throw new IllegalStateException("host view did not take focus");
            default:
                v1.a aVar = (v1.a) obj;
                E.d dVar = ((C0234w) this.f5148e).f3668s0;
                if (!dVar.h(aVar)) {
                    dVar.b(aVar);
                }
                return p025j1.l.f3281a;
        }
    }
}
