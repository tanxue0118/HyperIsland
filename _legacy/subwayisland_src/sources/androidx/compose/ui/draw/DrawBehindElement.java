package androidx.compose.ui.draw;

import O.n;
import S.d;
import p024j0.O;
import v1.c;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
final class DrawBehindElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f2154a;

    public DrawBehindElement(c cVar) {
        this.f2154a = cVar;
    }

    @Override // p024j0.O
    public final n e() {
        d dVar = new d();
        dVar.f1613q = this.f2154a;
        return dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawBehindElement) && i.a(this.f2154a, ((DrawBehindElement) obj).f2154a);
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        ((d) nVar).f1613q = this.f2154a;
    }

    public final int hashCode() {
        return this.f2154a.hashCode();
    }

    public final String toString() {
        return "DrawBehindElement(onDraw=" + this.f2154a + ')';
    }
}
