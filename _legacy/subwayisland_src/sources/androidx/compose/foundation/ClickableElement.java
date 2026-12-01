package androidx.compose.foundation;

import C.AbstractC0026n;
import O.n;
import p024j0.O;
import p033n.C0281z;
import p033n.W;
import p040q.i;

/* JADX INFO: loaded from: classes.dex */
final class ClickableElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f2050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W f2051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p041q0.e f2054e;
    public final v1.a f;

    public ClickableElement(i iVar, W w2, boolean z2, String str, p041q0.e eVar, v1.a aVar) {
        this.f2050a = iVar;
        this.f2051b = w2;
        this.f2052c = z2;
        this.f2053d = str;
        this.f2054e = eVar;
        this.f = aVar;
    }

    @Override // p024j0.O
    public final n e() {
        return new C0281z(this.f2050a, this.f2051b, this.f2052c, this.f2053d, this.f2054e, this.f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ClickableElement.class != obj.getClass()) {
            return false;
        }
        ClickableElement clickableElement = (ClickableElement) obj;
        return w1.i.a(this.f2050a, clickableElement.f2050a) && w1.i.a(this.f2051b, clickableElement.f2051b) && this.f2052c == clickableElement.f2052c && w1.i.a(this.f2053d, clickableElement.f2053d) && w1.i.a(this.f2054e, clickableElement.f2054e) && this.f == clickableElement.f;
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        ((C0281z) nVar).B0(this.f2050a, this.f2051b, this.f2052c, this.f2053d, this.f2054e, this.f);
    }

    public final int hashCode() {
        i iVar = this.f2050a;
        int iHashCode = (iVar != null ? iVar.hashCode() : 0) * 31;
        W w2 = this.f2051b;
        int iC = AbstractC0026n.c((iHashCode + (w2 != null ? w2.hashCode() : 0)) * 31, 31, this.f2052c);
        String str = this.f2053d;
        int iHashCode2 = (iC + (str != null ? str.hashCode() : 0)) * 31;
        p041q0.e eVar = this.f2054e;
        return this.f.hashCode() + ((iHashCode2 + (eVar != null ? Integer.hashCode(eVar.f4514a) : 0)) * 31);
    }
}
