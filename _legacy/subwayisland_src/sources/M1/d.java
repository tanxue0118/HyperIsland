package M1;

/* JADX INFO: loaded from: classes.dex */
public final class d extends g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f1481g;

    static {
        int i2 = k.f1488c;
        int i3 = k.f1489d;
        long j2 = k.f1490e;
        String str = k.f1486a;
        d dVar = new d();
        dVar.f = new b(i2, i3, j2, str);
        f1481g = dVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // F1.AbstractC0071s
    public final String toString() {
        return "Dispatchers.Default";
    }
}
