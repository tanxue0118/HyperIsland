package p042r;

import E0.a;
import O.g;
import java.util.List;
import p018h0.m;
import p018h0.n;
import p018h0.o;
import p018h0.v;
import p028k1.u;
import w1.r;

/* JADX INFO: loaded from: classes.dex */
public final class p implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f4652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4653b;

    public p(g gVar, boolean z2) {
        this.f4652a = gVar;
        this.f4653b = z2;
    }

    @Override // p018h0.n
    public final o e(p018h0.p pVar, List list, long j2) {
        boolean zIsEmpty = list.isEmpty();
        u uVar = u.f3713d;
        if (zIsEmpty) {
            return pVar.b0(a.j(j2), a.i(j2), uVar, k.f4633g);
        }
        long jA = this.f4653b ? j2 : a.a(j2, 0, 0, 10);
        if (list.size() == 1) {
            m mVar = (m) list.get(0);
            boolean z2 = mVar.H() instanceof j;
            v vVarF = mVar.f(jA);
            int iMax = Math.max(a.j(j2), vVarF.f2760d);
            int iMax2 = Math.max(a.i(j2), vVarF.f2761e);
            return pVar.b0(iMax, iMax2, uVar, new n(vVarF, mVar, pVar, iMax, iMax2, this));
        }
        v[] vVarArr = new v[list.size()];
        r rVar = new r();
        rVar.f5163d = a.j(j2);
        r rVar2 = new r();
        rVar2.f5163d = a.i(j2);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            m mVar2 = (m) list.get(i2);
            boolean z3 = mVar2.H() instanceof j;
            v vVarF2 = mVar2.f(jA);
            vVarArr[i2] = vVarF2;
            rVar.f5163d = Math.max(rVar.f5163d, vVarF2.f2760d);
            rVar2.f5163d = Math.max(rVar2.f5163d, vVarF2.f2761e);
        }
        return pVar.b0(rVar.f5163d, rVar2.f5163d, uVar, new o(vVarArr, list, pVar, rVar, rVar2, this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f4652a.equals(pVar.f4652a) && this.f4653b == pVar.f4653b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f4653b) + (this.f4652a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxMeasurePolicy(alignment=" + this.f4652a + ", propagateMinConstraints=" + this.f4653b + ')';
    }
}
