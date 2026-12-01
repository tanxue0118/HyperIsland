package p027k0;

import A0.i;
import A0.n;
import C.C0;
import C.C0034r0;
import U.b;
import V.AbstractC0096c;
import V.AbstractC0106m;
import V.C;
import V.C0095b;
import V.C0099f;
import V.D;
import V.F;
import V.M;
import V.o;
import Y.c;
import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import p024j0.c0;

/* JADX INFO: loaded from: classes.dex */
public final class A0 implements c0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0234w f3287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0 f3288e;
    public C0034r0 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3289g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3291i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3292j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C0099f f3293k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0239y0 f3297o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3298p;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0237x0 f3290h = new C0237x0();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0231u0 f3294l = new C0231u0(I.f3328h);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i f3295m = new i(12);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f3296n = M.f1744a;

    public A0(C0234w c0234w, C0 c2, C0034r0 c0034r0) {
        this.f3287d = c0234w;
        this.f3288e = c2;
        this.f = c0034r0;
        C0239y0 c0239y0 = new C0239y0();
        RenderNode renderNode = c0239y0.f3697a;
        renderNode.setHasOverlappingRendering(true);
        renderNode.setClipToBounds(false);
        this.f3297o = c0239y0;
    }

    @Override // p024j0.c0
    public final void a(b bVar, boolean z2) {
        C0239y0 c0239y0 = this.f3297o;
        C0231u0 c0231u0 = this.f3294l;
        if (!z2) {
            AbstractC0106m.s(c0231u0.b(c0239y0), bVar);
            return;
        }
        float[] fArrA = c0231u0.a(c0239y0);
        if (fArrA != null) {
            AbstractC0106m.s(fArrA, bVar);
            return;
        }
        bVar.f1677a = 0.0f;
        bVar.f1678b = 0.0f;
        bVar.f1679c = 0.0f;
        bVar.f1680d = 0.0f;
    }

    @Override // p024j0.c0
    public final void b(C0 c2, C0034r0 c0034r0) {
        k(false);
        this.f3291i = false;
        this.f3292j = false;
        this.f3296n = M.f1744a;
        this.f3288e = c2;
        this.f = c0034r0;
    }

    @Override // p024j0.c0
    public final void c(o oVar, c cVar) {
        Canvas canvasA = AbstractC0096c.a(oVar);
        boolean zIsHardwareAccelerated = canvasA.isHardwareAccelerated();
        C0239y0 c0239y0 = this.f3297o;
        if (zIsHardwareAccelerated) {
            h();
            boolean z2 = c0239y0.f3697a.getElevation() > 0.0f;
            this.f3292j = z2;
            if (z2) {
                oVar.g();
            }
            canvasA.drawRenderNode(c0239y0.f3697a);
            if (this.f3292j) {
                oVar.m();
                return;
            }
            return;
        }
        float left = c0239y0.f3697a.getLeft();
        float top = c0239y0.f3697a.getTop();
        float right = c0239y0.f3697a.getRight();
        float bottom = c0239y0.f3697a.getBottom();
        if (c0239y0.f3697a.getAlpha() < 1.0f) {
            C0099f c0099fF = this.f3293k;
            if (c0099fF == null) {
                c0099fF = AbstractC0106m.f();
                this.f3293k = c0099fF;
            }
            c0099fF.c(c0239y0.f3697a.getAlpha());
            canvasA.saveLayer(left, top, right, bottom, c0099fF.f1753a);
        } else {
            oVar.i();
        }
        oVar.p(left, top);
        oVar.e(this.f3294l.b(c0239y0));
        if (c0239y0.f3697a.getClipToOutline() || c0239y0.f3697a.getClipToBounds()) {
            this.f3290h.a(oVar);
        }
        C0 c2 = this.f3288e;
        if (c2 != null) {
            c2.g(oVar, null);
        }
        oVar.a();
        k(false);
    }

    @Override // p024j0.c0
    public final boolean d(long j2) {
        C c2;
        float fD = U.c.d(j2);
        float fE = U.c.e(j2);
        C0239y0 c0239y0 = this.f3297o;
        if (c0239y0.f3697a.getClipToBounds()) {
            return 0.0f <= fD && fD < ((float) c0239y0.f3697a.getWidth()) && 0.0f <= fE && fE < ((float) c0239y0.f3697a.getHeight());
        }
        if (!c0239y0.f3697a.getClipToOutline()) {
            return true;
        }
        C0237x0 c0237x0 = this.f3290h;
        if (c0237x0.f3695l && (c2 = c0237x0.f3686b) != null) {
            return P.m(c2, U.c.d(j2), U.c.e(j2), null, null);
        }
        return true;
    }

    @Override // p024j0.c0
    public final void e() {
        C0239y0 c0239y0 = this.f3297o;
        if (c0239y0.f3697a.hasDisplayList()) {
            c0239y0.f3697a.discardDisplayList();
        }
        this.f3288e = null;
        this.f = null;
        this.f3291i = true;
        k(false);
        C0234w c0234w = this.f3287d;
        c0234w.f3616C = true;
        c0234w.B(this);
    }

    @Override // p024j0.c0
    public final long f(long j2, boolean z2) {
        C0239y0 c0239y0 = this.f3297o;
        C0231u0 c0231u0 = this.f3294l;
        if (!z2) {
            return AbstractC0106m.r(c0231u0.b(c0239y0), j2);
        }
        float[] fArrA = c0231u0.a(c0239y0);
        if (fArrA != null) {
            return AbstractC0106m.r(fArrA, j2);
        }
        return 9187343241974906880L;
    }

    @Override // p024j0.c0
    public final void g(long j2) {
        C0239y0 c0239y0 = this.f3297o;
        int left = c0239y0.f3697a.getLeft();
        int top = c0239y0.f3697a.getTop();
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        if (left == i2 && top == i3) {
            return;
        }
        if (left != i2) {
            c0239y0.f3697a.offsetLeftAndRight(i2 - left);
        }
        if (top != i3) {
            c0239y0.f3697a.offsetTopAndBottom(i3 - top);
        }
        g1.f3521a.a(this.f3287d);
        this.f3294l.c();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0023  */
    @Override // p024j0.c0
    public final void h() {
        D d2;
        boolean z2 = this.f3289g;
        C0239y0 c0239y0 = this.f3297o;
        if (z2 || !c0239y0.f3697a.hasDisplayList()) {
            if (c0239y0.f3697a.getClipToOutline()) {
                C0237x0 c0237x0 = this.f3290h;
                if (c0237x0.f) {
                    c0237x0.d();
                    d2 = c0237x0.f3688d;
                } else {
                    d2 = null;
                }
            } else {
                d2 = null;
            }
            C0 c2 = this.f3288e;
            if (c2 != null) {
                RenderNode renderNode = c0239y0.f3697a;
                RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
                i iVar = this.f3295m;
                C0095b c0095b = (C0095b) iVar.f33e;
                Canvas canvas = c0095b.f1748a;
                c0095b.f1748a = recordingCanvasBeginRecording;
                if (d2 != null) {
                    c0095b.i();
                    c0095b.f(d2, 1);
                }
                c2.g(c0095b, null);
                if (d2 != null) {
                    c0095b.a();
                }
                ((C0095b) iVar.f33e).f1748a = canvas;
                renderNode.endRecording();
            }
            k(false);
        }
    }

    @Override // p024j0.c0
    public final void i(F f) {
        C0034r0 c0034r0;
        int i2 = f.f1699d | this.f3298p;
        int i3 = i2 & 4096;
        if (i3 != 0) {
            this.f3296n = f.f1711q;
        }
        C0239y0 c0239y0 = this.f3297o;
        boolean clipToOutline = c0239y0.f3697a.getClipToOutline();
        C0237x0 c0237x0 = this.f3290h;
        boolean z2 = false;
        boolean z3 = clipToOutline && c0237x0.f;
        if ((i2 & 1) != 0) {
            c0239y0.f3697a.setScaleX(f.f1700e);
        }
        if ((i2 & 2) != 0) {
            c0239y0.f3697a.setScaleY(f.f);
        }
        if ((i2 & 4) != 0) {
            c0239y0.f3697a.setAlpha(f.f1701g);
        }
        if ((i2 & 8) != 0) {
            c0239y0.f3697a.setTranslationX(f.f1702h);
        }
        if ((i2 & 16) != 0) {
            c0239y0.f3697a.setTranslationY(f.f1703i);
        }
        if ((i2 & 32) != 0) {
            c0239y0.f3697a.setElevation(f.f1704j);
        }
        if ((i2 & 64) != 0) {
            c0239y0.f3697a.setAmbientShadowColor(AbstractC0106m.z(f.f1705k));
        }
        if ((i2 & 128) != 0) {
            c0239y0.f3697a.setSpotShadowColor(AbstractC0106m.z(f.f1706l));
        }
        if ((i2 & 1024) != 0) {
            c0239y0.f3697a.setRotationZ(f.f1709o);
        }
        if ((i2 & 256) != 0) {
            c0239y0.f3697a.setRotationX(f.f1707m);
        }
        if ((i2 & 512) != 0) {
            c0239y0.f3697a.setRotationY(f.f1708n);
        }
        if ((i2 & 2048) != 0) {
            c0239y0.f3697a.setCameraDistance(f.f1710p);
        }
        if (i3 != 0) {
            c0239y0.f3697a.setPivotX(M.a(this.f3296n) * c0239y0.f3697a.getWidth());
            c0239y0.f3697a.setPivotY(M.b(this.f3296n) * c0239y0.f3697a.getHeight());
        }
        boolean z4 = f.f1713s;
        n nVar = AbstractC0106m.f1767a;
        boolean z5 = z4 && f.f1712r != nVar;
        if ((i2 & 24576) != 0) {
            c0239y0.f3697a.setClipToOutline(z5);
            c0239y0.f3697a.setClipToBounds(f.f1713s && f.f1712r == nVar);
        }
        if ((131072 & i2) != 0) {
            if (Build.VERSION.SDK_INT >= 31) {
                C0241z0.f3700a.a(c0239y0.f3697a, null);
            } else {
                c0239y0.getClass();
            }
        }
        if ((32768 & i2) != 0) {
            int i4 = f.f1714t;
            boolean zM = AbstractC0106m.m(i4, 1);
            RenderNode renderNode = c0239y0.f3697a;
            if (zM) {
                renderNode.setUseCompositingLayer(true, null);
                renderNode.setHasOverlappingRendering(true);
            } else if (AbstractC0106m.m(i4, 2)) {
                renderNode.setUseCompositingLayer(false, null);
                renderNode.setHasOverlappingRendering(false);
            } else {
                renderNode.setUseCompositingLayer(false, null);
                renderNode.setHasOverlappingRendering(true);
            }
        }
        boolean zC = this.f3290h.c(f.f1718x, f.f1701g, z5, f.f1704j, f.f1715u);
        if (c0237x0.f3689e) {
            c0239y0.f3697a.setOutline(c0237x0.b());
        }
        if (z5 && c0237x0.f) {
            z2 = true;
        }
        C0234w c0234w = this.f3287d;
        if (z3 == z2 && (!z2 || !zC)) {
            g1.f3521a.a(c0234w);
        } else if (!this.f3289g && !this.f3291i) {
            c0234w.invalidate();
            k(true);
        }
        if (!this.f3292j && c0239y0.f3697a.getElevation() > 0.0f && (c0034r0 = this.f) != null) {
            c0034r0.d();
        }
        if ((i2 & 7963) != 0) {
            this.f3294l.c();
        }
        this.f3298p = f.f1699d;
    }

    @Override // p024j0.c0
    public final void invalidate() {
        if (this.f3289g || this.f3291i) {
            return;
        }
        this.f3287d.invalidate();
        k(true);
    }

    @Override // p024j0.c0
    public final void j(long j2) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        float fA = M.a(this.f3296n) * i2;
        C0239y0 c0239y0 = this.f3297o;
        c0239y0.f3697a.setPivotX(fA);
        c0239y0.f3697a.setPivotY(M.b(this.f3296n) * i3);
        if (c0239y0.f3697a.setPosition(c0239y0.f3697a.getLeft(), c0239y0.f3697a.getTop(), c0239y0.f3697a.getLeft() + i2, c0239y0.f3697a.getTop() + i3)) {
            c0239y0.f3697a.setOutline(this.f3290h.b());
            if (!this.f3289g && !this.f3291i) {
                this.f3287d.invalidate();
                k(true);
            }
            this.f3294l.c();
        }
    }

    public final void k(boolean z2) {
        if (z2 != this.f3289g) {
            this.f3289g = z2;
            this.f3287d.t(this, z2);
        }
    }
}
