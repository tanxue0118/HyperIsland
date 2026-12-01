package V;

import C.C0012g;
import p024j0.InterfaceC0183s;

/* JADX INFO: renamed from: V.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0105l extends O.n implements InterfaceC0183s {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C.G f1766q;

    @Override // p024j0.InterfaceC0183s
    public final p018h0.o g(p018h0.p pVar, p018h0.m mVar, long j2) {
        p018h0.v vVarF = mVar.f(j2);
        return pVar.b0(vVarF.f2760d, vVarF.f2761e, p028k1.u.f3713d, new C0012g(vVarF, 7, this));
    }

    @Override // O.n
    public final boolean l0() {
        return false;
    }

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.f1766q + ')';
    }
}
