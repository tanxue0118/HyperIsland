package androidx.compose.ui.semantics;

import O.m;
import O.n;
import p024j0.O;
import p041q0.b;
import v1.c;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class AppendedSemanticsElement extends O implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f2198b;

    public AppendedSemanticsElement(c cVar, boolean z2) {
        this.f2197a = z2;
        this.f2198b = cVar;
    }

    @Override // p024j0.O
    public final n e() {
        b bVar = new b();
        bVar.f4509q = this.f2197a;
        bVar.f4510r = this.f2198b;
        return bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppendedSemanticsElement)) {
            return false;
        }
        AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) obj;
        return this.f2197a == appendedSemanticsElement.f2197a && i.a(this.f2198b, appendedSemanticsElement.f2198b);
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        b bVar = (b) nVar;
        bVar.f4509q = this.f2197a;
        bVar.f4510r = this.f2198b;
    }

    public final int hashCode() {
        return this.f2198b.hashCode() + (Boolean.hashCode(this.f2197a) * 31);
    }

    public final String toString() {
        return "AppendedSemanticsElement(mergeDescendants=" + this.f2197a + ", properties=" + this.f2198b + ')';
    }
}
