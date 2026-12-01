package androidx.compose.foundation.selection;

import C.AbstractC0026n;
import O.n;
import p024j0.O;
import p040q.i;
import p041q0.e;
import v1.c;

/* JADX INFO: loaded from: classes.dex */
final class ToggleableElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f2117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f2119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f2120e;

    public ToggleableElement(boolean z2, i iVar, boolean z3, e eVar, c cVar) {
        this.f2116a = z2;
        this.f2117b = iVar;
        this.f2118c = z3;
        this.f2119d = eVar;
        this.f2120e = cVar;
    }

    @Override // p024j0.O
    public final n e() {
        e eVar = this.f2119d;
        return new p046t.a(this.f2116a, this.f2117b, this.f2118c, eVar, this.f2120e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ToggleableElement.class != obj.getClass()) {
            return false;
        }
        ToggleableElement toggleableElement = (ToggleableElement) obj;
        return this.f2116a == toggleableElement.f2116a && w1.i.a(this.f2117b, toggleableElement.f2117b) && w1.i.a(null, null) && this.f2118c == toggleableElement.f2118c && this.f2119d.equals(toggleableElement.f2119d) && this.f2120e == toggleableElement.f2120e;
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        p046t.a aVar = (p046t.a) nVar;
        boolean z2 = aVar.f4879K;
        boolean z3 = this.f2116a;
        if (z2 != z3) {
            aVar.f4879K = z3;
            p004b0.c.H(aVar);
        }
        aVar.f4880L = this.f2120e;
        aVar.B0(this.f2117b, null, this.f2118c, null, this.f2119d, aVar.f4881M);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f2116a) * 31;
        i iVar = this.f2117b;
        return this.f2120e.hashCode() + AbstractC0026n.b(this.f2119d.f4514a, AbstractC0026n.c((iHashCode + (iVar != null ? iVar.hashCode() : 0)) * 961, 31, this.f2118c), 31);
    }
}
