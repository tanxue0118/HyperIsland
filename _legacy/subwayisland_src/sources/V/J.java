package V;

import C.AbstractC0026n;
import C.C0012g;
import p024j0.InterfaceC0183s;

/* JADX INFO: loaded from: classes.dex */
public final class J extends O.n implements InterfaceC0183s {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f1725A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public I f1726B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f1727C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public long f1728D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public long f1729E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f1730F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public C.G f1731G;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f1732q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f1733r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f1734s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f1735t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f1736u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f1737v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f1738w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f1739x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f1740y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f1741z;

    @Override // p024j0.InterfaceC0183s
    public final p018h0.o g(p018h0.p pVar, p018h0.m mVar, long j2) {
        p018h0.v vVarF = mVar.f(j2);
        return pVar.b0(vVarF.f2760d, vVarF.f2761e, p028k1.u.f3713d, new C0012g(vVarF, 8, this));
    }

    @Override // O.n
    public final boolean l0() {
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb.append(this.f1732q);
        sb.append(", scaleY=");
        sb.append(this.f1733r);
        sb.append(", alpha = ");
        sb.append(this.f1734s);
        sb.append(", translationX=");
        sb.append(this.f1735t);
        sb.append(", translationY=");
        sb.append(this.f1736u);
        sb.append(", shadowElevation=");
        sb.append(this.f1737v);
        sb.append(", rotationX=");
        sb.append(this.f1738w);
        sb.append(", rotationY=");
        sb.append(this.f1739x);
        sb.append(", rotationZ=");
        sb.append(this.f1740y);
        sb.append(", cameraDistance=");
        sb.append(this.f1741z);
        sb.append(", transformOrigin=");
        long j2 = this.f1725A;
        int i2 = M.f1745b;
        sb.append((Object) ("TransformOrigin(packedValue=" + j2 + ')'));
        sb.append(", shape=");
        sb.append(this.f1726B);
        sb.append(", clip=");
        sb.append(this.f1727C);
        sb.append(", renderEffect=null, ambientShadowColor=");
        AbstractC0026n.l(this.f1728D, sb, ", spotShadowColor=");
        AbstractC0026n.l(this.f1729E, sb, ", compositingStrategy=");
        sb.append((Object) ("CompositingStrategy(value=" + this.f1730F + ')'));
        sb.append(')');
        return sb.toString();
    }
}
