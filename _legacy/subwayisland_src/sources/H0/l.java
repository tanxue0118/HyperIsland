package H0;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import p024j0.C0181p;
import p024j0.C0190z;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A0.n f959a = new A0.n(2, false);

    public static final boolean a(View view, View view2) {
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view.getParent()) {
                return true;
            }
        }
        return false;
    }

    public static final Rect b(T.h hVar, View view, View view2) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        view2.getLocationOnScreen(iArr2);
        T.s sVarG = T.d.g(((androidx.compose.ui.focus.b) hVar).f2168d);
        U.d dVarJ = sVarG != null ? T.d.j(sVarG) : null;
        if (dVarJ == null) {
            return null;
        }
        int i2 = (int) dVarJ.f1683a;
        int i3 = iArr[0];
        int i4 = iArr2[0];
        int i5 = (int) dVarJ.f1684b;
        int i6 = iArr[1];
        int i7 = iArr2[1];
        return new Rect((i2 + i3) - i4, (i5 + i6) - i7, (((int) dVarJ.f1685c) + i3) - i4, (((int) dVarJ.f1686d) + i6) - i7);
    }

    public static final View c(O.n nVar) {
        t tVar = p000a.a.L(nVar.f1546d).f3258m;
        View interopView = tVar != null ? tVar.getInteropView() : null;
        if (interopView != null) {
            return interopView;
        }
        throw new IllegalStateException("Could not fetch interop view");
    }

    public static final void d(t tVar, C0190z c0190z) {
        long jN = ((C0181p) c0190z.f3271z.f549c).n(0L);
        int iRound = Math.round(U.c.d(jN));
        int iRound2 = Math.round(U.c.e(jN));
        tVar.layout(iRound, iRound2, tVar.getMeasuredWidth() + iRound, tVar.getMeasuredHeight() + iRound2);
    }
}
