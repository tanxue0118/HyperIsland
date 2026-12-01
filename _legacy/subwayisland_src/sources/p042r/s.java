package p042r;

import E0.a;
import O.b;
import O.e;
import java.util.List;
import p004b0.c;
import p018h0.g;
import p018h0.m;
import p018h0.n;
import p018h0.o;
import p018h0.p;
import p018h0.v;
import p028k1.u;

/* JADX INFO: loaded from: classes.dex */
public final class s implements n, A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0318g f4659a;

    public s(InterfaceC0318g interfaceC0318g) {
        this.f4659a = interfaceC0318g;
    }

    @Override // p018h0.n
    public final int a(g gVar, List list, int i2) {
        int iL = gVar.l(this.f4659a.a());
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
                int iMin2 = Math.min(mVar.g(Integer.MAX_VALUE), i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i2 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, mVar.q(iMin2));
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
                iMax = Math.max(iMax, mVar2.q(iRound != Integer.MAX_VALUE ? Math.round(iRound * fC2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // p042r.A
    public final o b(v[] vVarArr, p pVar, int[] iArr, int i2, int i3) {
        return pVar.b0(i3, i2, u.f3713d, new r(vVarArr, this, i3, pVar, iArr));
    }

    @Override // p018h0.n
    public final int c(g gVar, List list, int i2) {
        int iL = gVar.l(this.f4659a.a());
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
                int iMin2 = Math.min(mVar.g(Integer.MAX_VALUE), i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i2 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, mVar.J(iMin2));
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
                iMax = Math.max(iMax, mVar2.J(iRound != Integer.MAX_VALUE ? Math.round(iRound * fC2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // p042r.A
    public final void d(int i2, p pVar, int[] iArr, int[] iArr2) {
        this.f4659a.c(i2, pVar, iArr, iArr2);
    }

    @Override // p018h0.n
    public final o e(p pVar, List list, long j2) {
        return AbstractC0313b.d(this, a.i(j2), a.j(j2), a.g(j2), a.h(j2), pVar.l(this.f4659a.a()), pVar, list, new v[list.size()], list.size());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        if (!this.f4659a.equals(((s) obj).f4659a)) {
            return false;
        }
        e eVar = b.f1533p;
        return eVar.equals(eVar);
    }

    @Override // p018h0.n
    public final int f(g gVar, List list, int i2) {
        int iL = gVar.l(this.f4659a.a());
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
            int iG = mVar.g(i2);
            if (fC == 0.0f) {
                i3 += iG;
            } else if (fC > 0.0f) {
                f += fC;
                iMax = Math.max(iMax, Math.round(iG / fC));
            }
        }
        return ((list.size() - 1) * iL) + Math.round(iMax * f) + i3;
    }

    @Override // p018h0.n
    public final int g(g gVar, List list, int i2) {
        int iL = gVar.l(this.f4659a.a());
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
            int iL2 = mVar.L(i2);
            if (fC == 0.0f) {
                i3 += iL2;
            } else if (fC > 0.0f) {
                f += fC;
                iMax = Math.max(iMax, Math.round(iL2 / fC));
            }
        }
        return ((list.size() - 1) * iL) + Math.round(iMax * f) + i3;
    }

    @Override // p042r.A
    public final long h(int i2, int i3, int i4, boolean z2) {
        if (!z2) {
            return c.a(0, i4, i2, i3);
        }
        int iMin = Math.min(i2, 262142);
        int iMin2 = i3 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i3, 262142);
        int iJ = c.j(iMin2 == Integer.MAX_VALUE ? iMin : iMin2);
        return c.a(Math.min(iJ, 0), i4 != Integer.MAX_VALUE ? Math.min(iJ, i4) : Integer.MAX_VALUE, iMin, iMin2);
    }

    public final int hashCode() {
        return Float.hashCode(-1.0f) + (this.f4659a.hashCode() * 31);
    }

    @Override // p042r.A
    public final int i(v vVar) {
        return vVar.f2760d;
    }

    @Override // p042r.A
    public final int j(v vVar) {
        return vVar.f2761e;
    }

    public final String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.f4659a + ", horizontalAlignment=" + b.f1533p + ')';
    }
}
