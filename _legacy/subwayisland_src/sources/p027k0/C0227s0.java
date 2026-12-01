package p027k0;

import C.C0;
import C.C0034r0;
import C.G;
import E0.b;
import E0.j;
import U.e;
import V.A;
import V.AbstractC0096c;
import V.AbstractC0106m;
import V.B;
import V.C;
import V.C0099f;
import V.C0101h;
import V.D;
import V.F;
import V.M;
import V.o;
import V.q;
import V.v;
import V.z;
import Y.c;
import Y.d;
import Y.g;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RenderNode;
import android.os.Build;
import p000a.a;
import p024j0.c0;
import p028k1.w;
import w1.i;

/* JADX INFO: renamed from: k0.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0227s0 implements c0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f3579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v f3580e;
    public final C0234w f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0 f3581g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0034r0 f3582h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3584j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float[] f3586l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3587m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3591q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public C f3593s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C0101h f3594t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public C0099f f3595u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f3596v;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f3583i = w.b(Integer.MAX_VALUE, Integer.MAX_VALUE);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float[] f3585k = AbstractC0106m.k();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public b f3588n = w.a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public j f3589o = j.f732d;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final X.b f3590p = new X.b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f3592r = M.f1744a;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final G f3597w = new G(17, this);

    public C0227s0(c cVar, v vVar, C0234w c0234w, C0 c2, C0034r0 c0034r0) {
        this.f3579d = cVar;
        this.f3580e = vVar;
        this.f = c0234w;
        this.f3581g = c2;
        this.f3582h = c0034r0;
    }

    @Override // p024j0.c0
    public final void a(U.b bVar, boolean z2) {
        if (!z2) {
            AbstractC0106m.s(k(), bVar);
            return;
        }
        float[] fArrK = k();
        float[] fArrK2 = this.f3586l;
        if (fArrK2 == null) {
            fArrK2 = AbstractC0106m.k();
            this.f3586l = fArrK2;
        }
        if (!P.k(fArrK, fArrK2)) {
            fArrK2 = null;
        }
        if (fArrK2 != null) {
            AbstractC0106m.s(fArrK2, bVar);
            return;
        }
        bVar.f1677a = 0.0f;
        bVar.f1678b = 0.0f;
        bVar.f1679c = 0.0f;
        bVar.f1680d = 0.0f;
    }

    @Override // p024j0.c0
    public final void b(C0 c2, C0034r0 c0034r0) {
        v vVar = this.f3580e;
        if (vVar == null) {
            throw new IllegalArgumentException("currently reuse is only supported when we manage the layer lifecycle");
        }
        if (!this.f3579d.f1963r) {
            throw new IllegalArgumentException("layer should have been released before reuse");
        }
        this.f3579d = vVar.e();
        this.f3584j = false;
        this.f3581g = c2;
        this.f3582h = c0034r0;
        this.f3592r = M.f1744a;
        this.f3596v = false;
        this.f3583i = w.b(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.f3593s = null;
        this.f3591q = 0;
    }

    @Override // p024j0.c0
    public final void c(o oVar, c cVar) {
        boolean z2;
        Canvas canvasA = AbstractC0096c.a(oVar);
        if (!canvasA.isHardwareAccelerated()) {
            c cVar2 = this.f3579d;
            long j2 = cVar2.f1964s;
            float f = (int) (j2 >> 32);
            float f2 = (int) (j2 & 4294967295L);
            long j3 = this.f3583i;
            float f3 = ((int) (j3 >> 32)) + f;
            float f4 = f2 + ((int) (j3 & 4294967295L));
            if (cVar2.f1947a.f1974g < 1.0f) {
                C0099f c0099fF = this.f3595u;
                if (c0099fF == null) {
                    c0099fF = AbstractC0106m.f();
                    this.f3595u = c0099fF;
                }
                c0099fF.c(this.f3579d.f1947a.f1974g);
                canvasA.saveLayer(f, f2, f3, f4, c0099fF.f1753a);
            } else {
                oVar.i();
            }
            oVar.p(f, f2);
            oVar.e(k());
            c cVar3 = this.f3579d;
            boolean z3 = cVar3.f1967v;
            if (z3 && z3) {
                C c2 = cVar3.c();
                if (c2 instanceof A) {
                    o.k(oVar, ((A) c2).f1696a);
                } else if (c2 instanceof B) {
                    C0101h c0101hG = this.f3594t;
                    if (c0101hG == null) {
                        c0101hG = AbstractC0106m.g();
                        this.f3594t = c0101hG;
                    }
                    c0101hG.e();
                    D.b(c0101hG, ((B) c2).f1697a);
                    oVar.f(c0101hG, 1);
                } else if (c2 instanceof z) {
                    oVar.f(((z) c2).f1787a, 1);
                }
            }
            C0 c3 = this.f3581g;
            if (c3 != null) {
                c3.g(oVar, null);
            }
            oVar.a();
            return;
        }
        h();
        this.f3596v = this.f3579d.f1947a.f1980m > 0.0f;
        X.b bVar = this.f3590p;
        A0.o oVar2 = bVar.f1931e;
        oVar2.o(oVar);
        oVar2.f41b = cVar;
        c cVar4 = this.f3579d;
        A0.o oVar3 = bVar.f1931e;
        o oVarF = oVar3.f();
        c cVar5 = (c) oVar3.f41b;
        if (cVar4.f1963r) {
            return;
        }
        cVar4.a();
        d dVar = cVar4.f1947a;
        RenderNode renderNode = dVar.f1971c;
        if (!renderNode.hasDisplayList()) {
            try {
                cVar4.d();
            } catch (Throwable unused) {
            }
        }
        boolean z4 = dVar.f1980m > 0.0f;
        if (z4) {
            oVarF.g();
        }
        Canvas canvasA2 = AbstractC0096c.a(oVarF);
        boolean zIsHardwareAccelerated = canvasA2.isHardwareAccelerated();
        if (zIsHardwareAccelerated) {
            canvasA2 = canvasA2;
        } else {
            canvasA2.save();
            long j4 = cVar4.f1964s;
            float f5 = (int) (j4 >> 32);
            float f6 = (int) (j4 & 4294967295L);
            long j5 = cVar4.f1965t;
            float f7 = ((int) (j5 >> 32)) + f5;
            float f8 = f6 + ((int) (4294967295L & j5));
            float f9 = dVar.f1974g;
            int i2 = dVar.f1975h;
            if (f9 < 1.0f || !AbstractC0106m.l(i2, 3) || a.o(dVar.f1990w, 1)) {
                C0099f c0099fF2 = cVar4.f1960o;
                if (c0099fF2 == null) {
                    c0099fF2 = AbstractC0106m.f();
                    cVar4.f1960o = c0099fF2;
                }
                c0099fF2.c(f9);
                c0099fF2.d(i2);
                c0099fF2.f(null);
                canvasA2.saveLayer(f5, f6, f7, f8, c0099fF2.f1753a);
            } else {
                canvasA2.save();
            }
            canvasA2.translate(f5, f6);
            Matrix matrix = dVar.f1973e;
            if (matrix == null) {
                matrix = new Matrix();
                dVar.f1973e = matrix;
            }
            renderNode.getMatrix(matrix);
            canvasA2.concat(matrix);
        }
        boolean z5 = !zIsHardwareAccelerated && cVar4.f1967v;
        if (z5) {
            oVarF.i();
            C c4 = cVar4.c();
            if (c4 instanceof A) {
                o.k(oVarF, c4.a());
            } else if (c4 instanceof B) {
                C0101h c0101hG2 = cVar4.f1958m;
                if (c0101hG2 != null) {
                    c0101hG2.f1759a.rewind();
                } else {
                    c0101hG2 = AbstractC0106m.g();
                    cVar4.f1958m = c0101hG2;
                }
                D.b(c0101hG2, ((B) c4).f1697a);
                oVarF.f(c0101hG2, 1);
            } else if (c4 instanceof z) {
                oVarF.f(((z) c4).f1787a, 1);
            }
        }
        if (cVar5 != null) {
            Y.a aVar = cVar5.f1962q;
            if (!aVar.f1941a) {
                throw new IllegalArgumentException("Only add dependencies during a tracking");
            }
            p023j.D d2 = (p023j.D) aVar.f1944d;
            if (d2 != null) {
                d2.a(cVar4);
            } else if (((c) aVar.f1942b) != null) {
                int i3 = p023j.G.f2945a;
                p023j.D d3 = new p023j.D();
                c cVar6 = (c) aVar.f1942b;
                i.b(cVar6);
                d3.a(cVar6);
                d3.a(cVar4);
                aVar.f1944d = d3;
                aVar.f1942b = null;
            } else {
                aVar.f1942b = cVar4;
            }
            p023j.D d4 = (p023j.D) aVar.f1945e;
            if (d4 != null) {
                z2 = !d4.j(cVar4);
            } else if (((c) aVar.f1943c) != cVar4) {
                z2 = true;
            } else {
                aVar.f1943c = null;
                z2 = false;
            }
            if (z2) {
                cVar4.f1961p++;
            }
        }
        AbstractC0096c.a(oVarF).drawRenderNode(renderNode);
        if (z5) {
            oVarF.a();
        }
        if (z4) {
            oVarF.m();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvasA2.restore();
    }

    @Override // p024j0.c0
    public final boolean d(long j2) {
        float fD = U.c.d(j2);
        float fE = U.c.e(j2);
        c cVar = this.f3579d;
        if (cVar.f1967v) {
            return P.m(cVar.c(), fD, fE, null, null);
        }
        return true;
    }

    @Override // p024j0.c0
    public final void e() {
        this.f3581g = null;
        this.f3582h = null;
        this.f3584j = true;
        boolean z2 = this.f3587m;
        C0234w c0234w = this.f;
        if (z2) {
            this.f3587m = false;
            c0234w.t(this, false);
        }
        v vVar = this.f3580e;
        if (vVar != null) {
            vVar.d(this.f3579d);
            c0234w.B(this);
        }
    }

    @Override // p024j0.c0
    public final long f(long j2, boolean z2) {
        if (!z2) {
            return AbstractC0106m.r(k(), j2);
        }
        float[] fArrK = k();
        float[] fArrK2 = this.f3586l;
        if (fArrK2 == null) {
            fArrK2 = AbstractC0106m.k();
            this.f3586l = fArrK2;
        }
        if (!P.k(fArrK, fArrK2)) {
            fArrK2 = null;
        }
        if (fArrK2 != null) {
            return AbstractC0106m.r(fArrK2, j2);
        }
        return 9187343241974906880L;
    }

    @Override // p024j0.c0
    public final void g(long j2) {
        c cVar = this.f3579d;
        if (cVar.f1964s != j2) {
            cVar.f1964s = j2;
            long j3 = cVar.f1965t;
            int i2 = (int) (j2 >> 32);
            int i3 = (int) (j2 & 4294967295L);
            d dVar = cVar.f1947a;
            RenderNode renderNode = dVar.f1971c;
            renderNode.setPosition(i2, i3, ((int) (j3 >> 32)) + i2, ((int) (4294967295L & j3)) + i3);
            dVar.f1972d = w.Q(j3);
        }
        g1.f3521a.a(this.f);
    }

    @Override // p024j0.c0
    public final void h() {
        if (this.f3587m) {
            if (this.f3592r != M.f1744a && !E0.i.a(this.f3579d.f1965t, this.f3583i)) {
                c cVar = this.f3579d;
                long jB = a.b(M.a(this.f3592r) * ((int) (this.f3583i >> 32)), M.b(this.f3592r) * ((int) (this.f3583i & 4294967295L)));
                if (!U.c.b(cVar.f1966u, jB)) {
                    cVar.f1966u = jB;
                    d dVar = cVar.f1947a;
                    boolean zC = a.C(jB);
                    RenderNode renderNode = dVar.f1971c;
                    if (zC) {
                        renderNode.resetPivot();
                    } else {
                        renderNode.setPivotX(U.c.d(jB));
                        renderNode.setPivotY(U.c.e(jB));
                    }
                }
            }
            c cVar2 = this.f3579d;
            b bVar = this.f3588n;
            j jVar = this.f3589o;
            long j2 = this.f3583i;
            if (!E0.i.a(cVar2.f1965t, j2)) {
                cVar2.f1965t = j2;
                long j3 = cVar2.f1964s;
                int i2 = (int) (j3 >> 32);
                int i3 = (int) (j3 & 4294967295L);
                d dVar2 = cVar2.f1947a;
                dVar2.f1971c.setPosition(i2, i3, ((int) (j2 >> 32)) + i2, ((int) (4294967295L & j2)) + i3);
                dVar2.f1972d = w.Q(j2);
                if (cVar2.f1954i == 9205357640488583168L) {
                    cVar2.f1952g = true;
                    cVar2.a();
                }
            }
            cVar2.f1948b = bVar;
            cVar2.f1949c = jVar;
            cVar2.f1950d = this.f3597w;
            cVar2.d();
            if (this.f3587m) {
                this.f3587m = false;
                this.f.t(this, false);
            }
        }
    }

    @Override // p024j0.c0
    public final void i(F f) {
        C0034r0 c0034r0;
        int i2;
        C0034r0 c0034r1;
        int i3 = f.f1699d | this.f3591q;
        this.f3589o = f.f1717w;
        this.f3588n = f.f1716v;
        int i4 = i3 & 4096;
        if (i4 != 0) {
            this.f3592r = f.f1711q;
        }
        if ((i3 & 1) != 0) {
            c cVar = this.f3579d;
            float f2 = f.f1700e;
            d dVar = cVar.f1947a;
            if (dVar.f1976i != f2) {
                dVar.f1976i = f2;
                dVar.f1971c.setScaleX(f2);
            }
        }
        if ((i3 & 2) != 0) {
            c cVar2 = this.f3579d;
            float f3 = f.f;
            d dVar2 = cVar2.f1947a;
            if (dVar2.f1977j != f3) {
                dVar2.f1977j = f3;
                dVar2.f1971c.setScaleY(f3);
            }
        }
        if ((i3 & 4) != 0) {
            c cVar3 = this.f3579d;
            float f4 = f.f1701g;
            d dVar3 = cVar3.f1947a;
            if (dVar3.f1974g != f4) {
                dVar3.f1974g = f4;
                dVar3.f1971c.setAlpha(f4);
            }
        }
        if ((i3 & 8) != 0) {
            c cVar4 = this.f3579d;
            float f5 = f.f1702h;
            d dVar4 = cVar4.f1947a;
            if (dVar4.f1978k != f5) {
                dVar4.f1978k = f5;
                dVar4.f1971c.setTranslationX(f5);
            }
        }
        if ((i3 & 16) != 0) {
            c cVar5 = this.f3579d;
            float f6 = f.f1703i;
            d dVar5 = cVar5.f1947a;
            if (dVar5.f1979l != f6) {
                dVar5.f1979l = f6;
                dVar5.f1971c.setTranslationY(f6);
            }
        }
        boolean z2 = true;
        if ((i3 & 32) != 0) {
            c cVar6 = this.f3579d;
            float f7 = f.f1704j;
            d dVar6 = cVar6.f1947a;
            if (dVar6.f1980m != f7) {
                dVar6.f1980m = f7;
                dVar6.f1971c.setElevation(f7);
                cVar6.f1952g = true;
                cVar6.a();
            }
            if (f.f1704j > 0.0f && !this.f3596v && (c0034r1 = this.f3582h) != null) {
                c0034r1.d();
            }
        }
        if ((i3 & 64) != 0) {
            c cVar7 = this.f3579d;
            long j2 = f.f1705k;
            d dVar7 = cVar7.f1947a;
            if (!q.c(j2, dVar7.f1981n)) {
                dVar7.f1981n = j2;
                dVar7.f1971c.setAmbientShadowColor(AbstractC0106m.z(j2));
            }
        }
        if ((i3 & 128) != 0) {
            c cVar8 = this.f3579d;
            long j3 = f.f1706l;
            d dVar8 = cVar8.f1947a;
            if (!q.c(j3, dVar8.f1982o)) {
                dVar8.f1982o = j3;
                dVar8.f1971c.setSpotShadowColor(AbstractC0106m.z(j3));
            }
        }
        if ((i3 & 1024) != 0) {
            c cVar9 = this.f3579d;
            float f8 = f.f1709o;
            d dVar9 = cVar9.f1947a;
            if (dVar9.f1985r != f8) {
                dVar9.f1985r = f8;
                dVar9.f1971c.setRotationZ(f8);
            }
        }
        if ((i3 & 256) != 0) {
            c cVar10 = this.f3579d;
            float f9 = f.f1707m;
            d dVar10 = cVar10.f1947a;
            if (dVar10.f1983p != f9) {
                dVar10.f1983p = f9;
                dVar10.f1971c.setRotationX(f9);
            }
        }
        if ((i3 & 512) != 0) {
            c cVar11 = this.f3579d;
            float f10 = f.f1708n;
            d dVar11 = cVar11.f1947a;
            if (dVar11.f1984q != f10) {
                dVar11.f1984q = f10;
                dVar11.f1971c.setRotationY(f10);
            }
        }
        if ((i3 & 2048) != 0) {
            c cVar12 = this.f3579d;
            float f11 = f.f1710p;
            d dVar12 = cVar12.f1947a;
            if (dVar12.f1986s != f11) {
                dVar12.f1986s = f11;
                dVar12.f1971c.setCameraDistance(f11);
            }
        }
        if (i4 != 0) {
            long j4 = this.f3592r;
            if (j4 == M.f1744a) {
                c cVar13 = this.f3579d;
                if (!U.c.b(cVar13.f1966u, 9205357640488583168L)) {
                    cVar13.f1966u = 9205357640488583168L;
                    d dVar13 = cVar13.f1947a;
                    boolean zC = a.C(9205357640488583168L);
                    RenderNode renderNode = dVar13.f1971c;
                    if (zC) {
                        renderNode.resetPivot();
                    } else {
                        renderNode.setPivotX(U.c.d(9205357640488583168L));
                        renderNode.setPivotY(U.c.e(9205357640488583168L));
                    }
                }
            } else {
                c cVar14 = this.f3579d;
                long jB = a.b(M.a(j4) * ((int) (this.f3583i >> 32)), M.b(this.f3592r) * ((int) (this.f3583i & 4294967295L)));
                if (!U.c.b(cVar14.f1966u, jB)) {
                    cVar14.f1966u = jB;
                    d dVar14 = cVar14.f1947a;
                    boolean zC2 = a.C(jB);
                    RenderNode renderNode2 = dVar14.f1971c;
                    if (zC2) {
                        renderNode2.resetPivot();
                    } else {
                        renderNode2.setPivotX(U.c.d(jB));
                        renderNode2.setPivotY(U.c.e(jB));
                    }
                }
            }
        }
        if ((i3 & 16384) != 0) {
            c cVar15 = this.f3579d;
            boolean z3 = f.f1713s;
            if (cVar15.f1967v != z3) {
                cVar15.f1967v = z3;
                cVar15.f1952g = true;
                cVar15.a();
            }
        }
        if ((131072 & i3) != 0) {
            d dVar15 = this.f3579d.f1947a;
            if (!i.a(null, null) && Build.VERSION.SDK_INT >= 31) {
                g.f1993a.a(dVar15.f1971c, null);
            }
        }
        if ((32768 & i3) != 0) {
            c cVar16 = this.f3579d;
            int i5 = f.f1714t;
            if (AbstractC0106m.m(i5, 0)) {
                i2 = 0;
            } else if (AbstractC0106m.m(i5, 1)) {
                i2 = 1;
            } else {
                i2 = 2;
                if (!AbstractC0106m.m(i5, 2)) {
                    throw new IllegalStateException("Not supported composition strategy");
                }
            }
            d dVar16 = cVar16.f1947a;
            if (!a.o(dVar16.f1990w, i2)) {
                dVar16.f1990w = i2;
                boolean zO = a.o(i2, 1);
                RenderNode renderNode3 = dVar16.f1971c;
                if (zO || !AbstractC0106m.l(dVar16.f1975h, 3)) {
                    d.b(renderNode3, 1);
                } else {
                    d.b(renderNode3, dVar16.f1990w);
                }
            }
        }
        if (i.a(this.f3593s, f.f1718x)) {
            z2 = false;
        } else {
            C c2 = f.f1718x;
            this.f3593s = c2;
            if (c2 != null) {
                c cVar17 = this.f3579d;
                if (c2 instanceof A) {
                    U.d dVar17 = ((A) c2).f1696a;
                    cVar17.e(a.b(dVar17.f1683a, dVar17.f1684b), a.c(dVar17.c(), dVar17.b()), 0.0f);
                } else if (c2 instanceof z) {
                    cVar17.f1956k = null;
                    cVar17.f1954i = 9205357640488583168L;
                    cVar17.f1953h = 0L;
                    cVar17.f1955j = 0.0f;
                    cVar17.f1952g = true;
                    cVar17.f1959n = false;
                    cVar17.f1957l = ((z) c2).f1787a;
                    cVar17.a();
                } else if (c2 instanceof B) {
                    B b2 = (B) c2;
                    C0101h c0101h = b2.f1698b;
                    if (c0101h != null) {
                        cVar17.f1956k = null;
                        cVar17.f1954i = 9205357640488583168L;
                        cVar17.f1953h = 0L;
                        cVar17.f1955j = 0.0f;
                        cVar17.f1952g = true;
                        cVar17.f1959n = false;
                        cVar17.f1957l = c0101h;
                        cVar17.a();
                    } else {
                        e eVar = b2.f1697a;
                        cVar17.e(a.b(eVar.f1687a, eVar.f1688b), a.c(eVar.b(), eVar.a()), U.a.b(eVar.f1693h));
                    }
                }
                if ((c2 instanceof z) && Build.VERSION.SDK_INT < 33 && (c0034r0 = this.f3582h) != null) {
                    c0034r0.d();
                }
            }
        }
        this.f3591q = f.f1699d;
        if (i3 != 0 || z2) {
            g1.f3521a.a(this.f);
        }
    }

    @Override // p024j0.c0
    public final void invalidate() {
        if (this.f3587m || this.f3584j) {
            return;
        }
        C0234w c0234w = this.f;
        c0234w.invalidate();
        if (true != this.f3587m) {
            this.f3587m = true;
            c0234w.t(this, true);
        }
    }

    @Override // p024j0.c0
    public final void j(long j2) {
        if (E0.i.a(j2, this.f3583i)) {
            return;
        }
        this.f3583i = j2;
        if (this.f3587m || this.f3584j) {
            return;
        }
        C0234w c0234w = this.f;
        c0234w.invalidate();
        if (true != this.f3587m) {
            this.f3587m = true;
            c0234w.t(this, true);
        }
    }

    public final float[] k() {
        c cVar = this.f3579d;
        long jT = a.C(cVar.f1966u) ? a.t(w.Q(this.f3583i)) : cVar.f1966u;
        float[] fArr = this.f3585k;
        AbstractC0106m.t(fArr);
        float[] fArrK = AbstractC0106m.k();
        AbstractC0106m.B(fArrK, -U.c.d(jT), -U.c.e(jT));
        AbstractC0106m.v(fArr, fArrK);
        float[] fArrK2 = AbstractC0106m.k();
        d dVar = cVar.f1947a;
        AbstractC0106m.B(fArrK2, dVar.f1978k, dVar.f1979l);
        double d2 = (((double) dVar.f1983p) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d2);
        float fSin = (float) Math.sin(d2);
        float f = fArrK2[1];
        float f2 = fArrK2[2];
        float f3 = fArrK2[5];
        float f4 = fArrK2[6];
        float f5 = fArrK2[9];
        float f6 = fArrK2[10];
        float f7 = fArrK2[13];
        float f8 = fArrK2[14];
        fArrK2[1] = (f * fCos) - (f2 * fSin);
        fArrK2[2] = (f2 * fCos) + (f * fSin);
        fArrK2[5] = (f3 * fCos) - (f4 * fSin);
        fArrK2[6] = (f4 * fCos) + (f3 * fSin);
        fArrK2[9] = (f5 * fCos) - (f6 * fSin);
        fArrK2[10] = (f6 * fCos) + (f5 * fSin);
        fArrK2[13] = (f7 * fCos) - (f8 * fSin);
        fArrK2[14] = (f8 * fCos) + (f7 * fSin);
        double d3 = (((double) dVar.f1984q) * 3.141592653589793d) / 180.0d;
        float fCos2 = (float) Math.cos(d3);
        float fSin2 = (float) Math.sin(d3);
        float f9 = fArrK2[0];
        float f10 = fArrK2[2];
        float f11 = fArrK2[4];
        float f12 = fArrK2[6];
        float f13 = fArrK2[8];
        float f14 = fArrK2[10];
        float f15 = fArrK2[12];
        float f16 = fArrK2[14];
        fArrK2[0] = (f10 * fSin2) + (f9 * fCos2);
        fArrK2[2] = (f10 * fCos2) + ((-f9) * fSin2);
        fArrK2[4] = (f12 * fSin2) + (f11 * fCos2);
        fArrK2[6] = (f12 * fCos2) + ((-f11) * fSin2);
        fArrK2[8] = (f14 * fSin2) + (f13 * fCos2);
        fArrK2[10] = (f14 * fCos2) + ((-f13) * fSin2);
        fArrK2[12] = (f16 * fSin2) + (f15 * fCos2);
        fArrK2[14] = (f16 * fCos2) + ((-f15) * fSin2);
        double d4 = (((double) dVar.f1985r) * 3.141592653589793d) / 180.0d;
        float fCos3 = (float) Math.cos(d4);
        float fSin3 = (float) Math.sin(d4);
        float f17 = fArrK2[0];
        float f18 = fArrK2[4];
        float f19 = (fSin3 * f18) + (fCos3 * f17);
        float f20 = -fSin3;
        float f21 = (f18 * fCos3) + (f17 * f20);
        float f22 = fArrK2[1];
        float f23 = fArrK2[5];
        float f24 = (fSin3 * f23) + (fCos3 * f22);
        float f25 = (f23 * fCos3) + (f22 * f20);
        float f26 = fArrK2[2];
        float f27 = fArrK2[6];
        float f28 = (fSin3 * f27) + (fCos3 * f26);
        float f29 = (f27 * fCos3) + (f26 * f20);
        float f30 = fArrK2[3];
        float f31 = fArrK2[7];
        float f32 = (fSin3 * f31) + (fCos3 * f30);
        float f33 = (fCos3 * f31) + (f20 * f30);
        fArrK2[0] = f19;
        fArrK2[1] = f24;
        fArrK2[2] = f28;
        fArrK2[3] = f32;
        fArrK2[4] = f21;
        fArrK2[5] = f25;
        fArrK2[6] = f29;
        fArrK2[7] = f33;
        float f34 = dVar.f1976i;
        float f35 = dVar.f1977j;
        fArrK2[0] = f19 * f34;
        fArrK2[1] = f24 * f34;
        fArrK2[2] = f28 * f34;
        fArrK2[3] = f32 * f34;
        fArrK2[4] = f21 * f35;
        fArrK2[5] = f25 * f35;
        fArrK2[6] = f29 * f35;
        fArrK2[7] = f33 * f35;
        fArrK2[8] = fArrK2[8] * 1.0f;
        fArrK2[9] = fArrK2[9] * 1.0f;
        fArrK2[10] = fArrK2[10] * 1.0f;
        fArrK2[11] = fArrK2[11] * 1.0f;
        AbstractC0106m.v(fArr, fArrK2);
        float[] fArrK3 = AbstractC0106m.k();
        AbstractC0106m.B(fArrK3, U.c.d(jT), U.c.e(jT));
        AbstractC0106m.v(fArr, fArrK3);
        return fArr;
    }
}
