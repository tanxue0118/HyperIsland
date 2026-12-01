package p027k0;

import U.a;
import U.c;
import U.d;
import U.e;
import U.f;
import V.A;
import V.AbstractC0106m;
import V.B;
import V.C;
import V.C0101h;
import V.D;
import V.o;
import V.z;
import android.graphics.Outline;
import android.graphics.Path;
import p028k1.w;
import w1.i;

/* JADX INFO: renamed from: k0.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0237x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Outline f3685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C f3686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0101h f3687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public D f3688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3689e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public D f3690g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f3691h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3692i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f3693j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f3694k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3695l;

    public C0237x0() {
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.f3685a = outline;
        this.f3693j = 0L;
        this.f3694k = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b5  */
    public final void a(o oVar) {
        d();
        D d2 = this.f3688d;
        if (d2 != null) {
            oVar.f(d2, 1);
            return;
        }
        float f = this.f3692i;
        if (f <= 0.0f) {
            oVar.n(c.d(this.f3693j), c.e(this.f3693j), c.d(this.f3693j) + f.d(this.f3694k), c.e(this.f3693j) + f.b(this.f3694k), 1);
            return;
        }
        D dG = this.f3690g;
        e eVar = this.f3691h;
        if (dG != null) {
            long j2 = this.f3693j;
            long j3 = this.f3694k;
            if (eVar == null || !w.D(eVar)) {
                float fD = c.d(this.f3693j);
                float fE = c.e(this.f3693j);
                float fD2 = f.d(this.f3694k) + c.d(this.f3693j);
                float fB = f.b(this.f3694k) + c.e(this.f3693j);
                float f2 = this.f3692i;
                long jC = p004b0.c.c(f2, f2);
                long jC2 = p004b0.c.c(a.b(jC), a.c(jC));
                e eVar2 = new e(fD, fE, fD2, fB, jC2, jC2, jC2, jC2);
                if (dG == null) {
                    dG = AbstractC0106m.g();
                } else {
                    ((C0101h) dG).e();
                }
                D.b(dG, eVar2);
                this.f3691h = eVar2;
                this.f3690g = dG;
            } else {
                if (eVar.f1687a == c.d(j2)) {
                    if (eVar.f1688b == c.e(j2)) {
                        if (eVar.f1689c == f.d(j3) + c.d(j2)) {
                            if (eVar.f1690d != f.b(j3) + c.e(j2) || a.b(eVar.f1691e) != f) {
                                float fD3 = c.d(this.f3693j);
                                float fE2 = c.e(this.f3693j);
                                float fD4 = f.d(this.f3694k) + c.d(this.f3693j);
                                float fB2 = f.b(this.f3694k) + c.e(this.f3693j);
                                float f3 = this.f3692i;
                                long jC3 = p004b0.c.c(f3, f3);
                                long jC4 = p004b0.c.c(a.b(jC3), a.c(jC3));
                                e eVar3 = new e(fD3, fE2, fD4, fB2, jC4, jC4, jC4, jC4);
                                if (dG == null) {
                                    dG = AbstractC0106m.g();
                                } else {
                                    ((C0101h) dG).e();
                                }
                                D.b(dG, eVar3);
                                this.f3691h = eVar3;
                                this.f3690g = dG;
                            }
                        } else {
                            float fD5 = c.d(this.f3693j);
                            float fE3 = c.e(this.f3693j);
                            float fD6 = f.d(this.f3694k) + c.d(this.f3693j);
                            float fB3 = f.b(this.f3694k) + c.e(this.f3693j);
                            float f4 = this.f3692i;
                            long jC5 = p004b0.c.c(f4, f4);
                            long jC6 = p004b0.c.c(a.b(jC5), a.c(jC5));
                            e eVar4 = new e(fD5, fE3, fD6, fB3, jC6, jC6, jC6, jC6);
                            if (dG == null) {
                                dG = AbstractC0106m.g();
                            } else {
                                ((C0101h) dG).e();
                            }
                            D.b(dG, eVar4);
                            this.f3691h = eVar4;
                            this.f3690g = dG;
                        }
                    } else {
                        float fD7 = c.d(this.f3693j);
                        float fE4 = c.e(this.f3693j);
                        float fD8 = f.d(this.f3694k) + c.d(this.f3693j);
                        float fB4 = f.b(this.f3694k) + c.e(this.f3693j);
                        float f5 = this.f3692i;
                        long jC7 = p004b0.c.c(f5, f5);
                        long jC8 = p004b0.c.c(a.b(jC7), a.c(jC7));
                        e eVar5 = new e(fD7, fE4, fD8, fB4, jC8, jC8, jC8, jC8);
                        if (dG == null) {
                            dG = AbstractC0106m.g();
                        } else {
                            ((C0101h) dG).e();
                        }
                        D.b(dG, eVar5);
                        this.f3691h = eVar5;
                        this.f3690g = dG;
                    }
                } else {
                    float fD9 = c.d(this.f3693j);
                    float fE5 = c.e(this.f3693j);
                    float fD10 = f.d(this.f3694k) + c.d(this.f3693j);
                    float fB5 = f.b(this.f3694k) + c.e(this.f3693j);
                    float f6 = this.f3692i;
                    long jC9 = p004b0.c.c(f6, f6);
                    long jC10 = p004b0.c.c(a.b(jC9), a.c(jC9));
                    e eVar6 = new e(fD9, fE5, fD10, fB5, jC10, jC10, jC10, jC10);
                    if (dG == null) {
                        dG = AbstractC0106m.g();
                    } else {
                        ((C0101h) dG).e();
                    }
                    D.b(dG, eVar6);
                    this.f3691h = eVar6;
                    this.f3690g = dG;
                }
            }
        } else {
            float fD11 = c.d(this.f3693j);
            float fE6 = c.e(this.f3693j);
            float fD12 = f.d(this.f3694k) + c.d(this.f3693j);
            float fB6 = f.b(this.f3694k) + c.e(this.f3693j);
            float f7 = this.f3692i;
            long jC11 = p004b0.c.c(f7, f7);
            long jC12 = p004b0.c.c(a.b(jC11), a.c(jC11));
            e eVar7 = new e(fD11, fE6, fD12, fB6, jC12, jC12, jC12, jC12);
            if (dG == null) {
                dG = AbstractC0106m.g();
            } else {
                ((C0101h) dG).e();
            }
            D.b(dG, eVar7);
            this.f3691h = eVar7;
            this.f3690g = dG;
        }
        oVar.f(dG, 1);
    }

    public final Outline b() {
        d();
        if (this.f3695l) {
            return this.f3685a;
        }
        return null;
    }

    public final boolean c(C c2, float f, boolean z2, float f2, long j2) {
        this.f3685a.setAlpha(f);
        boolean zA = i.a(this.f3686b, c2);
        boolean z3 = !zA;
        if (!zA) {
            this.f3686b = c2;
            this.f3689e = true;
        }
        this.f3694k = j2;
        boolean z4 = c2 != null && (z2 || f2 > 0.0f);
        if (this.f3695l != z4) {
            this.f3695l = z4;
            this.f3689e = true;
        }
        return z3;
    }

    public final void d() {
        if (this.f3689e) {
            this.f3693j = 0L;
            this.f3692i = 0.0f;
            this.f3688d = null;
            this.f3689e = false;
            this.f = false;
            C c2 = this.f3686b;
            Outline outline = this.f3685a;
            if (c2 == null || !this.f3695l || f.d(this.f3694k) <= 0.0f || f.b(this.f3694k) <= 0.0f) {
                outline.setEmpty();
                return;
            }
            if (c2 instanceof A) {
                d dVar = ((A) c2).f1696a;
                float f = dVar.f1683a;
                float f2 = dVar.f1684b;
                this.f3693j = p000a.a.b(f, f2);
                this.f3694k = p000a.a.c(dVar.c(), dVar.b());
                outline.setRect(Math.round(f), Math.round(f2), Math.round(dVar.f1685c), Math.round(dVar.f1686d));
                return;
            }
            if (!(c2 instanceof B)) {
                if (c2 instanceof z) {
                    e(((z) c2).f1787a);
                    return;
                }
                return;
            }
            e eVar = ((B) c2).f1697a;
            float fB = a.b(eVar.f1691e);
            float f3 = eVar.f1687a;
            float f4 = eVar.f1688b;
            this.f3693j = p000a.a.b(f3, f4);
            this.f3694k = p000a.a.c(eVar.b(), eVar.a());
            if (w.D(eVar)) {
                this.f3685a.setRoundRect(Math.round(f3), Math.round(f4), Math.round(eVar.f1689c), Math.round(eVar.f1690d), fB);
                this.f3692i = fB;
                return;
            }
            C0101h c0101hG = this.f3687c;
            if (c0101hG == null) {
                c0101hG = AbstractC0106m.g();
                this.f3687c = c0101hG;
            }
            c0101hG.e();
            D.b(c0101hG, eVar);
            e(c0101hG);
        }
    }

    public final void e(D d2) {
        if (!(d2 instanceof C0101h)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = ((C0101h) d2).f1759a;
        Outline outline = this.f3685a;
        outline.setConvexPath(path);
        this.f = !outline.canClip();
        this.f3688d = d2;
    }
}
