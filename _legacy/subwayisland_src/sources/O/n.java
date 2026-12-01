package O;

import C.C0003b0;
import F1.AbstractC0077y;
import F1.C0072t;
import F1.InterfaceC0075w;
import F1.V;
import F1.Y;
import p024j0.InterfaceC0173h;
import p024j0.X;
import p024j0.a0;
import p027k0.C0234w;
import p033n.H;

/* JADX INFO: loaded from: classes.dex */
public abstract class n implements InterfaceC0173h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public K1.d f1547e;
    public int f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public n f1549h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public n f1550i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a0 f1551j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public X f1552k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1553l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1554m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1555n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1556o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1557p;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public n f1546d = this;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1548g = -1;

    public final InterfaceC0075w k0() {
        K1.d dVar = this.f1547e;
        if (dVar != null) {
            return dVar;
        }
        K1.d dVarA = AbstractC0077y.a(((C0234w) p000a.a.M(this)).getCoroutineContext().t(new Y((V) ((C0234w) p000a.a.M(this)).getCoroutineContext().k(C0072t.f843e))));
        this.f1547e = dVarA;
        return dVarA;
    }

    public boolean l0() {
        return !(this instanceof H);
    }

    public void m0() {
        if (this.f1557p) {
            p000a.a.T("node attached multiple times");
            throw null;
        }
        if (this.f1552k == null) {
            p000a.a.T("attach invoked on a node without a coordinator");
            throw null;
        }
        this.f1557p = true;
        this.f1555n = true;
    }

    public void n0() {
        if (!this.f1557p) {
            p000a.a.T("Cannot detach a node that is not attached");
            throw null;
        }
        if (this.f1555n) {
            p000a.a.T("Must run runAttachLifecycle() before markAsDetached()");
            throw null;
        }
        if (this.f1556o) {
            p000a.a.T("Must run runDetachLifecycle() before markAsDetached()");
            throw null;
        }
        this.f1557p = false;
        K1.d dVar = this.f1547e;
        if (dVar != null) {
            AbstractC0077y.b(dVar, new C0003b0("The Modifier.Node was detached", 2));
            this.f1547e = null;
        }
    }

    public void o0() {
    }

    public void p0() {
    }

    public void q0() {
        if (this.f1557p) {
            return;
        }
        p000a.a.T("reset() called on an unattached node");
        throw null;
    }

    public void r0() {
        if (!this.f1557p) {
            p000a.a.T("Must run markAsAttached() prior to runAttachLifecycle");
            throw null;
        }
        if (!this.f1555n) {
            p000a.a.T("Must run runAttachLifecycle() only once after markAsAttached()");
            throw null;
        }
        this.f1555n = false;
        o0();
        this.f1556o = true;
    }

    public void s0() {
        if (!this.f1557p) {
            p000a.a.T("node detached multiple times");
            throw null;
        }
        if (this.f1552k == null) {
            p000a.a.T("detach invoked on a node without a coordinator");
            throw null;
        }
        if (!this.f1556o) {
            p000a.a.T("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
            throw null;
        }
        this.f1556o = false;
        p0();
    }

    public void t0(n nVar) {
        this.f1546d = nVar;
    }

    public void u0(X x2) {
        this.f1552k = x2;
    }
}
