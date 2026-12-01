package androidx.compose.foundation.text.modifiers;

import A0.i;
import C.AbstractC0026n;
import O.n;
import p000a.a;
import p024j0.O;
import p045s0.C0325e;
import p045s0.F;
import p055x0.d;
import v1.c;

/* JADX INFO: loaded from: classes.dex */
public final class TextAnnotatedStringElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0325e f2130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F f2131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f2132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f2133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2134e;
    public final boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2135g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2136h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i f2137i;

    public TextAnnotatedStringElement(C0325e c0325e, F f, d dVar, c cVar, int i2, boolean z2, int i3, int i4, i iVar) {
        this.f2130a = c0325e;
        this.f2131b = f;
        this.f2132c = dVar;
        this.f2133d = cVar;
        this.f2134e = i2;
        this.f = z2;
        this.f2135g = i3;
        this.f2136h = i4;
        this.f2137i = iVar;
    }

    @Override // p024j0.O
    public final n e() {
        return new p052w.n(this.f2130a, this.f2131b, this.f2132c, this.f2133d, this.f2134e, this.f, this.f2135g, this.f2136h, null, null, null, this.f2137i, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextAnnotatedStringElement)) {
            return false;
        }
        TextAnnotatedStringElement textAnnotatedStringElement = (TextAnnotatedStringElement) obj;
        return w1.i.a(this.f2137i, textAnnotatedStringElement.f2137i) && this.f2130a.equals(textAnnotatedStringElement.f2130a) && w1.i.a(this.f2131b, textAnnotatedStringElement.f2131b) && w1.i.a(null, null) && w1.i.a(this.f2132c, textAnnotatedStringElement.f2132c) && this.f2133d == textAnnotatedStringElement.f2133d && a.n(this.f2134e, textAnnotatedStringElement.f2134e) && this.f == textAnnotatedStringElement.f && this.f2135g == textAnnotatedStringElement.f2135g && this.f2136h == textAnnotatedStringElement.f2136h && w1.i.a(null, null);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0025  */
    @Override // p024j0.O
    public final void f(n nVar) {
        boolean z2;
        p052w.n nVar2 = (p052w.n) nVar;
        i iVar = nVar2.f5108B;
        i iVar2 = this.f2137i;
        boolean zA = w1.i.a(iVar2, iVar);
        nVar2.f5108B = iVar2;
        if (zA) {
            F f = nVar2.f5115r;
            F f2 = this.f2131b;
            if (f2 == f) {
                f2.getClass();
            } else if (!f2.f4725a.b(f.f4725a)) {
                z2 = true;
            }
            z2 = false;
        } else {
            z2 = true;
        }
        boolean z3 = z2;
        nVar2.v0(z3, nVar2.A0(this.f2130a), nVar2.z0(this.f2131b, this.f2136h, this.f2135g, this.f, this.f2132c, this.f2134e), nVar2.y0(this.f2133d, null, null));
    }

    public final int hashCode() {
        int iHashCode = (this.f2132c.hashCode() + ((this.f2131b.hashCode() + (this.f2130a.hashCode() * 31)) * 31)) * 31;
        c cVar = this.f2133d;
        int iC = (((AbstractC0026n.c(AbstractC0026n.b(this.f2134e, (iHashCode + (cVar != null ? cVar.hashCode() : 0)) * 31, 31), 31, this.f) + this.f2135g) * 31) + this.f2136h) * 923521;
        i iVar = this.f2137i;
        return (iC + (iVar != null ? iVar.hashCode() : 0)) * 31;
    }
}
