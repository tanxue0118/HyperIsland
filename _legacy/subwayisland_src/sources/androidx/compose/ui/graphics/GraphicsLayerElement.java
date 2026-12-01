package androidx.compose.ui.graphics;

import C.AbstractC0026n;
import C.G;
import O.n;
import V.AbstractC0106m;
import V.I;
import V.J;
import V.M;
import V.q;
import p024j0.O;
import p024j0.X;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
final class GraphicsLayerElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f2174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f2175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f2176e;
    public final float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f2177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f2178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f2179i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f2180j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f2181k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final I f2182l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f2183m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f2184n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f2185o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f2186p;

    public GraphicsLayerElement(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j2, I i2, boolean z2, long j3, long j4, int i3) {
        this.f2172a = f;
        this.f2173b = f2;
        this.f2174c = f3;
        this.f2175d = f4;
        this.f2176e = f5;
        this.f = f6;
        this.f2177g = f7;
        this.f2178h = f8;
        this.f2179i = f9;
        this.f2180j = f10;
        this.f2181k = j2;
        this.f2182l = i2;
        this.f2183m = z2;
        this.f2184n = j3;
        this.f2185o = j4;
        this.f2186p = i3;
    }

    @Override // p024j0.O
    public final n e() {
        J j2 = new J();
        j2.f1732q = this.f2172a;
        j2.f1733r = this.f2173b;
        j2.f1734s = this.f2174c;
        j2.f1735t = this.f2175d;
        j2.f1736u = this.f2176e;
        j2.f1737v = this.f;
        j2.f1738w = this.f2177g;
        j2.f1739x = this.f2178h;
        j2.f1740y = this.f2179i;
        j2.f1741z = this.f2180j;
        j2.f1725A = this.f2181k;
        j2.f1726B = this.f2182l;
        j2.f1727C = this.f2183m;
        j2.f1728D = this.f2184n;
        j2.f1729E = this.f2185o;
        j2.f1730F = this.f2186p;
        j2.f1731G = new G(10, j2);
        return j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GraphicsLayerElement)) {
            return false;
        }
        GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) obj;
        if (Float.compare(this.f2172a, graphicsLayerElement.f2172a) != 0 || Float.compare(this.f2173b, graphicsLayerElement.f2173b) != 0 || Float.compare(this.f2174c, graphicsLayerElement.f2174c) != 0 || Float.compare(this.f2175d, graphicsLayerElement.f2175d) != 0 || Float.compare(this.f2176e, graphicsLayerElement.f2176e) != 0 || Float.compare(this.f, graphicsLayerElement.f) != 0 || Float.compare(this.f2177g, graphicsLayerElement.f2177g) != 0 || Float.compare(this.f2178h, graphicsLayerElement.f2178h) != 0 || Float.compare(this.f2179i, graphicsLayerElement.f2179i) != 0 || Float.compare(this.f2180j, graphicsLayerElement.f2180j) != 0) {
            return false;
        }
        int i2 = M.f1745b;
        return this.f2181k == graphicsLayerElement.f2181k && i.a(this.f2182l, graphicsLayerElement.f2182l) && this.f2183m == graphicsLayerElement.f2183m && i.a(null, null) && q.c(this.f2184n, graphicsLayerElement.f2184n) && q.c(this.f2185o, graphicsLayerElement.f2185o) && AbstractC0106m.m(this.f2186p, graphicsLayerElement.f2186p);
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        J j2 = (J) nVar;
        j2.f1732q = this.f2172a;
        j2.f1733r = this.f2173b;
        j2.f1734s = this.f2174c;
        j2.f1735t = this.f2175d;
        j2.f1736u = this.f2176e;
        j2.f1737v = this.f;
        j2.f1738w = this.f2177g;
        j2.f1739x = this.f2178h;
        j2.f1740y = this.f2179i;
        j2.f1741z = this.f2180j;
        j2.f1725A = this.f2181k;
        j2.f1726B = this.f2182l;
        j2.f1727C = this.f2183m;
        j2.f1728D = this.f2184n;
        j2.f1729E = this.f2185o;
        j2.f1730F = this.f2186p;
        X x2 = p000a.a.J(j2, 2).f3169p;
        if (x2 != null) {
            x2.U0(j2.f1731G, true);
        }
    }

    public final int hashCode() {
        int iA = AbstractC0026n.a(this.f2180j, AbstractC0026n.a(this.f2179i, AbstractC0026n.a(this.f2178h, AbstractC0026n.a(this.f2177g, AbstractC0026n.a(this.f, AbstractC0026n.a(this.f2176e, AbstractC0026n.a(this.f2175d, AbstractC0026n.a(this.f2174c, AbstractC0026n.a(this.f2173b, Float.hashCode(this.f2172a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i2 = M.f1745b;
        int iC = AbstractC0026n.c((this.f2182l.hashCode() + AbstractC0026n.d(this.f2181k, iA, 31)) * 31, 961, this.f2183m);
        int i3 = q.f1775h;
        return Integer.hashCode(this.f2186p) + AbstractC0026n.d(this.f2185o, AbstractC0026n.d(this.f2184n, iC, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GraphicsLayerElement(scaleX=");
        sb.append(this.f2172a);
        sb.append(", scaleY=");
        sb.append(this.f2173b);
        sb.append(", alpha=");
        sb.append(this.f2174c);
        sb.append(", translationX=");
        sb.append(this.f2175d);
        sb.append(", translationY=");
        sb.append(this.f2176e);
        sb.append(", shadowElevation=");
        sb.append(this.f);
        sb.append(", rotationX=");
        sb.append(this.f2177g);
        sb.append(", rotationY=");
        sb.append(this.f2178h);
        sb.append(", rotationZ=");
        sb.append(this.f2179i);
        sb.append(", cameraDistance=");
        sb.append(this.f2180j);
        sb.append(", transformOrigin=");
        int i2 = M.f1745b;
        sb.append((Object) ("TransformOrigin(packedValue=" + this.f2181k + ')'));
        sb.append(", shape=");
        sb.append(this.f2182l);
        sb.append(", clip=");
        sb.append(this.f2183m);
        sb.append(", renderEffect=null, ambientShadowColor=");
        AbstractC0026n.l(this.f2184n, sb, ", spotShadowColor=");
        sb.append((Object) q.i(this.f2185o));
        sb.append(", compositingStrategy=");
        sb.append((Object) ("CompositingStrategy(value=" + this.f2186p + ')'));
        sb.append(')');
        return sb.toString();
    }
}
