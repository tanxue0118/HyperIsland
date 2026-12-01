package p024j0;

import C.C0043w;
import O.n;
import p000a.a;
import p023j.y;
import w1.i;

/* JADX INFO: renamed from: j0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0174i extends n {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f3206q = Y.f(this);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public n f3207r;

    @Override // O.n
    public final void m0() {
        super.m0();
        for (n nVar = this.f3207r; nVar != null; nVar = nVar.f1550i) {
            nVar.u0(this.f1552k);
            if (!nVar.f1557p) {
                nVar.m0();
            }
        }
    }

    @Override // O.n
    public final void n0() {
        for (n nVar = this.f3207r; nVar != null; nVar = nVar.f1550i) {
            nVar.n0();
        }
        super.n0();
    }

    @Override // O.n
    public final void q0() {
        super.q0();
        for (n nVar = this.f3207r; nVar != null; nVar = nVar.f1550i) {
            nVar.q0();
        }
    }

    @Override // O.n
    public final void r0() {
        for (n nVar = this.f3207r; nVar != null; nVar = nVar.f1550i) {
            nVar.r0();
        }
        super.r0();
    }

    @Override // O.n
    public final void s0() {
        super.s0();
        for (n nVar = this.f3207r; nVar != null; nVar = nVar.f1550i) {
            nVar.s0();
        }
    }

    @Override // O.n
    public final void t0(n nVar) {
        this.f1546d = nVar;
        for (n nVar2 = this.f3207r; nVar2 != null; nVar2 = nVar2.f1550i) {
            nVar2.t0(nVar);
        }
    }

    @Override // O.n
    public final void u0(X x2) {
        this.f1552k = x2;
        for (n nVar = this.f3207r; nVar != null; nVar = nVar.f1550i) {
            nVar.u0(x2);
        }
    }

    public final void v0(InterfaceC0173h interfaceC0173h) {
        n nVar = ((n) interfaceC0173h).f1546d;
        if (nVar != interfaceC0173h) {
            n nVar2 = interfaceC0173h instanceof n ? (n) interfaceC0173h : null;
            n nVar3 = nVar2 != null ? nVar2.f1549h : null;
            if (nVar != this.f1546d || !i.a(nVar3, this)) {
                throw new IllegalStateException("Cannot delegate to an already delegated node");
            }
            return;
        }
        if (nVar.f1557p) {
            a.T("Cannot delegate to an already attached node");
            throw null;
        }
        nVar.t0(this.f1546d);
        int i2 = this.f;
        int iG = Y.g(nVar);
        nVar.f = iG;
        int i3 = this.f;
        int i4 = iG & 2;
        if (i4 != 0 && (i3 & 2) != 0 && !(this instanceof InterfaceC0183s)) {
            a.T("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + nVar);
            throw null;
        }
        nVar.f1550i = this.f3207r;
        this.f3207r = nVar;
        nVar.f1549h = this;
        x0(iG | i3, false);
        if (this.f1557p) {
            if (i4 == 0 || (i2 & 2) != 0) {
                u0(this.f1552k);
            } else {
                C0043w c0043w = a.L(this).f3271z;
                this.f1546d.u0(null);
                c0043w.j();
            }
            nVar.m0();
            nVar.r0();
            Y.a(nVar);
        }
    }

    public final void w0(InterfaceC0173h interfaceC0173h) {
        n nVar = null;
        for (n nVar2 = this.f3207r; nVar2 != null; nVar2 = nVar2.f1550i) {
            if (nVar2 == interfaceC0173h) {
                boolean z2 = nVar2.f1557p;
                if (z2) {
                    y yVar = Y.f3180a;
                    if (!z2) {
                        a.T("autoInvalidateRemovedNode called on unattached node");
                        throw null;
                    }
                    Y.b(nVar2, -1, 2);
                    nVar2.s0();
                    nVar2.n0();
                }
                nVar2.t0(nVar2);
                nVar2.f1548g = 0;
                if (nVar == null) {
                    this.f3207r = nVar2.f1550i;
                } else {
                    nVar.f1550i = nVar2.f1550i;
                }
                nVar2.f1550i = null;
                nVar2.f1549h = null;
                int i2 = this.f;
                int iG = Y.g(this);
                x0(iG, true);
                if (this.f1557p && (i2 & 2) != 0 && (iG & 2) == 0) {
                    C0043w c0043w = a.L(this).f3271z;
                    this.f1546d.u0(null);
                    c0043w.j();
                    return;
                }
                return;
            }
            nVar = nVar2;
        }
        throw new IllegalStateException(("Could not find delegate: " + interfaceC0173h).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [O.n] */
    /* JADX WARN: Type inference failed for: r2v2, types: [O.n] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final void x0(int i2, boolean z2) {
        n nVar;
        int i3 = this.f;
        this.f = i2;
        if (i3 != i2) {
            n nVar2 = this.f1546d;
            if (nVar2 == this) {
                this.f1548g = i2;
            }
            boolean z3 = this.f1557p;
            ?? r2 = this;
            if (z3) {
                while (r2 != 0) {
                    i2 |= r2.f;
                    r2.f = i2;
                    if (r2 == nVar2) {
                        break;
                    } else {
                        r2 = r2.f1549h;
                    }
                }
                if (z2 && r2 == nVar2) {
                    i2 = Y.g(nVar2);
                    nVar2.f = i2;
                }
                int i4 = i2 | ((r2 == 0 || (nVar = r2.f1550i) == null) ? 0 : nVar.f1548g);
                for (?? r3 = r2; r3 != 0; r3 = r3.f1549h) {
                    i4 |= r3.f;
                    r3.f1548g = i4;
                }
            }
        }
    }
}
