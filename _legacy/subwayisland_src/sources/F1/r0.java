package F1;

/* JADX INFO: loaded from: classes.dex */
public final class r0 extends K1.r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ThreadLocal f839h;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public r0(p035n1.i iVar, p1.c cVar) {
        s0 s0Var = s0.f841d;
        super(cVar, iVar.k(s0Var) == null ? iVar.t(s0Var) : iVar);
        this.f839h = new ThreadLocal();
        if (cVar.w().k(p035n1.e.f4095d) instanceof AbstractC0071s) {
            return;
        }
        Object objM = K1.a.m(iVar, null);
        K1.a.g(iVar, objM);
        i0(iVar, objM);
    }

    @Override // K1.r, F1.e0
    public final void D(Object obj) {
        if (this.threadLocalIsSet) {
            p025j1.f fVar = (p025j1.f) this.f839h.get();
            if (fVar != null) {
                K1.a.g((p035n1.i) fVar.f3275d, fVar.f3276e);
            }
            this.f839h.remove();
        }
        Object objP = AbstractC0077y.p(obj);
        p035n1.d dVar = this.f1333g;
        p035n1.i iVarW = dVar.w();
        Object objM = K1.a.m(iVarW, null);
        r0 r0VarU = objM != K1.a.f ? AbstractC0077y.u(dVar, iVarW, objM) : null;
        try {
            this.f1333g.e(objP);
        } finally {
            if (r0VarU == null || r0VarU.h0()) {
                K1.a.g(iVarW, objM);
            }
        }
    }

    public final boolean h0() {
        boolean z2 = this.threadLocalIsSet && this.f839h.get() == null;
        this.f839h.remove();
        return !z2;
    }

    public final void i0(p035n1.i iVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f839h.set(new p025j1.f(iVar, obj));
    }
}
