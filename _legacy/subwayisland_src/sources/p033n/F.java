package p033n;

import A0.i;
import E0.j;
import S.e;
import U.c;
import U.f;
import V.AbstractC0096c;
import V.C0095b;
import V.o;
import X.b;
import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.widget.EdgeEffect;
import p000a.a;
import p024j0.B;
import p027k0.P;
import p028k1.w;
import p042r.y;

/* JADX INFO: loaded from: classes.dex */
public final class F extends P implements e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3886c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0269m f3887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final G f3888e;
    public Object f;

    public F(C0269m c0269m, G g2) {
        this.f3887d = c0269m;
        this.f3888e = g2;
    }

    public static boolean u(float f, EdgeEffect edgeEffect, RecordingCanvas recordingCanvas) {
        if (f == 0.0f) {
            return edgeEffect.draw(recordingCanvas);
        }
        int iSave = recordingCanvas.save();
        recordingCanvas.rotate(f);
        boolean zDraw = edgeEffect.draw(recordingCanvas);
        recordingCanvas.restoreToCount(iSave);
        return zDraw;
    }

    public static boolean v(float f, long j2, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(f);
        canvas.translate(c.d(j2), c.e(j2));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    @Override // S.e
    public final void b(B b2) {
        boolean zV;
        boolean zU;
        float f;
        switch (this.f3886c) {
            case 0:
                b bVar = b2.f3029d;
                long jA = bVar.a();
                C0269m c0269m = this.f3887d;
                c0269m.l(jA);
                if (f.e(bVar.a())) {
                    b2.b();
                    return;
                }
                b2.b();
                c0269m.f.getValue();
                Canvas canvasA = AbstractC0096c.a(bVar.f1931e.f());
                G g2 = this.f3888e;
                boolean zF = G.f(g2.f);
                f0 f0Var = (f0) this.f;
                j jVar = j.f732d;
                y yVar = f0Var.f3986b;
                if (zF) {
                    zV = v(270.0f, a.b(-f.b(bVar.a()), b2.j0(b2.getLayoutDirection() == jVar ? yVar.f4672a : yVar.f4674c)), g2.c(), canvasA);
                } else {
                    zV = false;
                }
                if (G.f(g2.f3892d)) {
                    zV = v(0.0f, a.b(0.0f, b2.j0(yVar.f4673b)), g2.e(), canvasA) || zV;
                }
                if (G.f(g2.f3894g)) {
                    zV = v(90.0f, a.b(0.0f, b2.j0(b2.getLayoutDirection() == jVar ? yVar.f4674c : yVar.f4672a) + (-((float) w.N(f.d(bVar.a()))))), g2.d(), canvasA) || zV;
                }
                if (G.f(g2.f3893e)) {
                    zV = v(180.0f, a.b(-f.d(bVar.a()), (-f.b(bVar.a())) + b2.j0(yVar.f4675d)), g2.b(), canvasA) || zV;
                }
                if (zV) {
                    c0269m.g();
                    return;
                }
                return;
            default:
                b bVar2 = b2.f3029d;
                long jA2 = bVar2.a();
                C0269m c0269m2 = this.f3887d;
                c0269m2.l(jA2);
                if (f.e(bVar2.a())) {
                    b2.b();
                    return;
                }
                c0269m2.f.getValue();
                float fJ0 = b2.j0(B.f3877a);
                Canvas canvasA2 = AbstractC0096c.a(bVar2.f1931e.f());
                G g3 = this.f3888e;
                boolean z2 = G.f(g3.f3892d) || G.g(g3.f3895h) || G.f(g3.f3893e) || G.g(g3.f3896i);
                boolean z3 = G.f(g3.f) || G.g(g3.f3897j) || G.f(g3.f3894g) || G.g(g3.f3898k);
                if (z2 && z3) {
                    w().setPosition(0, 0, canvasA2.getWidth(), canvasA2.getHeight());
                } else if (z2) {
                    w().setPosition(0, 0, (w.N(fJ0) * 2) + canvasA2.getWidth(), canvasA2.getHeight());
                } else {
                    if (!z3) {
                        b2.b();
                        return;
                    }
                    w().setPosition(0, 0, canvasA2.getWidth(), (w.N(fJ0) * 2) + canvasA2.getHeight());
                }
                RecordingCanvas recordingCanvasBeginRecording = w().beginRecording();
                if (G.g(g3.f3897j)) {
                    EdgeEffect edgeEffectA = g3.f3897j;
                    if (edgeEffectA == null) {
                        edgeEffectA = g3.a();
                        g3.f3897j = edgeEffectA;
                    }
                    u(90.0f, edgeEffectA, recordingCanvasBeginRecording);
                    edgeEffectA.finish();
                }
                boolean zF2 = G.f(g3.f);
                C0270n c0270n = C0270n.f4017a;
                if (zF2) {
                    EdgeEffect edgeEffectC = g3.c();
                    zU = u(270.0f, edgeEffectC, recordingCanvasBeginRecording);
                    if (G.g(g3.f)) {
                        float fE = c.e(c0269m2.c());
                        EdgeEffect edgeEffectA2 = g3.f3897j;
                        if (edgeEffectA2 == null) {
                            edgeEffectA2 = g3.a();
                            g3.f3897j = edgeEffectA2;
                        }
                        int i2 = Build.VERSION.SDK_INT;
                        float fB = i2 >= 31 ? c0270n.b(edgeEffectC) : 0.0f;
                        float f2 = 1 - fE;
                        if (i2 >= 31) {
                            c0270n.c(edgeEffectA2, fB, f2);
                        } else {
                            edgeEffectA2.onPull(fB, f2);
                        }
                    } else {
                        fJ0 = fJ0;
                    }
                } else {
                    fJ0 = fJ0;
                    zU = false;
                }
                if (G.g(g3.f3895h)) {
                    EdgeEffect edgeEffectA3 = g3.f3895h;
                    if (edgeEffectA3 == null) {
                        edgeEffectA3 = g3.a();
                        g3.f3895h = edgeEffectA3;
                    }
                    u(180.0f, edgeEffectA3, recordingCanvasBeginRecording);
                    edgeEffectA3.finish();
                }
                if (G.f(g3.f3892d)) {
                    EdgeEffect edgeEffectE = g3.e();
                    boolean z4 = u(0.0f, edgeEffectE, recordingCanvasBeginRecording) || zU;
                    if (G.g(g3.f3892d)) {
                        float fD = c.d(c0269m2.c());
                        EdgeEffect edgeEffectA4 = g3.f3895h;
                        if (edgeEffectA4 == null) {
                            edgeEffectA4 = g3.a();
                            g3.f3895h = edgeEffectA4;
                        }
                        int i3 = Build.VERSION.SDK_INT;
                        float fB2 = i3 >= 31 ? c0270n.b(edgeEffectE) : 0.0f;
                        if (i3 >= 31) {
                            c0270n.c(edgeEffectA4, fB2, fD);
                        } else {
                            edgeEffectA4.onPull(fB2, fD);
                        }
                    }
                    zU = z4;
                }
                if (G.g(g3.f3898k)) {
                    EdgeEffect edgeEffectA5 = g3.f3898k;
                    if (edgeEffectA5 == null) {
                        edgeEffectA5 = g3.a();
                        g3.f3898k = edgeEffectA5;
                    }
                    u(270.0f, edgeEffectA5, recordingCanvasBeginRecording);
                    edgeEffectA5.finish();
                }
                if (G.f(g3.f3894g)) {
                    EdgeEffect edgeEffectD = g3.d();
                    boolean z5 = u(90.0f, edgeEffectD, recordingCanvasBeginRecording) || zU;
                    if (G.g(g3.f3894g)) {
                        float fE2 = c.e(c0269m2.c());
                        EdgeEffect edgeEffectA6 = g3.f3898k;
                        if (edgeEffectA6 == null) {
                            edgeEffectA6 = g3.a();
                            g3.f3898k = edgeEffectA6;
                        }
                        int i4 = Build.VERSION.SDK_INT;
                        float fB3 = i4 >= 31 ? c0270n.b(edgeEffectD) : 0.0f;
                        if (i4 >= 31) {
                            c0270n.c(edgeEffectA6, fB3, fE2);
                        } else {
                            edgeEffectA6.onPull(fB3, fE2);
                        }
                    }
                    zU = z5;
                }
                if (G.g(g3.f3896i)) {
                    EdgeEffect edgeEffectA7 = g3.f3896i;
                    if (edgeEffectA7 == null) {
                        edgeEffectA7 = g3.a();
                        g3.f3896i = edgeEffectA7;
                    }
                    f = 0.0f;
                    u(0.0f, edgeEffectA7, recordingCanvasBeginRecording);
                    edgeEffectA7.finish();
                } else {
                    f = 0.0f;
                }
                if (G.f(g3.f3893e)) {
                    EdgeEffect edgeEffectB = g3.b();
                    boolean z6 = u(180.0f, edgeEffectB, recordingCanvasBeginRecording) || zU;
                    if (G.g(g3.f3893e)) {
                        float fD2 = c.d(c0269m2.c());
                        EdgeEffect edgeEffectA8 = g3.f3896i;
                        if (edgeEffectA8 == null) {
                            edgeEffectA8 = g3.a();
                            g3.f3896i = edgeEffectA8;
                        }
                        int i5 = Build.VERSION.SDK_INT;
                        float fB4 = i5 >= 31 ? c0270n.b(edgeEffectB) : f;
                        float f3 = 1 - fD2;
                        if (i5 >= 31) {
                            c0270n.c(edgeEffectA8, fB4, f3);
                        } else {
                            edgeEffectA8.onPull(fB4, f3);
                        }
                    }
                    zU = z6;
                }
                if (zU) {
                    c0269m2.g();
                }
                float f4 = z3 ? f : fJ0;
                if (!z2) {
                    f = fJ0;
                }
                j layoutDirection = b2.getLayoutDirection();
                C0095b c0095b = new C0095b();
                c0095b.f1748a = recordingCanvasBeginRecording;
                long jA3 = bVar2.a();
                E0.b bVarG = bVar2.f1931e.g();
                j jVarH = bVar2.f1931e.h();
                o oVarF = bVar2.f1931e.f();
                long jI = bVar2.f1931e.i();
                A0.o oVar = bVar2.f1931e;
                Y.c cVar = (Y.c) oVar.f41b;
                oVar.p(b2);
                oVar.q(layoutDirection);
                oVar.o(c0095b);
                oVar.r(jA3);
                oVar.f41b = null;
                c0095b.i();
                try {
                    ((i) bVar2.f1931e.f40a).C(f4, f);
                    try {
                        b2.b();
                        float f5 = -f4;
                        float f6 = -f;
                        ((i) bVar2.f1931e.f40a).C(f5, f6);
                        c0095b.a();
                        A0.o oVar2 = bVar2.f1931e;
                        oVar2.p(bVarG);
                        oVar2.q(jVarH);
                        oVar2.o(oVarF);
                        oVar2.r(jI);
                        oVar2.f41b = cVar;
                        w().endRecording();
                        int iSave = canvasA2.save();
                        canvasA2.translate(f5, f6);
                        canvasA2.drawRenderNode(w());
                        canvasA2.restoreToCount(iSave);
                        return;
                    } catch (Throwable th) {
                        ((i) bVar2.f1931e.f40a).C(-f4, -f);
                        throw th;
                    }
                } catch (Throwable th2) {
                    c0095b.a();
                    A0.o oVar3 = bVar2.f1931e;
                    oVar3.p(bVarG);
                    oVar3.q(jVarH);
                    oVar3.o(oVarF);
                    oVar3.r(jI);
                    oVar3.f41b = cVar;
                    throw th2;
                }
        }
    }

    public RenderNode w() {
        RenderNode renderNode = (RenderNode) this.f;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNode2 = new RenderNode("AndroidEdgeEffectOverscrollEffect");
        this.f = renderNode2;
        return renderNode2;
    }

    public F(C0269m c0269m, G g2, f0 f0Var) {
        this.f3887d = c0269m;
        this.f3888e = g2;
        this.f = f0Var;
    }
}
