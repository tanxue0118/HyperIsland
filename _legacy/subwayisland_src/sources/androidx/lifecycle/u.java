package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EnumC0122o f2262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f2263b;

    public final void a(t tVar, EnumC0121n enumC0121n) {
        EnumC0122o enumC0122oA = enumC0121n.a();
        EnumC0122o enumC0122o = this.f2262a;
        w1.i.e(enumC0122o, "state1");
        if (enumC0122oA.compareTo(enumC0122o) < 0) {
            enumC0122o = enumC0122oA;
        }
        this.f2262a = enumC0122o;
        this.f2263b.d(tVar, enumC0121n);
        this.f2262a = enumC0122oA;
    }
}
