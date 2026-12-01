package androidx.compose.ui.layout;

import O.n;
import p018h0.r;
import p024j0.O;
import p028k1.w;
import v1.c;

/* JADX INFO: loaded from: classes.dex */
final class OnSizeChangedModifier extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f2195a;

    public OnSizeChangedModifier(c cVar) {
        this.f2195a = cVar;
    }

    @Override // p024j0.O
    public final n e() {
        r rVar = new r();
        rVar.f2755q = this.f2195a;
        rVar.f2756r = w.b(Integer.MIN_VALUE, Integer.MIN_VALUE);
        return rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OnSizeChangedModifier) {
            return this.f2195a == ((OnSizeChangedModifier) obj).f2195a;
        }
        return false;
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        r rVar = (r) nVar;
        rVar.f2755q = this.f2195a;
        rVar.f2756r = w.b(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public final int hashCode() {
        return this.f2195a.hashCode();
    }
}
