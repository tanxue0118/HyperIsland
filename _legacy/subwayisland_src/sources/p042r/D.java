package p042r;

import C.K;
import E0.a;
import O.f;
import java.util.List;
import p004b0.c;
import p018h0.g;
import p018h0.m;
import p018h0.n;
import p018h0.o;
import p018h0.p;
import p018h0.v;
import p028k1.u;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class D implements n, A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0315d f4604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f4605b;

    public D(InterfaceC0315d interfaceC0315d, f fVar) {
        this.f4604a = interfaceC0315d;
        this.f4605b = fVar;
    }

    @Override // p018h0.n
    public final int a(g gVar, List list, int i2) {
        int iL = gVar.l(this.f4604a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i3 = 0;
        float f = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            m mVar = (m) list.get(i4);
            float fC = AbstractC0313b.c(AbstractC0313b.b(mVar));
            int iQ = mVar.q(i2);
            if (fC == 0.0f) {
                i3 += iQ;
            } else if (fC > 0.0f) {
                f += fC;
                iMax = Math.max(iMax, Math.round(iQ / fC));
            }
        }
        return ((list.size() - 1) * iL) + Math.round(iMax * f) + i3;
    }

    @Override // p042r.A
    public final o b(v[] vVarArr, p pVar, int[] iArr, int i2, int i3) {
        return pVar.b0(i2, i3, u.f3713d, new K(vVarArr, this, i3, iArr));
    }

    @Override // p018h0.n
    public final int c(g gVar, List list, int i2) {
        int iL = gVar.l(this.f4604a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i3 = 0;
        float f = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            m mVar = (m) list.get(i4);
            float fC = AbstractC0313b.c(AbstractC0313b.b(mVar));
            int iJ = mVar.J(i2);
            if (fC == 0.0f) {
                i3 += iJ;
            } else if (fC > 0.0f) {
                f += fC;
                iMax = Math.max(iMax, Math.round(iJ / fC));
            }
        }
        return ((list.size() - 1) * iL) + Math.round(iMax * f) + i3;
    }

    @Override // p042r.A
    public final void d(int i2, p pVar, int[] iArr, int[] iArr2) {
        this.f4604a.b(pVar, i2, iArr, pVar.getLayoutDirection(), iArr2);
    }

    @Override // p018h0.n
    public final o e(p pVar, List list, long j2) {
        return AbstractC0313b.d(this, a.j(j2), a.i(j2), a.h(j2), a.g(j2), pVar.l(this.f4604a.a()), pVar, list, new v[list.size()], list.size());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        D d2 = (D) obj;
        return i.a(this.f4604a, d2.f4604a) && i.a(this.f4605b, d2.f4605b);
    }

    @Override // p018h0.n
    public final int f(g gVar, List list, int i2) {
        int iL = gVar.l(this.f4604a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iL, i2);
        int size = list.size();
        int iMax = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            m mVar = (m) list.get(i3);
            float fC = AbstractC0313b.c(AbstractC0313b.b(mVar));
            if (fC == 0.0f) {
                int iMin2 = Math.min(mVar.J(Integer.MAX_VALUE), i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i2 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, mVar.g(iMin2));
            } else if (fC > 0.0f) {
                f += fC;
            }
        }
        int iRound = f == 0.0f ? 0 : i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i2 - iMin, 0) / f);
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            m mVar2 = (m) list.get(i4);
            float fC2 = AbstractC0313b.c(AbstractC0313b.b(mVar2));
            if (fC2 > 0.0f) {
                iMax = Math.max(iMax, mVar2.g(iRound != Integer.MAX_VALUE ? Math.round(iRound * fC2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // p018h0.n
    public final int g(g gVar, List list, int i2) {
        int iL = gVar.l(this.f4604a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iL, i2);
        int size = list.size();
        int iMax = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            m mVar = (m) list.get(i3);
            float fC = AbstractC0313b.c(AbstractC0313b.b(mVar));
            if (fC == 0.0f) {
                int iMin2 = Math.min(mVar.J(Integer.MAX_VALUE), i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i2 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, mVar.L(iMin2));
            } else if (fC > 0.0f) {
                f += fC;
            }
        }
        int iRound = f == 0.0f ? 0 : i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i2 - iMin, 0) / f);
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            m mVar2 = (m) list.get(i4);
            float fC2 = AbstractC0313b.c(AbstractC0313b.b(mVar2));
            if (fC2 > 0.0f) {
                iMax = Math.max(iMax, mVar2.L(iRound != Integer.MAX_VALUE ? Math.round(iRound * fC2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // p042r.A
    public final long h(int i2, int i3, int i4, boolean z2) {
        if (!z2) {
            return c.a(i2, i3, 0, i4);
        }
        int iMin = Math.min(i2, 262142);
        int iMin2 = i3 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i3, 262142);
        int iJ = c.j(iMin2 == Integer.MAX_VALUE ? iMin : iMin2);
        return c.a(iMin, iMin2, Math.min(iJ, 0), i4 != Integer.MAX_VALUE ? Math.min(iJ, i4) : Integer.MAX_VALUE);
    }

    public final int hashCode() {
        return Float.hashCode(this.f4605b.f1537a) + (this.f4604a.hashCode() * 31);
    }

    @Override // p042r.A
    public final int i(v vVar) {
        return vVar.f2761e;
    }

    @Override // p042r.A
    public final int j(v vVar) {
        return vVar.f2760d;
    }

    public final String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.f4604a + ", verticalAlignment=" + this.f4605b + ')';
    }
}
