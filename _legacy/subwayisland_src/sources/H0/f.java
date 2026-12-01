package H0;

import F1.AbstractC0077y;
import F1.C0068o;
import F1.V;
import V.AbstractC0096c;
import android.graphics.Canvas;
import android.view.DragEvent;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import p018h0.u;
import p018h0.v;
import p024j0.C0190z;
import p024j0.m0;
import p024j0.n0;
import p027k0.C0234w;
import p027k0.ViewOnDragListenerC0220o0;
import p038p.C0297k;
import p038p.q0;
import p042r.x;
import p042r.y;
import p042r.z;
import p054x.C0340l;
import p054x.C0342n;
import p054x.C0344p;

/* JADX INFO: loaded from: classes.dex */
public final class f extends w1.j implements v1.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f924e;
    public final /* synthetic */ Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f925g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f926h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(t tVar, C0190z c0190z, t tVar2) {
        super(1);
        this.f924e = 0;
        this.f = tVar;
        this.f926h = c0190z;
        this.f925g = tVar2;
    }

    /* JADX WARN: Type inference failed for: r7v14, types: [v1.c, w1.j] */
    @Override // v1.c
    public final Object j(Object obj) throws IllegalAccessException, InvocationTargetException {
        boolean zBooleanValue;
        switch (this.f924e) {
            case 0:
                V.o oVarF = ((X.d) obj).x().f();
                t tVar = (t) this.f;
                if (tVar.getView().getVisibility() != 8) {
                    tVar.f957x = true;
                    C0234w c0234w = ((C0190z) this.f926h).f3257l;
                    if (c0234w == null) {
                        c0234w = null;
                    }
                    if (c0234w != null) {
                        Canvas canvasA = AbstractC0096c.a(oVarF);
                        c0234w.getAndroidViewsHandler$ui_release().getClass();
                        ((t) this.f925g).draw(canvasA);
                    }
                    tVar.f957x = false;
                }
                return p025j1.l.f3281a;
            case 1:
                C0068o c0068oA = K1.a.a((v1.c) this.f, this.f925g, null);
                if (c0068oA != null) {
                    AbstractC0077y.j(c0068oA, (p035n1.i) this.f926h);
                }
                return p025j1.l.f3281a;
            case 2:
                n0 n0Var = (n0) obj;
                R.e eVar = (R.e) n0Var;
                if (((ViewOnDragListenerC0220o0) ((C0234w) p000a.a.M((R.e) this.f925g)).getDragAndDropManager()).f3567b.contains(eVar)) {
                    DragEvent dragEvent = (DragEvent) ((A0.i) this.f926h).f33e;
                    if (p004b0.c.h(eVar, p000a.a.b(dragEvent.getX(), dragEvent.getY()))) {
                        ((w1.t) this.f).f5165d = n0Var;
                        return m0.f;
                    }
                }
                return m0.f3213d;
            case 3:
                T.s sVar = (T.s) obj;
                if (w1.i.a(sVar, (T.s) this.f)) {
                    zBooleanValue = false;
                } else {
                    if (w1.i.a(sVar, ((androidx.compose.ui.focus.b) this.f925g).f2168d)) {
                        throw new IllegalStateException("Focus search landed at the root.");
                    }
                    zBooleanValue = ((Boolean) ((w1.j) this.f926h).j(sVar)).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            case 4:
                float fFloatValue = ((Number) obj).floatValue();
                C0297k c0297k = (C0297k) this.f;
                float f = c0297k.f4331s ? 1.0f : -1.0f;
                q0 q0Var = c0297k.f4330r;
                long jD = q0Var.d(q0Var.g(f * fFloatValue));
                q0 q0Var2 = ((p038p.n0) this.f926h).f4367a;
                float f2 = q0Var.f(q0Var.d(q0.a(q0Var2, q0Var2.f4385h, jD, 1))) * f;
                if (Math.abs(f2) < Math.abs(fFloatValue)) {
                    V v2 = (V) this.f925g;
                    CancellationException cancellationException = new CancellationException("Scroll animation cancelled because scroll was not consumed (" + f2 + " < " + fFloatValue + ')');
                    cancellationException.initCause(null);
                    v2.a(cancellationException);
                }
                return p025j1.l.f3281a;
            case 5:
                u uVar = (u) obj;
                x xVar = (x) this.f;
                boolean z2 = xVar.f4671u;
                p018h0.p pVar = (p018h0.p) this.f926h;
                v vVar = (v) this.f925g;
                if (z2) {
                    u.f(uVar, vVar, pVar.l(xVar.f4667q), pVar.l(xVar.f4668r));
                } else {
                    u.d(uVar, vVar, pVar.l(xVar.f4667q), pVar.l(xVar.f4668r));
                }
                return p025j1.l.f3281a;
            case 6:
                u uVar2 = (u) obj;
                z zVar = (z) this.f926h;
                y yVar = zVar.f4676q;
                p018h0.p pVar2 = (p018h0.p) this.f925g;
                u.d(uVar2, (v) this.f, pVar2.l(pVar2.getLayoutDirection() == E0.j.f732d ? yVar.f4672a : yVar.f4674c), pVar2.l(zVar.f4676q.f4673b));
                return p025j1.l.f3281a;
            default:
                C0342n c0342n = (C0342n) obj;
                int length = c0342n.f.f4712a.f4703a.f4747a.length();
                p023j.v vVar2 = (p023j.v) this.f925g;
                ((C0340l) this.f).getClass();
                C0340l.n(vVar2, (C0344p) this.f926h, c0342n, 0, length);
                return p025j1.l.f3281a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public f(T.s sVar, androidx.compose.ui.focus.b bVar, v1.c cVar) {
        super(1);
        this.f924e = 3;
        this.f = sVar;
        this.f925g = bVar;
        this.f926h = (w1.j) cVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(Object obj, Object obj2, Object obj3, int i2) {
        super(1);
        this.f924e = i2;
        this.f = obj;
        this.f925g = obj2;
        this.f926h = obj3;
    }
}
