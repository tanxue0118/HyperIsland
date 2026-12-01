package C;

/* JADX INFO: loaded from: classes.dex */
public final class D extends AbstractC0040u0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f277b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f278c;

    public D(S0 s2, v1.a aVar) {
        super(aVar);
        this.f278c = s2;
    }

    @Override // C.AbstractC0040u0
    public final C0042v0 a(Object obj) {
        switch (this.f277b) {
            case 0:
                return new C0042v0(this, obj, obj == null, null, true);
            default:
                return new C0042v0(this, obj, obj == null, (S0) this.f278c, true);
        }
    }

    @Override // C.AbstractC0040u0
    public a1 b() {
        switch (this.f277b) {
            case 0:
                return (E) this.f278c;
            default:
                return super.b();
        }
    }

    public D() {
        super(C0000a.f438g);
        this.f278c = new E();
    }
}
