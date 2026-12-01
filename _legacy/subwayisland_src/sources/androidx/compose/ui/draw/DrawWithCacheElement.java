package androidx.compose.ui.draw;

import O.n;
import S.b;
import p024j0.O;
import v1.c;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
final class DrawWithCacheElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f2155a;

    public DrawWithCacheElement(c cVar) {
        this.f2155a = cVar;
    }

    @Override // p024j0.O
    public final n e() {
        return new b(new S.c(), this.f2155a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawWithCacheElement) && i.a(this.f2155a, ((DrawWithCacheElement) obj).f2155a);
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        b bVar = (b) nVar;
        bVar.f1610s = this.f2155a;
        bVar.v0();
    }

    public final int hashCode() {
        return this.f2155a.hashCode();
    }

    public final String toString() {
        return "DrawWithCacheElement(onBuildDrawCache=" + this.f2155a + ')';
    }
}
