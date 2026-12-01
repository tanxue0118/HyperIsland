package p027k0;

import C.C0005c0;
import C.C0006d;
import C.C0029o0;
import C.C0046x0;
import C.r;
import I0.u;
import p003b.l;
import v1.e;

/* JADX INFO: renamed from: k0.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0210j0 extends AbstractC0191a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0029o0 f3527l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3528m;

    public C0210j0(l lVar) {
        super(lVar, null, 0);
        this.f3527l = C0006d.E(null, C0005c0.f448i);
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }

    @Override // p027k0.AbstractC0191a
    public final void a(int i2, r rVar) {
        int i3;
        rVar.R(420213850);
        if ((i2 & 6) == 0) {
            i3 = (rVar.h(this) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && rVar.y()) {
            rVar.L();
        } else {
            e eVar = (e) this.f3527l.getValue();
            if (eVar == null) {
                rVar.Q(358373017);
            } else {
                rVar.Q(150107752);
                eVar.g(rVar, 0);
            }
            rVar.q(false);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new u(i2, 1, this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return C0210j0.class.getName();
    }

    @Override // p027k0.AbstractC0191a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f3528m;
    }

    public final void setContent(e eVar) {
        this.f3528m = true;
        this.f3527l.setValue(eVar);
        if (isAttachedToWindow()) {
            if (this.f3476g == null && !isAttachedToWindow()) {
                throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
            }
            c();
        }
    }
}
