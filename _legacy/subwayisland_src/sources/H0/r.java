package H0;

import F1.C0068o;
import android.view.View;
import android.view.ViewTreeObserver;
import p024j0.AbstractC0174i;
import p024j0.d0;
import p027k0.C0234w;

/* JADX INFO: loaded from: classes.dex */
public final class r extends O.n implements T.m, ViewTreeObserver.OnGlobalFocusChangeListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public View f983q;

    @Override // T.m
    public final void k(T.j jVar) {
        jVar.c(false);
        jVar.d(new q(1, this, r.class, "onEnter", "onEnter-3ESFkO8(I)Landroidx/compose/ui/focus/FocusRequester;", 0, 0));
        jVar.b(new q(1, this, r.class, "onExit", "onExit-3ESFkO8(I)Landroidx/compose/ui/focus/FocusRequester;", 0, 1));
    }

    @Override // O.n
    public final void o0() {
        l.c(this).addOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        if (p000a.a.L(this).f3257l == null) {
            return;
        }
        View viewC = l.c(this);
        T.h focusOwner = ((C0234w) p000a.a.M(this)).getFocusOwner();
        d0 d0VarM = p000a.a.M(this);
        boolean z2 = (view == null || view.equals(d0VarM) || !l.a(viewC, view)) ? false : true;
        boolean z3 = (view2 == null || view2.equals(d0VarM) || !l.a(viewC, view2)) ? false : true;
        if (z2 && z3) {
            this.f983q = view2;
            return;
        }
        if (!z3) {
            if (!z2) {
                this.f983q = null;
                return;
            }
            this.f983q = null;
            if (v0().x0().a()) {
                ((androidx.compose.ui.focus.b) focusOwner).a(8, false, false);
                return;
            }
            return;
        }
        this.f983q = view2;
        T.s sVarV0 = v0();
        int iOrdinal = sVarV0.x0().ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return;
        }
        if (iOrdinal != 3) {
            throw new C0068o();
        }
        T.t tVar = ((androidx.compose.ui.focus.b) focusOwner).f;
        try {
            if (tVar.f1670a) {
                T.t.a(tVar);
            }
            tVar.f1670a = true;
            T.d.x(sVarV0);
        } finally {
            T.t.b(tVar);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.getViewTreeObserver().addOnGlobalFocusChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        view.getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
    }

    @Override // O.n
    public final void p0() {
        l.c(this).removeOnAttachStateChangeListener(this);
        this.f983q = null;
    }

    public final T.s v0() {
        O.n nVar = this.f1546d;
        if (!nVar.f1557p) {
            p000a.a.T("visitLocalDescendants called on an unattached node");
            throw null;
        }
        if ((nVar.f1548g & 1024) != 0) {
            boolean z2 = false;
            for (O.n nVar2 = nVar.f1550i; nVar2 != null; nVar2 = nVar2.f1550i) {
                if ((nVar2.f & 1024) != 0) {
                    O.n nVarE = nVar2;
                    E.d dVar = null;
                    while (nVarE != null) {
                        if (nVarE instanceof T.s) {
                            T.s sVar = (T.s) nVarE;
                            if (z2) {
                                return sVar;
                            }
                            z2 = true;
                        } else if ((nVarE.f & 1024) != 0 && (nVarE instanceof AbstractC0174i)) {
                            int i2 = 0;
                            for (O.n nVar3 = ((AbstractC0174i) nVarE).f3207r; nVar3 != null; nVar3 = nVar3.f1550i) {
                                if ((nVar3.f & 1024) != 0) {
                                    i2++;
                                    if (i2 == 1) {
                                        nVarE = nVar3;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new E.d(new O.n[16]);
                                        }
                                        if (nVarE != null) {
                                            dVar.b(nVarE);
                                            nVarE = null;
                                        }
                                        dVar.b(nVar3);
                                    }
                                }
                            }
                            if (i2 == 1) {
                            }
                        }
                        nVarE = p000a.a.e(dVar);
                    }
                }
            }
        }
        throw new IllegalStateException("Could not find focus target of embedded view wrapper");
    }
}
