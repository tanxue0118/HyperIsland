package p039p0;

import C.AbstractC0026n;
import C.C0006d;
import C.G;
import E0.h;
import F1.AbstractC0077y;
import F1.h0;
import F1.l0;
import K1.d;
import V.AbstractC0096c;
import V.AbstractC0106m;
import V.C0095b;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import java.lang.reflect.InvocationTargetException;
import java.util.function.Consumer;
import o1.a;
import p024j0.X;
import p028k1.w;
import p035n1.i;
import p041q0.l;
import p1.c;

/* JADX INFO: loaded from: classes.dex */
public final class f implements ScrollCaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f4472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f4473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f4474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f4475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f4476e;

    public f(l lVar, h hVar, d dVar, l lVar2) {
        this.f4472a = lVar;
        this.f4473b = hVar;
        this.f4474c = lVar2;
        this.f4475d = new d(dVar.f1308d.t(h.f4478d));
        this.f4476e = new j(hVar.f730d - hVar.f728b, new e(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:53:0x0134  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(f fVar, ScrollCaptureSession scrollCaptureSession, h hVar, c cVar) {
        c cVar2;
        int i2;
        int i3;
        f fVar2;
        ScrollCaptureSession scrollCaptureSessionC;
        int i4;
        int i5;
        int iS;
        int iS2;
        int i6;
        X xC;
        Canvas canvasLockHardwareCanvas;
        fVar.getClass();
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i7 = cVar2.f4464n;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                cVar2.f4464n = i7 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(fVar, cVar);
            }
        } else {
            cVar2 = new c(fVar, cVar);
        }
        Object obj = cVar2.f4462l;
        a aVar = a.f4158d;
        int i8 = cVar2.f4464n;
        if (i8 != 0) {
            if (i8 == 1) {
                int i9 = cVar2.f4461k;
                int i10 = cVar2.f4460j;
                hVar = cVar2.f4459i;
                ScrollCaptureSession scrollCaptureSessionC2 = Q.a.c(cVar2.f4458h);
                f fVar3 = cVar2.f4457g;
                p000a.a.V(obj);
                i3 = i9;
                i2 = i10;
                scrollCaptureSession = scrollCaptureSessionC2;
                fVar = fVar3;
            } else {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i5 = cVar2.f4461k;
                i4 = cVar2.f4460j;
                hVar = cVar2.f4459i;
                scrollCaptureSessionC = Q.a.c(cVar2.f4458h);
                fVar2 = cVar2.f4457g;
                p000a.a.V(obj);
            }
            j jVar = fVar2.f4476e;
            iS = p004b0.c.s(i4 - w.N(jVar.f4485c), 0, jVar.f4483a);
            j jVar2 = fVar2.f4476e;
            iS2 = p004b0.c.s(i5 - w.N(jVar2.f4485c), 0, jVar2.f4483a);
            i6 = hVar.f727a;
            if (iS == iS2) {
                return h.f726e;
            }
            xC = fVar2.f4472a.c();
            if (xC != null) {
                throw new IllegalStateException("Could not find coordinator for semantics node.");
            }
            canvasLockHardwareCanvas = scrollCaptureSessionC.getSurface().lockHardwareCanvas();
            try {
                canvasLockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
                Canvas canvas = AbstractC0096c.f1751a;
                C0095b c0095b = new C0095b();
                c0095b.f1748a = canvasLockHardwareCanvas;
                c0095b.p(-i6, -iS);
                xC.u0(c0095b, null);
                int iN = w.N(fVar2.f4476e.f4485c);
                return new h(i6, iS + iN, hVar.f729c, iS2 + iN);
            } finally {
                scrollCaptureSessionC.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
            }
        }
        p000a.a.V(obj);
        i2 = hVar.f728b;
        j jVar3 = fVar.f4476e;
        cVar2.f4457g = fVar;
        cVar2.f4458h = scrollCaptureSession;
        cVar2.f4459i = hVar;
        cVar2.f4460j = i2;
        i3 = hVar.f730d;
        cVar2.f4461k = i3;
        cVar2.f4464n = 1;
        if (i2 > i3) {
            jVar3.getClass();
            throw new IllegalArgumentException(("Expected min=" + i2 + " ≤ max=" + i3).toString());
        }
        int i11 = i3 - i2;
        int i12 = jVar3.f4483a;
        if (i11 > i12) {
            throw new IllegalArgumentException(AbstractC0026n.g("Expected range (", i11, ") to be ≤ viewportSize=", i12).toString());
        }
        float f = i2;
        float f2 = jVar3.f4485c;
        Object obj2 = p025j1.l.f3281a;
        if (f < f2 || i3 > i12 + f2) {
            Object objA = jVar3.a((f < f2 ? i2 : i3 - i12) - f2, cVar2);
            if (objA != aVar) {
                objA = obj2;
            }
            if (objA == aVar) {
                obj2 = objA;
            }
        }
        if (obj2 == aVar) {
            return aVar;
        }
        d dVar = d.f;
        cVar2.f4457g = fVar;
        cVar2.f4458h = scrollCaptureSession;
        cVar2.f4459i = hVar;
        cVar2.f4460j = i2;
        cVar2.f4461k = i3;
        cVar2.f4464n = 2;
        i iVar = cVar2.f4494e;
        w1.i.b(iVar);
        if (C0006d.A(iVar).p(dVar, cVar2) == aVar) {
            return aVar;
        }
        fVar2 = fVar;
        scrollCaptureSessionC = scrollCaptureSession;
        i4 = i2;
        i5 = i3;
        j jVar4 = fVar2.f4476e;
        iS = p004b0.c.s(i4 - w.N(jVar4.f4485c), 0, jVar4.f4483a);
        j jVar5 = fVar2.f4476e;
        iS2 = p004b0.c.s(i5 - w.N(jVar5.f4485c), 0, jVar5.f4483a);
        i6 = hVar.f727a;
        if (iS == iS2) {
            return h.f726e;
        }
        xC = fVar2.f4472a.c();
        if (xC != null) {
            throw new IllegalStateException("Could not find coordinator for semantics node.");
        }
        canvasLockHardwareCanvas = scrollCaptureSessionC.getSurface().lockHardwareCanvas();
        canvasLockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
        Canvas canvas2 = AbstractC0096c.f1751a;
        C0095b c0095b2 = new C0095b();
        c0095b2.f1748a = canvasLockHardwareCanvas;
        c0095b2.p(-i6, -iS);
        xC.u0(c0095b2, null);
        int iN2 = w.N(fVar2.f4476e.f4485c);
        return new h(i6, iS + iN2, hVar.f729c, iS2 + iN2);
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        AbstractC0077y.o(this.f4475d, h0.f821e, 0, new a(this, runnable, null), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        final l0 l0VarO = AbstractC0077y.o(this.f4475d, null, 0, new b(this, scrollCaptureSession, rect, consumer, null), 3);
        l0VarO.l(new G(28, cancellationSignal));
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: p0.g
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() throws IllegalAccessException, InvocationTargetException {
                l0VarO.a(null);
            }
        });
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(AbstractC0106m.x(this.f4473b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f4476e.f4485c = 0.0f;
        l lVar = this.f4474c;
        lVar.f4487a.setValue(Boolean.TRUE);
        runnable.run();
    }
}
