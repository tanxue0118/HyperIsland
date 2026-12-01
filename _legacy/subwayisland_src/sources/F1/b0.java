package F1;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends Z {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e0 f797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c0 f798i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0063j f799j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f800k;

    public b0(e0 e0Var, c0 c0Var, C0063j c0063j, Object obj) {
        this.f797h = e0Var;
        this.f798i = c0Var;
        this.f799j = c0063j;
        this.f800k = obj;
    }

    @Override // v1.c
    public final /* bridge */ /* synthetic */ Object j(Object obj) {
        p((Throwable) obj);
        return p025j1.l.f3281a;
    }

    @Override // F1.Z
    public final void p(Throwable th) {
        C0063j c0063j = this.f799j;
        e0 e0Var = this.f797h;
        e0Var.getClass();
        C0063j c0063jW = e0.W(c0063j);
        c0 c0Var = this.f798i;
        Object obj = this.f800k;
        if (c0063jW != null) {
            while (AbstractC0077y.k(c0063jW.f823h, false, new b0(e0Var, c0Var, c0063jW, obj), 1) == i0.f822d) {
                c0063jW = e0.W(c0063jW);
                if (c0063jW == null) {
                }
            }
            return;
        }
        e0Var.C(e0Var.L(c0Var, obj));
    }
}
