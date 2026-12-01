package p024j0;

import E0.g;
import E0.j;
import java.util.LinkedHashMap;
import p018h0.l;
import p018h0.m;
import p018h0.o;
import p028k1.w;
import v1.c;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class L extends K implements m {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final X f3119o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public LinkedHashMap f3121q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public o f3123s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f3120p = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final l f3122r = new l(this);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final LinkedHashMap f3124t = new LinkedHashMap();

    public L(X x2) {
        this.f3119o = x2;
    }

    public static final void q0(L l2, o oVar) {
        p025j1.l lVar;
        LinkedHashMap linkedHashMap;
        if (oVar != null) {
            l2.T(w.b(oVar.h(), oVar.k()));
            lVar = p025j1.l.f3281a;
        } else {
            lVar = null;
        }
        if (lVar == null) {
            l2.T(0L);
        }
        if (!i.a(l2.f3123s, oVar) && oVar != null && ((((linkedHashMap = l2.f3121q) != null && !linkedHashMap.isEmpty()) || !oVar.b().isEmpty()) && !i.a(oVar.b(), l2.f3121q))) {
            F f = l2.f3119o.f3168o.f3239A.f3097r;
            i.b(f);
            f.f3047s.f();
            LinkedHashMap linkedHashMap2 = l2.f3121q;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                l2.f3121q = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(oVar.b());
        }
        l2.f3123s = oVar;
    }

    @Override // E0.b
    public final float C() {
        return this.f3119o.C();
    }

    @Override // p018h0.v, p018h0.m
    public final Object H() {
        return this.f3119o.H();
    }

    @Override // p018h0.v
    public final void R(long j2, float f, c cVar) {
        s0(j2);
        if (this.f3114j) {
            return;
        }
        r0();
    }

    @Override // E0.b
    public final float c() {
        return this.f3119o.c();
    }

    @Override // p024j0.K
    public final K e0() {
        X x2 = this.f3119o.f3169p;
        if (x2 != null) {
            return x2.A0();
        }
        return null;
    }

    @Override // p018h0.g
    public final j getLayoutDirection() {
        return this.f3119o.f3168o.f3267v;
    }

    @Override // p024j0.K
    public final p018h0.j h0() {
        return this.f3122r;
    }

    @Override // p024j0.K
    public final boolean i0() {
        return this.f3123s != null;
    }

    @Override // p024j0.K
    public final C0190z k0() {
        return this.f3119o.f3168o;
    }

    @Override // p024j0.K
    public final o l0() {
        o oVar = this.f3123s;
        if (oVar != null) {
            return oVar;
        }
        throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // p024j0.K
    public final K m0() {
        X x2 = this.f3119o.f3170q;
        if (x2 != null) {
            return x2.A0();
        }
        return null;
    }

    @Override // p024j0.K
    public final long n0() {
        return this.f3120p;
    }

    @Override // p024j0.K
    public final void p0() {
        R(this.f3120p, 0.0f, null);
    }

    public void r0() {
        l0().f();
    }

    public final void s0(long j2) {
        if (this.f3120p != j2) {
            this.f3120p = j2;
            X x2 = this.f3119o;
            F f = x2.f3168o.f3239A.f3097r;
            if (f != null) {
                f.a0();
            }
            K.o0(x2);
        }
        if (this.f3115k) {
            return;
        }
        Y(new h0(l0(), this));
    }

    public final long t0(L l2, boolean z2) {
        long jB = 0;
        while (!this.equals(l2)) {
            if (!this.f3113i || !z2) {
                jB = g.b(jB, this.f3120p);
            }
            X x2 = this.f3119o.f3170q;
            i.b(x2);
            this = x2.A0();
            i.b(this);
        }
        return jB;
    }
}
