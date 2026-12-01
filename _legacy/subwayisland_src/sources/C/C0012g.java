package C;

import F1.C0059f;
import V.C0101h;
import V.C0105l;
import android.content.Context;
import android.graphics.Typeface;
import android.view.Choreographer;
import androidx.lifecycle.EnumC0122o;
import com.subwayisland.XposedInit;
import java.util.concurrent.CancellationException;
import p024j0.C0190z;
import p027k0.AbstractC0214l0;
import p027k0.C0196c0;
import p027k0.C0213l;
import p027k0.e1;
import p027k0.f1;
import p038p.C0294h;
import p038p.C0303q;
import p038p.C0304s;
import p054x.C0344p;
import p054x.C0345q;

/* JADX INFO: renamed from: C.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0012g extends w1.j implements v1.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f459e;
    public final /* synthetic */ Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f460g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0012g(Object obj, int i2, Object obj2) {
        super(1);
        this.f459e = i2;
        this.f = obj;
        this.f460g = obj2;
    }

    private final Object a(Object obj) {
        C0196c0 c0196c0 = (C0196c0) this.f;
        H h2 = (H) this.f460g;
        synchronized (c0196c0.f3494h) {
            c0196c0.f3496j.remove(h2);
        }
        return p025j1.l.f3281a;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x006c  */
    @Override // v1.c
    public final Object j(Object obj) {
        Typeface typefaceC;
        switch (this.f459e) {
            case 0:
                C0014h c0014h = (C0014h) this.f;
                Object obj2 = c0014h.f462e;
                C0010f c0010f = (C0010f) this.f460g;
                synchronized (obj2) {
                    c0014h.f463g.remove(c0010f);
                    if (c0014h.f463g.isEmpty()) {
                        c0014h.f465i.set(0);
                    }
                    break;
                }
                return p025j1.l.f3281a;
            case 1:
                Y y2 = (Y) this.f;
                Object obj3 = y2.f431a;
                C0059f c0059f = (C0059f) this.f460g;
                synchronized (obj3) {
                    y2.f432b.remove(c0059f);
                }
                return p025j1.l.f3281a;
            case 2:
                Throwable th = (Throwable) obj;
                G0 g0 = (G0) this.f;
                Object obj4 = g0.f308b;
                Throwable th2 = (Throwable) this.f460g;
                synchronized (obj4) {
                    if (th2 == null) {
                        th2 = null;
                    } else if (th != null) {
                        try {
                            if (th instanceof CancellationException) {
                                th = null;
                            }
                            if (th != null) {
                                p004b0.c.m(th2, th);
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    g0.f310d = th2;
                    I1.G g2 = g0.f323r;
                    EnumC0048y0 enumC0048y0 = EnumC0048y0.f584d;
                    g2.getClass();
                    g2.h(null, enumC0048y0);
                }
                return p025j1.l.f3281a;
            case 3:
                ((C0045x) this.f).u(obj);
                p023j.D d2 = (p023j.D) this.f460g;
                if (d2 != null) {
                    d2.a(obj);
                }
                return p025j1.l.f3281a;
            case 4:
                ((G1.d) this.f).f.removeCallbacks((G1.c) this.f460g);
                return p025j1.l.f3281a;
            case 5:
                ((C0190z) this.f).P(((O.o) obj).d((O.o) this.f460g));
                return p025j1.l.f3281a;
            case 6:
                I0.x xVar = (I0.x) this.f;
                xVar.setPositionProvider((I0.z) this.f460g);
                xVar.l();
                return new I0.e();
            case 7:
                p018h0.u.h((p018h0.u) obj, (p018h0.v) this.f, ((C0105l) this.f460g).f1766q);
                return p025j1.l.f3281a;
            case XposedInit.$stable /* 8 */:
                p018h0.u.h((p018h0.u) obj, (p018h0.v) this.f, ((V.J) this.f460g).f1731G);
                return p025j1.l.f3281a;
            case 9:
                Context context = (Context) this.f;
                Context applicationContext = context.getApplicationContext();
                p027k0.V v2 = (p027k0.V) this.f460g;
                applicationContext.registerComponentCallbacks(v2);
                return new p027k0.U(context, v2, 0);
            case 10:
                Context context2 = (Context) this.f;
                Context applicationContext2 = context2.getApplicationContext();
                p027k0.W w2 = (p027k0.W) this.f460g;
                applicationContext2.registerComponentCallbacks(w2);
                return new p027k0.U(context2, w2, 1);
            case 11:
                return a(obj);
            case 12:
                ((Choreographer) ((C0033q0) this.f).f493e).removeFrameCallback((H) this.f460g);
                return p025j1.l.f3281a;
            case 13:
                C0213l c0213l = (C0213l) obj;
                f1 f1Var = (f1) this.f;
                if (!f1Var.f) {
                    androidx.lifecycle.v vVarA = c0213l.f3534a.a();
                    K.a aVar = (K.a) this.f460g;
                    f1Var.f3518h = aVar;
                    if (f1Var.f3517g == null) {
                        f1Var.f3517g = vVarA;
                        vVarA.a(f1Var);
                    } else if (vVarA.f2266c.compareTo(EnumC0122o.f) >= 0) {
                        K.a aVar2 = new K.a(-2000640158, new e1(f1Var, aVar, 1), true);
                        C0045x c0045x = f1Var.f3516e;
                        if (c0045x.f574u) {
                            C0006d.N("The composition is disposed");
                            throw null;
                        }
                        c0045x.f558d.a(c0045x, aVar2);
                    }
                }
                return p025j1.l.f3281a;
            case 14:
                p024j0.B b2 = (p024j0.B) obj;
                b2.b();
                X.d.y(b2, ((V.z) this.f).f1787a, (V.K) this.f460g, null, 60);
                return p025j1.l.f3281a;
            case 15:
                p024j0.B b3 = (p024j0.B) obj;
                b3.b();
                X.d.y(b3, (C0101h) this.f, (V.K) this.f460g, null, 60);
                return p025j1.l.f3281a;
            case 16:
                ((p040q.i) this.f).b((p040q.h) this.f460g);
                return p025j1.l.f3281a;
            case 17:
                ((p010d0.h) this.f).f2444a.l((C0294h) this.f460g);
                return p025j1.l.f3281a;
            case 18:
                p012e0.c cVar = (p012e0.c) this.f;
                p028k1.w.j(cVar, (p010d0.s) obj);
                Y0 y1 = AbstractC0214l0.f3551q;
                p038p.i0 i0Var = (p038p.i0) this.f460g;
                float fD = ((p027k0.I0) p028k1.w.u(i0Var, y1)).d();
                long jF = p004b0.c.f(fD, fD);
                if (E0.n.b(jF) <= 0.0f || E0.n.c(jF) <= 0.0f) {
                    p000a.a.T("maximumVelocity should be a positive value. You specified=" + ((Object) E0.n.f(jF)));
                    throw null;
                }
                float fB = E0.n.b(jF);
                p012e0.b bVar = cVar.f2519a;
                float fB2 = bVar.b(fB);
                float fC = E0.n.c(jF);
                p012e0.b bVar2 = cVar.f2520b;
                long jF2 = p004b0.c.f(fB2, bVar2.b(fC));
                p012e0.a[] aVarArr = bVar.f2515d;
                p028k1.k.f0(aVarArr, 0, aVarArr.length);
                bVar.f2516e = 0;
                p012e0.a[] aVarArr2 = bVar2.f2515d;
                p028k1.k.f0(aVarArr2, 0, aVarArr2.length);
                bVar2.f2516e = 0;
                cVar.f2521c = 0L;
                H1.b bVar3 = i0Var.f4320w;
                if (bVar3 != null) {
                    bVar3.x(new C0304s(p004b0.c.f(Float.isNaN(E0.n.b(jF2)) ? 0.0f : E0.n.b(jF2), Float.isNaN(E0.n.c(jF2)) ? 0.0f : E0.n.c(jF2))));
                }
                return p025j1.l.f3281a;
            case 19:
                long j2 = ((C0303q) obj).f4378a;
                long jA = ((p038p.q0) this.f460g).f4382d == p038p.M.f4234e ? U.c.a(j2, 1) : U.c.a(j2, 2);
                p038p.q0 q0Var = ((p038p.n0) this.f).f4367a;
                q0Var.f4384g = 1;
                p033n.h0 h0Var = q0Var.f4380b;
                if (h0Var == null || !(q0Var.f4379a.a() || q0Var.f4379a.d())) {
                    p038p.q0.a(q0Var, q0Var.f4385h, jA, 1);
                } else {
                    h0Var.a(jA, q0Var.f4384g, q0Var.f4387j);
                }
                return p025j1.l.f3281a;
            case 20:
                ((Number) obj).longValue();
                p038p.E0 e2 = (p038p.E0) this.f;
                float f = e2.f4201e;
                e2.f4201e = 0.0f;
                ((v1.c) this.f460g).j(Float.valueOf(f));
                return p025j1.l.f3281a;
            case 21:
                p010d0.s sVar = (p010d0.s) obj;
                long j3 = sVar.f2462c;
                p052w.j jVar = (p052w.j) this.f;
                p018h0.j jVar2 = (p018h0.j) jVar.f5096b.d();
                if (jVar2 == null) {
                    sVar.a();
                } else if (jVar2.F()) {
                    p054x.b0 b0Var = jVar.f5097c;
                    if (p054x.e0.a(b0Var, jVar.f5098d)) {
                        if (((p054x.d0) b0Var).b(jVar2, j3, jVar.f5095a, (C0345q) this.f460g, false)) {
                            jVar.f5095a = j3;
                        }
                        sVar.a();
                    }
                }
                return p025j1.l.f3281a;
            case 22:
                C0344p c0344p = (C0344p) obj;
                ((p054x.W) this.f).m(c0344p);
                ((v1.c) this.f460g).j(c0344p);
                return p025j1.l.f3281a;
            case 23:
                p036o.j jVar3 = (p036o.j) obj;
                p054x.W w3 = (p054x.W) this.f460g;
                boolean zH = w3.h();
                p050v.c cVar2 = new p050v.c(2);
                p036o.o oVar = (p036o.o) this.f;
                p036o.j.b(jVar3, cVar2, zH, new p054x.Z(oVar, w3, 0));
                p025j1.l lVar = p025j1.l.f3281a;
                p036o.j.b(jVar3, new p050v.c(4), !w3.f(), new p054x.Z(oVar, w3, 1));
                p028k1.m.Y(lVar, lVar);
                return lVar;
            case 24:
                p055x0.e eVar = (p055x0.e) this.f;
                eVar.f5363d.getClass();
                p055x0.s sVar2 = (p055x0.s) this.f460g;
                eVar.f5364e.getClass();
                p055x0.r rVar = sVar2.f5381a;
                boolean z2 = rVar == null ? true : rVar instanceof p055x0.b;
                p055x0.t tVar = null;
                int i2 = sVar2.f5383c;
                p055x0.l lVar2 = sVar2.f5382b;
                if (!z2) {
                    if (rVar instanceof p055x0.n) {
                        typefaceC = A0.n.c(((p055x0.n) rVar).f5375d, lVar2, i2);
                    }
                    if (tVar != null) {
                        return tVar;
                    }
                    throw new IllegalStateException("Could not load font");
                }
                typefaceC = A0.n.c(null, lVar2, i2);
                tVar = new p055x0.t(typefaceC, true);
                if (tVar != null) {
                    return tVar;
                }
                throw new IllegalStateException("Could not load font");
            default:
                p055x0.t tVar2 = (p055x0.t) obj;
                I1.i iVar = (I1.i) this.f;
                A0.n nVar = (A0.n) iVar.f1145e;
                p055x0.s sVar3 = (p055x0.s) this.f460g;
                synchronized (nVar) {
                    try {
                        if (tVar2.f5387e) {
                            ((V0.p) iVar.f).b(sVar3, tVar2);
                        } else {
                            ((V0.p) iVar.f).c(sVar3);
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                return p025j1.l.f3281a;
        }
    }
}
