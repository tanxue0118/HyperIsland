package p033n;

import C.C0005c0;
import C.C0006d;
import C.C0029o0;
import C.G;
import E0.n;
import O.o;
import U.c;
import U.f;
import V.AbstractC0106m;
import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import p000a.a;
import p010d0.r;
import p010d0.y;
import p025j1.l;
import p028k1.w;
import p035n1.d;
import p038p.o0;
import p038p.q0;

/* JADX INFO: renamed from: n.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0269m implements h0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f4009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final G f4010e;
    public final C0029o0 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4011g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4012h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f4013i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public r f4014j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final o f4015k;

    public C0269m(Context context, f0 f0Var) {
        G g2 = new G(context, AbstractC0106m.z(f0Var.f3985a));
        this.f4010e = g2;
        l lVar = l.f3281a;
        this.f = C0006d.E(lVar, C0005c0.f);
        this.f4011g = true;
        this.f4013i = 0L;
        this.f4015k = y.a(O.l.f1545a, lVar, new C0268l(this, null)).d(Build.VERSION.SDK_INT >= 31 ? new F(this, g2) : new F(this, g2, f0Var));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x0135  */
    /* JADX WARN: Code duplicated, block: B:64:0x013a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0142  */
    /* JADX WARN: Code duplicated, block: B:67:0x0146  */
    /* JADX WARN: Code duplicated, block: B:69:0x0149 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:71:0x014d  */
    @Override // p033n.h0
    public final long a(long j2, int i2, G g2) {
        float fH;
        float fJ;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        if (f.e(this.f4013i)) {
            g2.getClass();
            q0 q0Var = (q0) g2.f;
            return new c(q0.a(q0Var, q0Var.f4385h, j2, q0Var.f4384g)).f1681a;
        }
        boolean z6 = this.f4012h;
        boolean z7 = true;
        G g3 = this.f4010e;
        if (!z6) {
            if (G.g(g3.f)) {
                i(0L);
            }
            if (G.g(g3.f3894g)) {
                j(0L);
            }
            if (G.g(g3.f3892d)) {
                k(0L);
            }
            if (G.g(g3.f3893e)) {
                h(0L);
            }
            this.f4012h = true;
        }
        if (c.e(j2) == 0.0f) {
            fH = 0.0f;
        } else if (G.g(g3.f3892d)) {
            fH = k(j2);
            if (!G.g(g3.f3892d)) {
                g3.e().onRelease();
            }
        } else if (G.g(g3.f3893e)) {
            fH = h(j2);
            if (!G.g(g3.f3893e)) {
                g3.b().onRelease();
            }
        } else {
            fH = 0.0f;
        }
        if (c.d(j2) == 0.0f) {
            fJ = 0.0f;
        } else if (G.g(g3.f)) {
            fJ = i(j2);
            if (!G.g(g3.f)) {
                g3.c().onRelease();
            }
        } else if (G.g(g3.f3894g)) {
            fJ = j(j2);
            if (!G.g(g3.f3894g)) {
                g3.d().onRelease();
            }
        } else {
            fJ = 0.0f;
        }
        long jB = a.b(fJ, fH);
        if (!c.b(jB, 0L)) {
            g();
        }
        long jG = c.g(j2, jB);
        g2.getClass();
        q0 q0Var2 = (q0) g2.f;
        long j3 = new c(q0.a(q0Var2, q0Var2.f4385h, jG, q0Var2.f4384g)).f1681a;
        long jG2 = c.g(jG, j3);
        if (i2 != 1) {
            z2 = false;
        } else {
            if (c.d(jG2) > 0.5f) {
                i(jG2);
            } else {
                if (c.d(jG2) < -0.5f) {
                    j(jG2);
                } else {
                    z4 = false;
                }
                if (c.e(jG2) > 0.5f) {
                    k(jG2);
                } else {
                    if (c.e(jG2) < -0.5f) {
                        h(jG2);
                    } else {
                        z5 = false;
                    }
                    if (!z4 || z5) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                z5 = true;
                if (z4) {
                }
                z2 = true;
            }
            z4 = true;
            if (c.e(jG2) > 0.5f) {
                k(jG2);
            } else {
                if (c.e(jG2) < -0.5f) {
                    h(jG2);
                } else {
                    z5 = false;
                }
                if (z4) {
                }
                z2 = true;
            }
            z5 = true;
            if (z4) {
            }
            z2 = true;
        }
        if (!G.f(g3.f) || c.d(j2) >= 0.0f) {
            z3 = false;
        } else {
            EdgeEffect edgeEffectC = g3.c();
            float fD = c.d(j2);
            if (edgeEffectC instanceof P) {
                P p2 = (P) edgeEffectC;
                float f = p2.f3917b + fD;
                p2.f3917b = f;
                if (Math.abs(f) > p2.f3916a) {
                    p2.onRelease();
                }
            } else {
                edgeEffectC.onRelease();
            }
            z3 = !G.f(g3.f);
        }
        if (G.f(g3.f3894g) && c.d(j2) > 0.0f) {
            EdgeEffect edgeEffectD = g3.d();
            float fD2 = c.d(j2);
            if (edgeEffectD instanceof P) {
                P p3 = (P) edgeEffectD;
                float f2 = p3.f3917b + fD2;
                p3.f3917b = f2;
                if (Math.abs(f2) > p3.f3916a) {
                    p3.onRelease();
                }
            } else {
                edgeEffectD.onRelease();
            }
            z3 = z3 || !G.f(g3.f3894g);
        }
        if (G.f(g3.f3892d) && c.e(j2) < 0.0f) {
            EdgeEffect edgeEffectE = g3.e();
            float fE = c.e(j2);
            if (edgeEffectE instanceof P) {
                P p4 = (P) edgeEffectE;
                float f3 = p4.f3917b + fE;
                p4.f3917b = f3;
                if (Math.abs(f3) > p4.f3916a) {
                    p4.onRelease();
                }
            } else {
                edgeEffectE.onRelease();
            }
            z3 = z3 || !G.f(g3.f3892d);
        }
        if (G.f(g3.f3893e) && c.e(j2) > 0.0f) {
            EdgeEffect edgeEffectB = g3.b();
            float fE2 = c.e(j2);
            if (edgeEffectB instanceof P) {
                P p5 = (P) edgeEffectB;
                float f4 = p5.f3917b + fE2;
                p5.f3917b = f4;
                if (Math.abs(f4) > p5.f3916a) {
                    p5.onRelease();
                }
            } else {
                edgeEffectB.onRelease();
            }
            z3 = z3 || !G.f(g3.f3893e);
        }
        if (!z3 && !z2) {
            z7 = false;
        }
        if (z7) {
            g();
        }
        return c.h(jB, j3);
    }

    public final void b() {
        boolean zIsFinished;
        G g2 = this.f4010e;
        EdgeEffect edgeEffect = g2.f3892d;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = edgeEffect.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = g2.f3893e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished = edgeEffect2.isFinished() || zIsFinished;
        }
        EdgeEffect edgeEffect3 = g2.f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished = edgeEffect3.isFinished() || zIsFinished;
        }
        EdgeEffect edgeEffect4 = g2.f3894g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished = edgeEffect4.isFinished() || zIsFinished;
        }
        if (zIsFinished) {
            g();
        }
    }

    public final long c() {
        c cVar = this.f4009d;
        long jT = cVar != null ? cVar.f1681a : a.t(this.f4013i);
        return a.b(c.d(jT) / f.d(this.f4013i), c.e(jT) / f.b(this.f4013i));
    }

    @Override // p033n.h0
    public final o d() {
        return this.f4015k;
    }

    @Override // p033n.h0
    public final boolean e() {
        G g2 = this.f4010e;
        EdgeEffect edgeEffect = g2.f3892d;
        C0270n c0270n = C0270n.f4017a;
        if (edgeEffect != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? c0270n.b(edgeEffect) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect2 = g2.f3893e;
        if (edgeEffect2 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? c0270n.b(edgeEffect2) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect3 = g2.f;
        if (edgeEffect3 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? c0270n.b(edgeEffect3) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect4 = g2.f3894g;
        if (edgeEffect4 != null) {
            return (Build.VERSION.SDK_INT >= 31 ? c0270n.b(edgeEffect4) : 0.0f) != 0.0f;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:102:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:111:0x0216  */
    /* JADX WARN: Code duplicated, block: B:77:0x017e  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:83:0x019c  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ca  */
    @Override // p033n.h0
    public final Object f(long j2, o0 o0Var, d dVar) throws Throwable {
        C0266j c0266j;
        float fB;
        float fC;
        long jD;
        long jD2;
        float fB2;
        G g2;
        EdgeEffect edgeEffectD;
        int i2;
        EdgeEffect edgeEffectB;
        int i3;
        EdgeEffect edgeEffectE;
        int iN;
        EdgeEffect edgeEffectC;
        int iN2;
        C0269m c0269m = this;
        if (dVar instanceof C0266j) {
            c0266j = (C0266j) dVar;
            int i4 = c0266j.f3998k;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0266j.f3998k = i4 - Integer.MIN_VALUE;
            } else {
                c0266j = new C0266j(c0269m, (p1.c) dVar);
            }
        } else {
            c0266j = new C0266j(c0269m, (p1.c) dVar);
        }
        Object objK = c0266j.f3996i;
        o1.a aVar = o1.a.f4158d;
        int i5 = c0266j.f3998k;
        l lVar = l.f3281a;
        if (i5 != 0) {
            if (i5 == 1) {
                a.V(objK);
            }
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j3 = c0266j.f3995h;
            C0269m c0269m2 = c0266j.f3994g;
            a.V(objK);
            c0269m = c0269m2;
            jD = j3;
            jD2 = n.d(jD, ((n) objK).f739a);
            c0269m.f4012h = false;
            fB2 = n.b(jD2);
            g2 = c0269m.f4010e;
            if (fB2 > 0.0f) {
                edgeEffectC = g2.c();
                iN2 = w.N(n.b(jD2));
                if (Build.VERSION.SDK_INT < 31 || edgeEffectC.isFinished()) {
                    edgeEffectC.onAbsorb(iN2);
                }
            } else if (n.b(jD2) < 0.0f) {
                edgeEffectD = g2.d();
                i2 = -w.N(n.b(jD2));
                if (Build.VERSION.SDK_INT < 31 || edgeEffectD.isFinished()) {
                    edgeEffectD.onAbsorb(i2);
                }
            }
            if (n.c(jD2) > 0.0f) {
                edgeEffectE = g2.e();
                iN = w.N(n.c(jD2));
                if (Build.VERSION.SDK_INT < 31 || edgeEffectE.isFinished()) {
                    edgeEffectE.onAbsorb(iN);
                }
            } else if (n.c(jD2) < 0.0f) {
                edgeEffectB = g2.b();
                i3 = -w.N(n.c(jD2));
                if (Build.VERSION.SDK_INT < 31 || edgeEffectB.isFinished()) {
                    edgeEffectB.onAbsorb(i3);
                }
            }
            if (jD2 != 0) {
                c0269m.g();
            }
            c0269m.b();
            return lVar;
        }
        a.V(objK);
        if (f.e(c0269m.f4013i)) {
            c0266j.f3998k = 1;
            o0Var.getClass();
            o0 o0Var2 = new o0(o0Var.f4372k, c0266j);
            o0Var2.f4371j = j2;
            return o0Var2.k(lVar) == aVar ? aVar : lVar;
        }
        float fB3 = n.b(j2);
        G g3 = c0269m.f4010e;
        if (fB3 > 0.0f && G.g(g3.f)) {
            EdgeEffect edgeEffectC2 = g3.c();
            int iN3 = w.N(n.b(j2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectC2.isFinished()) {
                edgeEffectC2.onAbsorb(iN3);
            }
            fB = n.b(j2);
        } else if (n.b(j2) >= 0.0f || !G.g(g3.f3894g)) {
            fB = 0.0f;
        } else {
            EdgeEffect edgeEffectD2 = g3.d();
            int i6 = -w.N(n.b(j2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectD2.isFinished()) {
                edgeEffectD2.onAbsorb(i6);
            }
            fB = n.b(j2);
        }
        if (n.c(j2) > 0.0f && G.g(g3.f3892d)) {
            EdgeEffect edgeEffectE2 = g3.e();
            int iN4 = w.N(n.c(j2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectE2.isFinished()) {
                edgeEffectE2.onAbsorb(iN4);
            }
            fC = n.c(j2);
        } else if (n.c(j2) >= 0.0f || !G.g(g3.f3893e)) {
            fC = 0.0f;
        } else {
            EdgeEffect edgeEffectB2 = g3.b();
            int i7 = -w.N(n.c(j2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectB2.isFinished()) {
                edgeEffectB2.onAbsorb(i7);
            }
            fC = n.c(j2);
        }
        long jF = p004b0.c.f(fB, fC);
        if (jF != 0) {
            g();
        }
        jD = n.d(j2, jF);
        c0266j.f3994g = c0269m;
        c0266j.f3995h = jD;
        c0266j.f3998k = 2;
        o0Var.getClass();
        o0 o0Var3 = new o0(o0Var.f4372k, c0266j);
        o0Var3.f4371j = jD;
        objK = o0Var3.k(lVar);
        if (objK == aVar) {
            return aVar;
        }
        jD2 = n.d(jD, ((n) objK).f739a);
        c0269m.f4012h = false;
        fB2 = n.b(jD2);
        g2 = c0269m.f4010e;
        if (fB2 > 0.0f) {
            edgeEffectC = g2.c();
            iN2 = w.N(n.b(jD2));
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffectC.onAbsorb(iN2);
            } else {
                edgeEffectC.onAbsorb(iN2);
            }
        } else if (n.b(jD2) < 0.0f) {
            edgeEffectD = g2.d();
            i2 = -w.N(n.b(jD2));
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffectD.onAbsorb(i2);
            } else {
                edgeEffectD.onAbsorb(i2);
            }
        }
        if (n.c(jD2) > 0.0f) {
            edgeEffectE = g2.e();
            iN = w.N(n.c(jD2));
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffectE.onAbsorb(iN);
            } else {
                edgeEffectE.onAbsorb(iN);
            }
        } else if (n.c(jD2) < 0.0f) {
            edgeEffectB = g2.b();
            i3 = -w.N(n.c(jD2));
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffectB.onAbsorb(i3);
            } else {
                edgeEffectB.onAbsorb(i3);
            }
        }
        if (jD2 != 0) {
            c0269m.g();
        }
        c0269m.b();
        return lVar;
    }

    public final void g() {
        if (this.f4011g) {
            this.f.setValue(l.f3281a);
        }
    }

    public final float h(long j2) {
        float fD = c.d(c());
        float fE = c.e(j2) / f.b(this.f4013i);
        EdgeEffect edgeEffectB = this.f4010e.b();
        float fC = -fE;
        float f = 1 - fD;
        int i2 = Build.VERSION.SDK_INT;
        C0270n c0270n = C0270n.f4017a;
        if (i2 >= 31) {
            fC = c0270n.c(edgeEffectB, fC, f);
        } else {
            edgeEffectB.onPull(fC, f);
        }
        return (i2 >= 31 ? c0270n.b(edgeEffectB) : 0.0f) == 0.0f ? f.b(this.f4013i) * (-fC) : c.e(j2);
    }

    public final float i(long j2) {
        float fE = c.e(c());
        float fD = c.d(j2) / f.d(this.f4013i);
        EdgeEffect edgeEffectC = this.f4010e.c();
        float f = 1 - fE;
        int i2 = Build.VERSION.SDK_INT;
        C0270n c0270n = C0270n.f4017a;
        if (i2 >= 31) {
            fD = c0270n.c(edgeEffectC, fD, f);
        } else {
            edgeEffectC.onPull(fD, f);
        }
        return (i2 >= 31 ? c0270n.b(edgeEffectC) : 0.0f) == 0.0f ? f.d(this.f4013i) * fD : c.d(j2);
    }

    public final float j(long j2) {
        float fE = c.e(c());
        float fD = c.d(j2) / f.d(this.f4013i);
        EdgeEffect edgeEffectD = this.f4010e.d();
        float fC = -fD;
        int i2 = Build.VERSION.SDK_INT;
        C0270n c0270n = C0270n.f4017a;
        if (i2 >= 31) {
            fC = c0270n.c(edgeEffectD, fC, fE);
        } else {
            edgeEffectD.onPull(fC, fE);
        }
        return (i2 >= 31 ? c0270n.b(edgeEffectD) : 0.0f) == 0.0f ? f.d(this.f4013i) * (-fC) : c.d(j2);
    }

    public final float k(long j2) {
        float fD = c.d(c());
        float fE = c.e(j2) / f.b(this.f4013i);
        EdgeEffect edgeEffectE = this.f4010e.e();
        int i2 = Build.VERSION.SDK_INT;
        C0270n c0270n = C0270n.f4017a;
        if (i2 >= 31) {
            fE = c0270n.c(edgeEffectE, fE, fD);
        } else {
            edgeEffectE.onPull(fE, fD);
        }
        return (i2 >= 31 ? c0270n.b(edgeEffectE) : 0.0f) == 0.0f ? f.b(this.f4013i) * fE : c.e(j2);
    }

    public final void l(long j2) {
        boolean zA = f.a(this.f4013i, 0L);
        boolean zA2 = f.a(j2, this.f4013i);
        this.f4013i = j2;
        if (!zA2) {
            long jB = w.b(w.N(f.d(j2)), w.N(f.b(j2)));
            G g2 = this.f4010e;
            g2.f3891c = jB;
            EdgeEffect edgeEffect = g2.f3892d;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (jB >> 32), (int) (jB & 4294967295L));
            }
            EdgeEffect edgeEffect2 = g2.f3893e;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (jB >> 32), (int) (jB & 4294967295L));
            }
            EdgeEffect edgeEffect3 = g2.f;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (jB & 4294967295L), (int) (jB >> 32));
            }
            EdgeEffect edgeEffect4 = g2.f3894g;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (jB & 4294967295L), (int) (jB >> 32));
            }
            EdgeEffect edgeEffect5 = g2.f3895h;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (jB >> 32), (int) (jB & 4294967295L));
            }
            EdgeEffect edgeEffect6 = g2.f3896i;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (jB >> 32), (int) (jB & 4294967295L));
            }
            EdgeEffect edgeEffect7 = g2.f3897j;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (jB & 4294967295L), (int) (jB >> 32));
            }
            EdgeEffect edgeEffect8 = g2.f3898k;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (jB & 4294967295L), (int) (jB >> 32));
            }
        }
        if (zA || zA2) {
            return;
        }
        g();
        b();
    }
}
