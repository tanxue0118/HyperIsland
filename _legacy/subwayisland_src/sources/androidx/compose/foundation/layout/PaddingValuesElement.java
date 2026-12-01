package androidx.compose.foundation.layout;

import O.n;
import p024j0.O;
import p042r.y;
import p042r.z;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
final class PaddingValuesElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f2099a;

    public PaddingValuesElement(y yVar) {
        this.f2099a = yVar;
    }

    @Override // p024j0.O
    public final n e() {
        z zVar = new z();
        zVar.f4676q = this.f2099a;
        return zVar;
    }

    public final boolean equals(Object obj) {
        PaddingValuesElement paddingValuesElement = obj instanceof PaddingValuesElement ? (PaddingValuesElement) obj : null;
        if (paddingValuesElement == null) {
            return false;
        }
        return i.a(this.f2099a, paddingValuesElement.f2099a);
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        ((z) nVar).f4676q = this.f2099a;
    }

    public final int hashCode() {
        return this.f2099a.hashCode();
    }
}
