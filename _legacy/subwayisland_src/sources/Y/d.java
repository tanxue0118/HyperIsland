package Y;

import A0.i;
import V.q;
import android.graphics.Matrix;
import android.graphics.RenderNode;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f1969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X.b f1970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RenderNode f1971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f1972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Matrix f1973e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1974g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1975h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1976i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1977j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f1978k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f1979l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f1980m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f1981n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f1982o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f1983p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f1984q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f1985r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f1986s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1987t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1988u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1989v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1990w;

    public d() {
        i iVar = new i(12);
        X.b bVar = new X.b();
        this.f1969a = iVar;
        this.f1970b = bVar;
        RenderNode renderNode = new RenderNode("graphicsLayer");
        this.f1971c = renderNode;
        this.f1972d = 0L;
        renderNode.setClipToBounds(false);
        b(renderNode, 0);
        this.f1974g = 1.0f;
        this.f1975h = 3;
        this.f1976i = 1.0f;
        this.f1977j = 1.0f;
        long j2 = q.f1770b;
        this.f1981n = j2;
        this.f1982o = j2;
        this.f1986s = 8.0f;
        this.f1990w = 0;
    }

    public static void b(RenderNode renderNode, int i2) {
        if (p000a.a.o(i2, 1)) {
            renderNode.setUseCompositingLayer(true, null);
            renderNode.setHasOverlappingRendering(true);
        } else if (p000a.a.o(i2, 2)) {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    public final void a() {
        boolean z2 = this.f1987t;
        boolean z3 = false;
        boolean z4 = z2 && !this.f;
        if (z2 && this.f) {
            z3 = true;
        }
        boolean z5 = this.f1988u;
        RenderNode renderNode = this.f1971c;
        if (z4 != z5) {
            this.f1988u = z4;
            renderNode.setClipToBounds(z4);
        }
        if (z3 != this.f1989v) {
            this.f1989v = z3;
            renderNode.setClipToOutline(z3);
        }
    }

    public final void c(boolean z2) {
        this.f1987t = z2;
        a();
    }
}
