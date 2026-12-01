package p033n;

import C.C0044w0;
import E0.a;
import M.h;
import M.u;
import O.n;
import p018h0.m;
import p018h0.o;
import p018h0.p;
import p018h0.v;
import p024j0.InterfaceC0183s;
import p024j0.K;
import p038p.M;
import v1.c;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends n implements InterfaceC0183s {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public n0 f4034q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4035r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f4036s;

    @Override // p024j0.InterfaceC0183s
    public final int E(K k2, m mVar, int i2) {
        return this.f4036s ? mVar.q(Integer.MAX_VALUE) : mVar.q(i2);
    }

    @Override // p024j0.InterfaceC0183s
    public final int N(K k2, m mVar, int i2) {
        return this.f4036s ? mVar.L(i2) : mVar.L(Integer.MAX_VALUE);
    }

    @Override // p024j0.InterfaceC0183s
    public final int Y(K k2, m mVar, int i2) {
        return this.f4036s ? mVar.g(i2) : mVar.g(Integer.MAX_VALUE);
    }

    @Override // p024j0.InterfaceC0183s
    public final o g(p pVar, m mVar, long j2) {
        boolean z2 = this.f4036s;
        M m2 = M.f4233d;
        if ((z2 ? m2 : M.f4234e) == m2) {
            if (a.g(j2) == Integer.MAX_VALUE) {
                throw new IllegalStateException("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
            }
        } else if (a.h(j2) == Integer.MAX_VALUE) {
            throw new IllegalStateException("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        }
        v vVarF = mVar.f(a.a(j2, this.f4036s ? a.h(j2) : Integer.MAX_VALUE, this.f4036s ? Integer.MAX_VALUE : a.g(j2), 5));
        int i2 = vVarF.f2760d;
        int iH = a.h(j2);
        if (i2 > iH) {
            i2 = iH;
        }
        int i3 = vVarF.f2761e;
        int iG = a.g(j2);
        if (i3 > iG) {
            i3 = iG;
        }
        int i4 = vVarF.f2761e - i3;
        int i5 = vVarF.f2760d - i2;
        if (!this.f4036s) {
            i4 = i5;
        }
        n0 n0Var = this.f4034q;
        n0Var.f4022d.g(i4);
        h hVar = (h) M.p.f1418a.e();
        c cVarF = hVar != null ? hVar.f() : null;
        h hVarC = u.c(hVar);
        try {
            if (n0Var.f() > i4) {
                n0Var.f4019a.g(i4);
            }
            u.e(hVar, hVarC, cVarF);
            this.f4034q.f4020b.g(this.f4036s ? i3 : i2);
            return pVar.b0(i2, i3, p028k1.u.f3713d, new C0044w0(i4, 1, this, vVarF));
        } catch (Throwable th) {
            u.e(hVar, hVarC, cVarF);
            throw th;
        }
    }

    @Override // p024j0.InterfaceC0183s
    public final int o(K k2, m mVar, int i2) {
        return this.f4036s ? mVar.J(Integer.MAX_VALUE) : mVar.J(i2);
    }
}
