package C;

/* JADX INFO: renamed from: C.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0042v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0040u0 f542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final S0 f544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f546e;
    public boolean f = true;

    public C0042v0(AbstractC0040u0 abstractC0040u0, Object obj, boolean z2, S0 s2, boolean z3) {
        this.f542a = abstractC0040u0;
        this.f543b = z2;
        this.f544c = s2;
        this.f545d = z3;
        this.f546e = obj;
    }

    public final Object a() {
        if (this.f543b) {
            return null;
        }
        Object obj = this.f546e;
        if (obj != null) {
            return obj;
        }
        C0006d.t("Unexpected form of a provided value");
        throw null;
    }
}
