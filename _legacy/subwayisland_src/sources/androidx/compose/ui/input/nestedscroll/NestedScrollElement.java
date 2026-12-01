package androidx.compose.ui.input.nestedscroll;

import C.C0034r0;
import H0.l;
import O.n;
import p007c0.d;
import p007c0.g;
import p024j0.O;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
final class NestedScrollElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f2188a;

    public NestedScrollElement(d dVar) {
        this.f2188a = dVar;
    }

    @Override // p024j0.O
    public final n e() {
        return new g(l.f959a, this.f2188a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof NestedScrollElement)) {
            return false;
        }
        NestedScrollElement nestedScrollElement = (NestedScrollElement) obj;
        nestedScrollElement.getClass();
        Object obj2 = l.f959a;
        return obj2.equals(obj2) && i.a(nestedScrollElement.f2188a, this.f2188a);
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        g gVar = (g) nVar;
        gVar.f2383q = l.f959a;
        d dVar = gVar.f2384r;
        if (dVar.f2369a == gVar) {
            dVar.f2369a = null;
        }
        d dVar2 = this.f2188a;
        if (dVar2 == null) {
            gVar.f2384r = new d();
        } else if (!dVar2.equals(dVar)) {
            gVar.f2384r = dVar2;
        }
        if (gVar.f1557p) {
            d dVar3 = gVar.f2384r;
            dVar3.f2369a = gVar;
            dVar3.f2370b = new C0034r0(8, gVar);
            dVar3.f2371c = gVar.k0();
        }
    }

    public final int hashCode() {
        int iHashCode = l.f959a.hashCode() * 31;
        d dVar = this.f2188a;
        return iHashCode + (dVar != null ? dVar.hashCode() : 0);
    }
}
