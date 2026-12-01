package F1;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends C0059f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0064k f795l;

    public a0(p035n1.d dVar, C0064k c0064k) {
        super(1, dVar);
        this.f795l = c0064k;
    }

    @Override // F1.C0059f
    public final String B() {
        return "AwaitContinuation";
    }

    @Override // F1.C0059f
    public final Throwable o(e0 e0Var) {
        Throwable thD;
        Object objQ = this.f795l.Q();
        if (!(objQ instanceof c0) || (thD = ((c0) objQ).d()) == null) {
            return objQ instanceof C0066m ? ((C0066m) objQ).f830a : e0Var.i();
        }
        return thD;
    }
}
