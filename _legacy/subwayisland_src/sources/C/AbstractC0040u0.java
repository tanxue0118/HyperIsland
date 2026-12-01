package C;

/* JADX INFO: renamed from: C.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0040u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0001a0 f540a;

    public AbstractC0040u0(v1.a aVar) {
        this.f540a = new C0001a0(aVar);
    }

    public abstract C0042v0 a(Object obj);

    public a1 b() {
        return this.f540a;
    }

    public final a1 c(C0042v0 c0042v0, a1 a1Var) {
        a1 z2;
        P p2;
        a1 a1Var2 = null;
        a1Var2 = null;
        a1Var2 = null;
        a1Var2 = null;
        a1Var2 = null;
        a1Var2 = null;
        if (a1Var instanceof P) {
            if (c0042v0.f545d) {
                p2 = (P) a1Var;
                p2.f395a.setValue(c0042v0.a());
            }
        } else if (a1Var instanceof Z0) {
            if ((c0042v0.f543b || c0042v0.f546e != null) && !c0042v0.f545d) {
                Z0 z3 = (Z0) a1Var;
                if (w1.i.a(c0042v0.a(), z3.f437a)) {
                    a1Var2 = z3;
                }
            }
        } else if (a1Var instanceof E) {
            c0042v0.getClass();
            ((E) a1Var).getClass();
        }
        if (a1Var2 != null) {
            a1Var2 = p2;
            return a1Var2;
        }
        if (c0042v0.f545d) {
            S0 s2 = c0042v0.f544c;
            if (s2 == null) {
                a1Var2 = p2;
                s2 = C0005c0.f448i;
            }
            a1Var2 = p2;
            z2 = new P(C0006d.E(c0042v0.f546e, s2));
        } else {
            a1Var2 = p2;
            z2 = new Z0(c0042v0.a());
        }
        return z2;
    }
}
