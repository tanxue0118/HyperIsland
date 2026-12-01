package p024j0;

import E.d;
import I1.i;
import p018h0.f;
import p018h0.n;
import p018h0.v;

/* JADX INFO: renamed from: j0.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0180o extends L {
    @Override // p018h0.m
    public final int J(int i2) {
        i iVarP = this.f3119o.f3168o.p();
        n nVarJ = iVarP.j();
        C0190z c0190z = (C0190z) iVarP.f1145e;
        return nVarJ.c((X) c0190z.f3271z.f550d, c0190z.k(), i2);
    }

    @Override // p018h0.m
    public final int L(int i2) {
        i iVarP = this.f3119o.f3168o.p();
        n nVarJ = iVarP.j();
        C0190z c0190z = (C0190z) iVarP.f1145e;
        return nVarJ.g((X) c0190z.f3271z.f550d, c0190z.k(), i2);
    }

    @Override // p024j0.K
    public final int X(f fVar) {
        F f = this.f3119o.f3168o.f3239A.f3097r;
        w1.i.b(f);
        H h2 = f.f3054z;
        int i2 = h2.f3082b;
        A a2 = f.f3047s;
        if (i2 == 2) {
            a2.f3025d = true;
            if (a2.f3023b) {
                h2.f3086g = true;
                h2.f3087h = true;
            }
        } else {
            a2.f3026e = true;
        }
        C0180o c0180o = f.A().f3222M;
        if (c0180o != null) {
            c0180o.f3115k = true;
        }
        f.u();
        C0180o c0180o2 = f.A().f3222M;
        if (c0180o2 != null) {
            c0180o2.f3115k = false;
        }
        Integer num = (Integer) a2.f3027g.get(fVar);
        int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.f3124t.put(fVar, Integer.valueOf(iIntValue));
        return iIntValue;
    }

    @Override // p018h0.m
    public final v f(long j2) {
        U(j2);
        X x2 = this.f3119o;
        d dVarT = x2.f3168o.t();
        int i2 = dVarT.f;
        if (i2 > 0) {
            Object[] objArr = dVarT.f706d;
            int i3 = 0;
            do {
                F f = ((C0190z) objArr[i3]).f3239A.f3097r;
                w1.i.b(f);
                f.f3040l = 3;
                i3++;
            } while (i3 < i2);
        }
        C0190z c0190z = x2.f3168o;
        L.q0(this, c0190z.f3264s.e(this, c0190z.k(), j2));
        return this;
    }

    @Override // p018h0.m
    public final int g(int i2) {
        i iVarP = this.f3119o.f3168o.p();
        n nVarJ = iVarP.j();
        C0190z c0190z = (C0190z) iVarP.f1145e;
        return nVarJ.f((X) c0190z.f3271z.f550d, c0190z.k(), i2);
    }

    @Override // p018h0.m
    public final int q(int i2) {
        i iVarP = this.f3119o.f3168o.p();
        n nVarJ = iVarP.j();
        C0190z c0190z = (C0190z) iVarP.f1145e;
        return nVarJ.a((X) c0190z.f3271z.f550d, c0190z.k(), i2);
    }

    @Override // p024j0.L
    public final void r0() {
        F f = this.f3119o.f3168o.f3239A.f3097r;
        w1.i.b(f);
        f.h0();
    }
}
