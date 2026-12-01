package F1;

/* JADX INFO: loaded from: classes.dex */
public abstract class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f769a;

    static {
        String property;
        G1.d dVar;
        int i2 = K1.v.f1338a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            M1.d dVar2 = E.f771a;
            G1.d dVar3 = K1.n.f1331a;
            G1.d dVar4 = dVar3.f882i;
            dVar = !(dVar3 instanceof B) ? RunnableC0078z.f854m : dVar3;
        } else {
            dVar = RunnableC0078z.f854m;
        }
        f769a = dVar;
    }
}
