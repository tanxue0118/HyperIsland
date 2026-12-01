package p052w;

import A0.i;
import C.C0034r0;
import C1.c;
import E0.b;
import E0.j;
import I0.l;
import O.n;
import V.AbstractC0106m;
import V.H;
import X.f;
import java.util.LinkedHashMap;
import java.util.Map;
import p018h0.m;
import p018h0.p;
import p024j0.B;
import p024j0.InterfaceC0176k;
import p024j0.InterfaceC0183s;
import p024j0.K;
import p024j0.k0;
import p028k1.w;
import p033n.AbstractC0274s;
import p041q0.a;
import p041q0.g;
import p041q0.h;
import p041q0.o;
import p041q0.r;
import p045s0.C0321a;
import p045s0.C0325e;
import p045s0.F;
import p045s0.z;
import p047t0.v;
import p055x0.d;

/* JADX INFO: loaded from: classes.dex */
public final class q extends n implements InterfaceC0183s, InterfaceC0176k, k0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public p f5129A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public o f5130B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f5131q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public F f5132r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public d f5133s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f5134t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f5135u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f5136v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f5137w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public i f5138x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Map f5139y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public e f5140z;

    @Override // p024j0.InterfaceC0183s
    public final int E(K k2, m mVar, int i2) {
        return p050v.i.c(w0(k2).d(k2.getLayoutDirection()).a());
    }

    @Override // p024j0.InterfaceC0183s
    public final int N(K k2, m mVar, int i2) {
        return w0(k2).a(i2, k2.getLayoutDirection());
    }

    @Override // p024j0.k0
    public final void U(h hVar) {
        p pVar = this.f5129A;
        if (pVar == null) {
            pVar = new p(this, 0);
            this.f5129A = pVar;
        }
        C0325e c0325e = new C0325e(this.f5131q, null, null, null);
        c[] cVarArr = p041q0.q.f4596a;
        hVar.c(o.f4588t, p004b0.c.L(c0325e));
        o oVar = this.f5130B;
        if (oVar != null) {
            boolean z2 = oVar.f5126c;
            r rVar = o.f4590v;
            c[] cVarArr2 = p041q0.q.f4596a;
            c cVar = cVarArr2[15];
            rVar.a(hVar, Boolean.valueOf(z2));
            C0325e c0325e2 = new C0325e(oVar.f5125b, null, null, null);
            r rVar2 = o.f4589u;
            c cVar2 = cVarArr2[14];
            rVar2.a(hVar, c0325e2);
        }
        hVar.c(g.f4525i, new a(null, new p(this, 1)));
        hVar.c(g.f4526j, new a(null, new p(this, 2)));
        hVar.c(g.f4527k, new a(null, new C0034r0(21, this)));
        hVar.c(g.f4518a, new a(null, pVar));
    }

    @Override // p024j0.InterfaceC0183s
    public final int Y(K k2, m mVar, int i2) {
        return w0(k2).a(i2, k2.getLayoutDirection());
    }

    @Override // p024j0.InterfaceC0176k
    public final void b(B b2) {
        if (this.f1557p) {
            e eVarW0 = w0(b2);
            C0321a c0321a = eVarW0.f5072j;
            if (c0321a == null) {
                throw new IllegalArgumentException(("no paragraph (layoutCache=" + this.f5140z + ", textSubstitution=" + this.f5130B + ')').toString());
            }
            V.o oVarF = b2.f3029d.f1931e.f();
            boolean z2 = eVarW0.f5073k;
            if (z2) {
                long j2 = eVarW0.f5074l;
                oVarF.i();
                oVarF.n(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L), 1);
            }
            try {
                z zVar = this.f5132r.f4725a;
                D0.h hVar = zVar.f4875m;
                if (hVar == null) {
                    hVar = D0.h.f664b;
                }
                D0.h hVar2 = hVar;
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
                    c0321a.f(oVarF, abstractC0106mB, this.f5132r.f4725a.f4864a.c(), h3, hVar2, cVar2, 3);
                } else {
                    i iVar = this.f5138x;
                    long jV = iVar != null ? iVar.v() : V.q.f1774g;
                    if (jV == 16) {
                        jV = this.f5132r.b() != 16 ? this.f5132r.b() : V.q.f1770b;
                    }
                    c0321a.e(oVarF, jV, h3, hVar2, cVar2, 3);
                }
            } finally {
                if (z2) {
                    oVarF.a();
                }
            }
        }
    }

    @Override // p024j0.InterfaceC0183s
    public final p018h0.o g(p pVar, m mVar, long j2) {
        long jA;
        boolean z2;
        p045s0.q qVar;
        e eVarW0 = w0(pVar);
        j layoutDirection = pVar.getLayoutDirection();
        if (eVarW0.f5069g > 1) {
            b bVar = eVarW0.f5075m;
            F f = eVarW0.f5065b;
            b bVar2 = eVarW0.f5071i;
            w1.i.b(bVar2);
            b bVarE = AbstractC0274s.e(bVar, layoutDirection, f, bVar2, eVarW0.f5066c);
            eVarW0.f5075m = bVarE;
            jA = bVarE.a(j2, eVarW0.f5069g);
        } else {
            jA = j2;
        }
        C0321a c0321a = eVarW0.f5072j;
        if (c0321a == null || (qVar = eVarW0.f5076n) == null || qVar.b() || layoutDirection != eVarW0.f5077o || (!E0.a.b(jA, eVarW0.f5078p) && (E0.a.h(jA) != E0.a.h(eVarW0.f5078p) || E0.a.g(jA) < c0321a.b() || c0321a.f4733d.f4926d))) {
            C0321a c0321aB = eVarW0.b(jA, layoutDirection);
            eVarW0.f5078p = jA;
            long jU = p004b0.c.u(jA, w.b(p050v.i.c(c0321aB.c()), p050v.i.c(c0321aB.b())));
            eVarW0.f5074l = jU;
            eVarW0.f5073k = !p000a.a.n(eVarW0.f5067d, 3) && (((float) ((int) (jU >> 32))) < c0321aB.c() || ((float) ((int) (jU & 4294967295L))) < c0321aB.b());
            eVarW0.f5072j = c0321aB;
            z2 = true;
        } else {
            if (!E0.a.b(jA, eVarW0.f5078p)) {
                C0321a c0321a2 = eVarW0.f5072j;
                w1.i.b(c0321a2);
                long jU2 = p004b0.c.u(jA, w.b(p050v.i.c(Math.min(c0321a2.f4730a.f16i.b(), c0321a2.c())), p050v.i.c(c0321a2.b())));
                eVarW0.f5074l = jU2;
                eVarW0.f5073k = !p000a.a.n(eVarW0.f5067d, 3) && (((float) ((int) (jU2 >> 32))) < c0321a2.c() || ((float) ((int) (jU2 & 4294967295L))) < c0321a2.b());
                eVarW0.f5078p = jA;
            }
            z2 = false;
        }
        p045s0.q qVar2 = eVarW0.f5076n;
        if (qVar2 != null) {
            qVar2.b();
        }
        C0321a c0321a3 = eVarW0.f5072j;
        w1.i.b(c0321a3);
        long j3 = eVarW0.f5074l;
        if (z2) {
            p000a.a.J(this, 2).I0();
            Map linkedHashMap = this.f5139y;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
            }
            p018h0.f fVar = p018h0.c.f2740a;
            v vVar = c0321a3.f4733d;
            linkedHashMap.put(fVar, Integer.valueOf(Math.round(vVar.d(0))));
            linkedHashMap.put(p018h0.c.f2741b, Integer.valueOf(Math.round(vVar.d(vVar.f4928g - 1))));
            this.f5139y = linkedHashMap;
        }
        int i2 = (int) (j3 >> 32);
        int i3 = (int) (j3 & 4294967295L);
        int iMin = Math.min(i2, 262142);
        int iMin2 = i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i2, 262142);
        int iJ = p004b0.c.j(iMin2 == Integer.MAX_VALUE ? iMin : iMin2);
        p018h0.v vVarF = mVar.f(p004b0.c.a(iMin, iMin2, Math.min(iJ, i3), i3 != Integer.MAX_VALUE ? Math.min(iJ, i3) : Integer.MAX_VALUE));
        Map map = this.f5139y;
        w1.i.b(map);
        return pVar.b0(i2, i3, map, new l(vVarF, 7));
    }

    @Override // p024j0.InterfaceC0183s
    public final int o(K k2, m mVar, int i2) {
        return p050v.i.c(w0(k2).d(k2.getLayoutDirection()).c());
    }

    public final e v0() {
        if (this.f5140z == null) {
            this.f5140z = new e(this.f5131q, this.f5132r, this.f5133s, this.f5134t, this.f5135u, this.f5136v, this.f5137w);
        }
        e eVar = this.f5140z;
        w1.i.b(eVar);
        return eVar;
    }

    public final e w0(b bVar) {
        e eVar;
        o oVar = this.f5130B;
        if (oVar != null && oVar.f5126c && (eVar = oVar.f5127d) != null) {
            eVar.c(bVar);
            return eVar;
        }
        e eVarV0 = v0();
        eVarV0.c(bVar);
        return eVarV0;
    }
}
