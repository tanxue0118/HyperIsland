package p052w;

import A0.i;
import C.C0034r0;
import V.AbstractC0106m;
import V.C0101h;
import V.H;
import X.b;
import X.f;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p018h0.m;
import p018h0.p;
import p018h0.v;
import p024j0.B;
import p024j0.InterfaceC0176k;
import p024j0.InterfaceC0183s;
import p024j0.K;
import p024j0.k0;
import p028k1.t;
import p033n.AbstractC0274s;
import p033n.AbstractC0278w;
import p041q0.a;
import p041q0.g;
import p041q0.h;
import p041q0.o;
import p041q0.q;
import p041q0.r;
import p045s0.AbstractC0326f;
import p045s0.C;
import p045s0.C0324d;
import p045s0.C0325e;
import p045s0.E;
import p045s0.F;
import p045s0.j;
import p045s0.k;
import p045s0.l;
import p045s0.z;
import p054x.C0341m;
import p054x.C0343o;
import p054x.C0344p;
import p054x.C0352y;
import p054x.d0;
import p055x0.d;
import v1.c;

/* JADX INFO: loaded from: classes.dex */
public final class n extends O.n implements InterfaceC0183s, InterfaceC0176k, k0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public h f5107A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public i f5108B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public c f5109C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public Map f5110D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public d f5111E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public m f5112F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public l f5113G;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C0325e f5114q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public F f5115r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public d f5116s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public c f5117t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5118u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f5119v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f5120w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f5121x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public List f5122y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public c f5123z;

    public n(C0325e c0325e, F f, d dVar, c cVar, int i2, boolean z2, int i3, int i4, List list, c cVar2, h hVar, i iVar, c cVar3) {
        this.f5114q = c0325e;
        this.f5115r = f;
        this.f5116s = dVar;
        this.f5117t = cVar;
        this.f5118u = i2;
        this.f5119v = z2;
        this.f5120w = i3;
        this.f5121x = i4;
        this.f5122y = list;
        this.f5123z = cVar2;
        this.f5107A = hVar;
        this.f5108B = iVar;
        this.f5109C = cVar3;
    }

    public final boolean A0(C0325e c0325e) {
        boolean zA = w1.i.a(this.f5114q.f4747a, c0325e.f4747a);
        boolean zEquals = this.f5114q.a().equals(c0325e.a());
        C0325e c0325e2 = this.f5114q;
        List list = t.f3712d;
        List list2 = c0325e2.f4749c;
        if (list2 == null) {
            list2 = list;
        }
        List list3 = c0325e.f4749c;
        if (list3 != null) {
            list = list3;
        }
        boolean z2 = (zA && zEquals && list2.equals(list) && w1.i.a(this.f5114q.f4750d, c0325e.f4750d)) ? false : true;
        if (z2) {
            this.f5114q = c0325e;
        }
        if (!zA) {
            this.f5113G = null;
        }
        return z2;
    }

    @Override // p024j0.InterfaceC0183s
    public final int E(K k2, m mVar, int i2) {
        return p050v.i.c(x0(k2).d(k2.getLayoutDirection()).a());
    }

    @Override // p024j0.InterfaceC0183s
    public final int N(K k2, m mVar, int i2) {
        return x0(k2).a(i2, k2.getLayoutDirection());
    }

    @Override // p024j0.k0
    public final void U(h hVar) {
        m mVar = this.f5112F;
        if (mVar == null) {
            mVar = new m(this, 0);
            this.f5112F = mVar;
        }
        C0325e c0325e = this.f5114q;
        C1.c[] cVarArr = q.f4596a;
        hVar.c(o.f4588t, p004b0.c.L(c0325e));
        l lVar = this.f5113G;
        if (lVar != null) {
            C0325e c0325e2 = lVar.f5103b;
            r rVar = o.f4589u;
            C1.c[] cVarArr2 = q.f4596a;
            C1.c cVar = cVarArr2[14];
            rVar.a(hVar, c0325e2);
            boolean z2 = lVar.f5104c;
            r rVar2 = o.f4590v;
            C1.c cVar2 = cVarArr2[15];
            rVar2.a(hVar, Boolean.valueOf(z2));
        }
        hVar.c(g.f4525i, new a(null, new m(this, 1)));
        hVar.c(g.f4526j, new a(null, new m(this, 2)));
        hVar.c(g.f4527k, new a(null, new C0034r0(20, this)));
        hVar.c(g.f4518a, new a(null, mVar));
    }

    @Override // p024j0.InterfaceC0183s
    public final int Y(K k2, m mVar, int i2) {
        return x0(k2).a(i2, k2.getLayoutDirection());
    }

    /* JADX WARN: Code duplicated, block: B:141:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:143:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:165:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x017b  */
    @Override // p024j0.InterfaceC0176k
    public final void b(B b2) {
        List list;
        C0344p c0344p;
        C0101h c0101hG;
        C c2;
        if (this.f1557p) {
            h hVar = this.f5107A;
            b bVar = b2.f3029d;
            if (hVar != null && (c0344p = (C0344p) ((d0) hVar.f5086e).a().e(hVar.f5085d)) != null) {
                C0343o c0343o = c0344p.f5331b;
                C0343o c0343o2 = c0344p.f5330a;
                boolean z2 = c0344p.f5332c;
                int i2 = !z2 ? c0343o2.f5328b : c0343o.f5328b;
                int i3 = !z2 ? c0343o.f5328b : c0343o2.f5328b;
                if (i2 != i3) {
                    C0341m c0341m = hVar.f5088h;
                    int iB = (c0341m == null || (c2 = (C) c0341m.f5319c.d()) == null) ? 0 : c0341m.b(c2);
                    if (i2 > iB) {
                        i2 = iB;
                    }
                    if (i3 > iB) {
                        i3 = iB;
                    }
                    C c3 = hVar.f5087g.f5101b;
                    if (c3 != null) {
                        l lVar = c3.f4713b;
                        C0325e c0325e = (C0325e) lVar.f4766a.f4775b;
                        if (i2 < 0 || i2 > i3 || i3 > c0325e.f4747a.length()) {
                            throw new IllegalArgumentException(("Start(" + i2 + ") or End(" + i3 + ") is out of range [0.." + c0325e.f4747a.length() + "), or start > end!").toString());
                        }
                        if (i2 == i3) {
                            c0101hG = AbstractC0106m.g();
                        } else {
                            C0101h c0101hG2 = AbstractC0106m.g();
                            ArrayList arrayList = lVar.f4772h;
                            long jB = AbstractC0274s.b(i2, i3);
                            k kVar = new k(c0101hG2, i2, i3);
                            int iF = AbstractC0278w.f(E.a(jB), arrayList);
                            int size = arrayList.size();
                            while (iF < size) {
                                p045s0.o oVar = (p045s0.o) arrayList.get(iF);
                                int i4 = oVar.f4780b;
                                int i5 = iF;
                                int i6 = (int) (jB >> 32);
                                int i7 = (int) (4294967295L & jB);
                                if (i6 <= i7) {
                                    i6 = i7;
                                }
                                if (i4 >= i6) {
                                    break;
                                }
                                if (oVar.f4780b != oVar.f4781c) {
                                    kVar.j(oVar);
                                }
                                iF = i5 + 1;
                            }
                            c0101hG = c0101hG2;
                        }
                    } else {
                        c0101hG = null;
                    }
                    if (c0101hG != null) {
                        C c4 = hVar.f5087g.f5101b;
                        long j2 = hVar.f;
                        if (c4 == null || p000a.a.n(c4.f4712a.f, 3)) {
                            b2.f(c0101hG, j2, 1.0f, f.f1934b, null, 3);
                        } else {
                            long j3 = c4.f4714c;
                            float f = (int) (j3 >> 32);
                            l lVar2 = c4.f4713b;
                            if (f >= lVar2.f4769d && !lVar2.f4768c && ((int) (j3 & 4294967295L)) >= lVar2.f4770e) {
                                b2.f(c0101hG, j2, 1.0f, f.f1934b, null, 3);
                            } else {
                                float fD = U.f.d(bVar.a());
                                float fB = U.f.b(bVar.a());
                                A0.o oVar2 = bVar.f1931e;
                                long jI = oVar2.i();
                                oVar2.f().i();
                                try {
                                    ((A0.o) ((i) oVar2.f40a).f33e).f().n(0.0f, 0.0f, fD, fB, 1);
                                    b2.f(c0101hG, j2, 1.0f, f.f1934b, null, 3);
                                    oVar2.f().a();
                                    oVar2.r(jI);
                                } catch (Throwable th) {
                                    oVar2.f().a();
                                    oVar2.r(jI);
                                    throw th;
                                }
                            }
                        }
                    }
                }
            }
            V.o oVarF = bVar.f1931e.f();
            C c5 = x0(b2).f5061n;
            if (c5 == null) {
                throw new IllegalStateException("You must call layoutWithConstraints first");
            }
            long j4 = c5.f4714c;
            float f2 = (int) (j4 >> 32);
            l lVar3 = c5.f4713b;
            boolean z3 = ((f2 > lVar3.f4769d ? 1 : (f2 == lVar3.f4769d ? 0 : -1)) < 0 || lVar3.f4768c || (((float) ((int) (j4 & 4294967295L))) > lVar3.f4770e ? 1 : (((float) ((int) (j4 & 4294967295L))) == lVar3.f4770e ? 0 : -1)) < 0) && !p000a.a.n(this.f5118u, 3);
            if (z3) {
                U.d dVarE = p004b0.c.e(0L, p000a.a.c((int) (j4 >> 32), (int) (j4 & 4294967295L)));
                oVarF.i();
                V.o.k(oVarF, dVarE);
            }
            try {
                z zVar = this.f5115r.f4725a;
                D0.h hVar2 = zVar.f4875m;
                if (hVar2 == null) {
                    hVar2 = D0.h.f664b;
                }
                D0.h hVar3 = hVar2;
                H h2 = zVar.f4876n;
                if (h2 == null) {
                    h2 = H.f1721d;
                }
                H h3 = h2;
                X.c cVar = zVar.f4877o;
                if (cVar == null) {
                    cVar = f.f1934b;
                }
                X.c cVar2 = cVar;
                AbstractC0106m abstractC0106mB = zVar.f4864a.b();
                if (abstractC0106mB != null) {
                    l.a(lVar3, oVarF, abstractC0106mB, this.f5115r.f4725a.f4864a.c(), h3, hVar3, cVar2);
                } else {
                    i iVar = this.f5108B;
                    long jV = iVar != null ? iVar.v() : V.q.f1774g;
                    if (jV == 16) {
                        jV = this.f5115r.b() != 16 ? this.f5115r.b() : V.q.f1770b;
                    }
                    long j5 = jV;
                    oVarF.i();
                    ArrayList arrayList2 = lVar3.f4772h;
                    int size2 = arrayList2.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        p045s0.o oVar3 = (p045s0.o) arrayList2.get(i8);
                        oVar3.f4779a.e(oVarF, j5, h3, hVar3, cVar2, 3);
                        oVarF.p(0.0f, oVar3.f4779a.b());
                    }
                    oVarF.a();
                }
                if (z3) {
                    oVarF.a();
                }
                l lVar4 = this.f5113G;
                if (lVar4 != null && lVar4.f5104c) {
                    list = this.f5122y;
                    if (list != null) {
                        return;
                    } else {
                        return;
                    }
                }
                C0325e c0325e2 = this.f5114q;
                int length = c0325e2.f4747a.length();
                List list2 = c0325e2.f4750d;
                if (list2 == null) {
                    list = this.f5122y;
                    if (list != null) {
                        return;
                    } else {
                        return;
                    }
                }
                int size3 = list2.size();
                for (int i9 = 0; i9 < size3; i9++) {
                    C0324d c0324d = (C0324d) list2.get(i9);
                    if ((c0324d.f4743a instanceof j) && AbstractC0326f.c(0, length, c0324d.f4744b, c0324d.f4745c)) {
                    }
                }
                list = this.f5122y;
                if (list != null || list.isEmpty()) {
                    return;
                }
                b2.b();
            } catch (Throwable th2) {
                if (z3) {
                    oVarF.a();
                }
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007f  */
    @Override // p024j0.InterfaceC0183s
    public final p018h0.o g(p pVar, m mVar, long j2) {
        boolean z2;
        C0352y c0352y;
        d dVarX0 = x0(pVar);
        E0.j layoutDirection = pVar.getLayoutDirection();
        if (dVarX0.f5054g > 1) {
            b bVar = dVarX0.f5056i;
            F f = dVarX0.f5050b;
            E0.b bVar2 = dVarX0.f5058k;
            w1.i.b(bVar2);
            b bVarE = AbstractC0274s.e(bVar, layoutDirection, f, bVar2, dVarX0.f5051c);
            dVarX0.f5056i = bVarE;
            j2 = bVarE.a(j2, dVarX0.f5054g);
        }
        C c2 = dVarX0.f5061n;
        if (c2 == null) {
            dVarX0.f5061n = dVarX0.e(layoutDirection, j2, dVarX0.b(j2, layoutDirection));
            z2 = true;
        } else {
            l lVar = c2.f4713b;
            if (lVar.f4766a.b()) {
                dVarX0.f5061n = dVarX0.e(layoutDirection, j2, dVarX0.b(j2, layoutDirection));
                z2 = true;
            } else {
                p045s0.B b2 = c2.f4712a;
                if (layoutDirection != b2.f4709h) {
                    dVarX0.f5061n = dVarX0.e(layoutDirection, j2, dVarX0.b(j2, layoutDirection));
                    z2 = true;
                } else {
                    long j3 = b2.f4711j;
                    if (!E0.a.b(j2, j3) && (E0.a.h(j2) != E0.a.h(j3) || E0.a.g(j2) < lVar.f4770e || lVar.f4768c)) {
                        dVarX0.f5061n = dVarX0.e(layoutDirection, j2, dVarX0.b(j2, layoutDirection));
                    } else {
                        C c3 = dVarX0.f5061n;
                        w1.i.b(c3);
                        if (E0.a.b(j2, c3.f4712a.f4711j)) {
                            z2 = false;
                        } else {
                            C c4 = dVarX0.f5061n;
                            w1.i.b(c4);
                            dVarX0.f5061n = dVarX0.e(layoutDirection, j2, c4.f4713b);
                        }
                    }
                    z2 = true;
                }
            }
        }
        C c5 = dVarX0.f5061n;
        if (c5 == null) {
            throw new IllegalStateException("You must call layoutWithConstraints first");
        }
        c5.f4713b.f4766a.b();
        if (z2) {
            p000a.a.J(this, 2).I0();
            c cVar = this.f5117t;
            if (cVar != null) {
                cVar.j(c5);
            }
            h hVar = this.f5107A;
            if (hVar != null) {
                C c6 = hVar.f5087g.f5101b;
                if (c6 != null && !w1.i.a(c6.f4712a.f4703a, c5.f4712a.f4703a) && (c0352y = ((d0) hVar.f5086e).f5284i) != null) {
                    c0352y.j(Long.valueOf(hVar.f5085d));
                }
                hVar.f5087g = k.a(hVar.f5087g, null, c5, 1);
            }
            Map linkedHashMap = this.f5110D;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
            }
            linkedHashMap.put(p018h0.c.f2740a, Integer.valueOf(Math.round(c5.f4715d)));
            linkedHashMap.put(p018h0.c.f2741b, Integer.valueOf(Math.round(c5.f4716e)));
            this.f5110D = linkedHashMap;
        }
        c cVar2 = this.f5123z;
        if (cVar2 != null) {
            cVar2.j(c5.f);
        }
        long j4 = c5.f4714c;
        int i2 = (int) (j4 >> 32);
        int i3 = (int) (j4 & 4294967295L);
        int iMin = Math.min(i2, 262142);
        int iMin2 = i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i2, 262142);
        int iJ = p004b0.c.j(iMin2 == Integer.MAX_VALUE ? iMin : iMin2);
        v vVarF = mVar.f(p004b0.c.a(iMin, iMin2, Math.min(iJ, i3), i3 != Integer.MAX_VALUE ? Math.min(iJ, i3) : Integer.MAX_VALUE));
        Map map = this.f5110D;
        w1.i.b(map);
        return pVar.b0(i2, i3, map, new I0.l(vVarF, 6));
    }

    @Override // p024j0.InterfaceC0183s
    public final int o(K k2, m mVar, int i2) {
        return p050v.i.c(x0(k2).d(k2.getLayoutDirection()).c());
    }

    public final void v0(boolean z2, boolean z3, boolean z4, boolean z5) {
        if (z3 || z4 || z5) {
            d dVarW0 = w0();
            C0325e c0325e = this.f5114q;
            F f = this.f5115r;
            d dVar = this.f5116s;
            int i2 = this.f5118u;
            boolean z6 = this.f5119v;
            int i3 = this.f5120w;
            int i4 = this.f5121x;
            List list = this.f5122y;
            dVarW0.f5049a = c0325e;
            dVarW0.f5050b = f;
            dVarW0.f5051c = dVar;
            dVarW0.f5052d = i2;
            dVarW0.f5053e = z6;
            dVarW0.f = i3;
            dVarW0.f5054g = i4;
            dVarW0.f5055h = list;
            dVarW0.f5059l = null;
            dVarW0.f5061n = null;
            dVarW0.f5063p = -1;
            dVarW0.f5062o = -1;
        }
        if (this.f1557p) {
            if (z3 || (z2 && this.f5112F != null)) {
                p004b0.c.H(this);
            }
            if (z3 || z4 || z5) {
                p000a.a.y(this);
                p000a.a.x(this);
            }
            if (z2) {
                p000a.a.x(this);
            }
        }
    }

    public final d w0() {
        if (this.f5111E == null) {
            this.f5111E = new d(this.f5114q, this.f5115r, this.f5116s, this.f5118u, this.f5119v, this.f5120w, this.f5121x, this.f5122y);
        }
        d dVar = this.f5111E;
        w1.i.b(dVar);
        return dVar;
    }

    public final d x0(E0.b bVar) {
        d dVar;
        l lVar = this.f5113G;
        if (lVar != null && lVar.f5104c && (dVar = lVar.f5105d) != null) {
            dVar.c(bVar);
            return dVar;
        }
        d dVarW0 = w0();
        dVarW0.c(bVar);
        return dVarW0;
    }

    public final boolean y0(c cVar, h hVar, c cVar2) {
        boolean z2;
        if (this.f5117t != cVar) {
            this.f5117t = cVar;
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.f5123z != null) {
            this.f5123z = null;
            z2 = true;
        }
        if (!w1.i.a(this.f5107A, hVar)) {
            this.f5107A = hVar;
            z2 = true;
        }
        if (this.f5109C == cVar2) {
            return z2;
        }
        this.f5109C = cVar2;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    public final boolean z0(F f, int i2, int i3, boolean z2, d dVar, int i4) {
        boolean z3;
        F f2 = this.f5115r;
        f2.getClass();
        if (f2 != f) {
            if (w1.i.a(f2.f4726b, f.f4726b) && f2.f4725a.a(f.f4725a)) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = true;
        }
        boolean z4 = !z3;
        this.f5115r = f;
        if (!w1.i.a(this.f5122y, null)) {
            this.f5122y = null;
            z4 = true;
        }
        if (this.f5121x != i2) {
            this.f5121x = i2;
            z4 = true;
        }
        if (this.f5120w != i3) {
            this.f5120w = i3;
            z4 = true;
        }
        if (this.f5119v != z2) {
            this.f5119v = z2;
            z4 = true;
        }
        if (!w1.i.a(this.f5116s, dVar)) {
            this.f5116s = dVar;
            z4 = true;
        }
        if (p000a.a.n(this.f5118u, i4)) {
            return z4;
        }
        this.f5118u = i4;
        return true;
    }
}
