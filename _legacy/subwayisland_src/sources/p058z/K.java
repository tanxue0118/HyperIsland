package p058z;

import B.g;
import E0.a;
import F1.AbstractC0077y;
import O.n;
import p004b0.c;
import p018h0.m;
import p018h0.o;
import p018h0.p;
import p018h0.v;
import p024j0.InterfaceC0183s;
import p028k1.u;
import p030m.C0245d;
import p038p.D0;
import p040q.i;

/* JADX INFO: loaded from: classes.dex */
public final class K extends n implements InterfaceC0183s {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public i f5560q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5561r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f5562s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C0245d f5563t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public C0245d f5564u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f5565v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f5566w;

    @Override // p024j0.InterfaceC0183s
    public final o g(p pVar, m mVar, long j2) {
        float f;
        boolean z2 = (mVar.g(a.h(j2)) == 0 || mVar.J(a.g(j2)) == 0) ? false : true;
        if (this.f5562s) {
            f = g.f163a;
        } else {
            f = (z2 || this.f5561r) ? androidx.compose.material3.a.f2148a : androidx.compose.material3.a.f2149b;
        }
        float fJ0 = pVar.j0(f);
        C0245d c0245d = this.f5564u;
        int iFloatValue = (int) (c0245d != null ? ((Number) c0245d.c()).floatValue() : fJ0);
        if (!(iFloatValue >= 0 && iFloatValue >= 0)) {
            p000a.a.R("width(" + iFloatValue + ") and height(" + iFloatValue + ") must be >= 0");
            throw null;
        }
        v vVarF = mVar.f(c.y(iFloatValue, iFloatValue, iFloatValue, iFloatValue));
        float fJ1 = pVar.j0((androidx.compose.material3.a.f2151d - pVar.W(fJ0)) / 2.0f);
        float fJ2 = pVar.j0((androidx.compose.material3.a.f2150c - androidx.compose.material3.a.f2148a) - androidx.compose.material3.a.f2152e);
        boolean z3 = this.f5562s;
        if (z3 && this.f5561r) {
            fJ1 = fJ2 - pVar.j0(g.f167e);
        } else if (z3 && !this.f5561r) {
            fJ1 = pVar.j0(g.f167e);
        } else if (this.f5561r) {
            fJ1 = fJ2;
        }
        C0245d c0245d2 = this.f5564u;
        Float f2 = c0245d2 != null ? (Float) c0245d2.f3804e.getValue() : null;
        if (f2 == null || f2.floatValue() != fJ0) {
            AbstractC0077y.o(k0(), null, 0, new H(this, fJ0, null), 3);
        }
        C0245d c0245d3 = this.f5563t;
        Float f3 = c0245d3 != null ? (Float) c0245d3.f3804e.getValue() : null;
        if (f3 == null || f3.floatValue() != fJ1) {
            AbstractC0077y.o(k0(), null, 0, new I(this, fJ1, null), 3);
        }
        if (Float.isNaN(this.f5566w) && Float.isNaN(this.f5565v)) {
            this.f5566w = fJ0;
            this.f5565v = fJ1;
        }
        return pVar.b0(iFloatValue, iFloatValue, u.f3713d, new D0(vVarF, this, fJ1));
    }

    @Override // O.n
    public final boolean l0() {
        return false;
    }

    @Override // O.n
    public final void o0() {
        AbstractC0077y.o(k0(), null, 0, new J(this, null), 3);
    }
}
