package p044s;

import U.d;
import android.graphics.Rect;
import android.view.View;
import p004b0.c;
import p024j0.InterfaceC0173h;
import p024j0.X;
import p025j1.l;
import p1.i;
import v1.a;

/* JADX INFO: loaded from: classes.dex */
public final class g implements a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0173h f4698d;

    public g(InterfaceC0173h interfaceC0173h) {
        this.f4698d = interfaceC0173h;
    }

    @Override // p044s.a
    public final Object R(X x2, a aVar, i iVar) {
        View viewO = c.O(this.f4698d);
        long jN = x2.n(0L);
        d dVar = (d) aVar.d();
        d dVarF = dVar != null ? dVar.f(jN) : null;
        if (dVarF != null) {
            viewO.requestRectangleOnScreen(new Rect((int) dVarF.f1683a, (int) dVarF.f1684b, (int) dVarF.f1685c, (int) dVarF.f1686d), false);
        }
        return l.f3281a;
    }
}
