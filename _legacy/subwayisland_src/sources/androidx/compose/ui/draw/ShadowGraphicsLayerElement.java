package androidx.compose.ui.draw;

import C.AbstractC0026n;
import C.G;
import E0.e;
import O.n;
import V.C0105l;
import V.I;
import V.q;
import p024j0.O;
import p024j0.X;
import p036o.k;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class ShadowGraphicsLayerElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f2156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2159d;

    public ShadowGraphicsLayerElement(I i2, boolean z2, long j2, long j3) {
        float f = k.f4131a;
        this.f2156a = i2;
        this.f2157b = z2;
        this.f2158c = j2;
        this.f2159d = j3;
    }

    @Override // p024j0.O
    public final n e() {
        G g2 = new G(9, this);
        C0105l c0105l = new C0105l();
        c0105l.f1766q = g2;
        return c0105l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShadowGraphicsLayerElement)) {
            return false;
        }
        ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) obj;
        shadowGraphicsLayerElement.getClass();
        float f = k.f4134d;
        return e.a(f, f) && i.a(this.f2156a, shadowGraphicsLayerElement.f2156a) && this.f2157b == shadowGraphicsLayerElement.f2157b && q.c(this.f2158c, shadowGraphicsLayerElement.f2158c) && q.c(this.f2159d, shadowGraphicsLayerElement.f2159d);
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        C0105l c0105l = (C0105l) nVar;
        c0105l.f1766q = new G(9, this);
        X x2 = p000a.a.J(c0105l, 2).f3169p;
        if (x2 != null) {
            x2.U0(c0105l.f1766q, true);
        }
    }

    public final int hashCode() {
        int iC = AbstractC0026n.c((this.f2156a.hashCode() + (Float.hashCode(k.f4134d) * 31)) * 31, 31, this.f2157b);
        int i2 = q.f1775h;
        return Long.hashCode(this.f2159d) + AbstractC0026n.d(this.f2158c, iC, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        sb.append((Object) e.b(k.f4134d));
        sb.append(", shape=");
        sb.append(this.f2156a);
        sb.append(", clip=");
        sb.append(this.f2157b);
        sb.append(", ambientColor=");
        AbstractC0026n.l(this.f2158c, sb, ", spotColor=");
        sb.append((Object) q.i(this.f2159d));
        sb.append(')');
        return sb.toString();
    }
}
