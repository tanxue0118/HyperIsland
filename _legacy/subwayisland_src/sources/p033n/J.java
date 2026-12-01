package p033n;

import C.C0012g;
import F1.AbstractC0077y;
import F1.C0072t;
import F1.V;
import O.n;
import p040q.d;
import p040q.h;
import p040q.i;

/* JADX INFO: loaded from: classes.dex */
public final class J extends n {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public i f3903q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public d f3904r;

    @Override // O.n
    public final boolean l0() {
        return false;
    }

    public final void v0(i iVar, h hVar) {
        if (!this.f1557p) {
            iVar.b(hVar);
            return;
        }
        V v2 = (V) ((K1.d) k0()).f1308d.k(C0072t.f843e);
        AbstractC0077y.o(k0(), null, 0, new I(iVar, hVar, v2 != null ? v2.l(new C0012g(iVar, 16, hVar)) : null, null), 3);
    }
}
