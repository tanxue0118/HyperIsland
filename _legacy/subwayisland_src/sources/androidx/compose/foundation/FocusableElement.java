package androidx.compose.foundation;

import O.n;
import p024j0.O;
import p033n.L;
import p040q.i;

/* JADX INFO: loaded from: classes.dex */
final class FocusableElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f2055a;

    public FocusableElement(i iVar) {
        this.f2055a = iVar;
    }

    @Override // p024j0.O
    public final n e() {
        return new L(this.f2055a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FocusableElement) {
            return w1.i.a(this.f2055a, ((FocusableElement) obj).f2055a);
        }
        return false;
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        ((L) nVar).y0(this.f2055a);
    }

    public final int hashCode() {
        i iVar = this.f2055a;
        if (iVar != null) {
            return iVar.hashCode();
        }
        return 0;
    }
}
