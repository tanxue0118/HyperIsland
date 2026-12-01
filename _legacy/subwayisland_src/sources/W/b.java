package W;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f1848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f1849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f1850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f1851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f1852e = 0;

    static {
        long j2 = 3;
        long j3 = j2 << 32;
        f1848a = (((long) 0) & 4294967295L) | j3;
        f1849b = (((long) 1) & 4294967295L) | j3;
        f1850c = j3 | (((long) 2) & 4294967295L);
        f1851d = (j2 & 4294967295L) | (((long) 4) << 32);
    }

    public static final boolean a(long j2, long j3) {
        return j2 == j3;
    }

    public static String b(long j2) {
        if (a(j2, f1848a)) {
            return "Rgb";
        }
        if (a(j2, f1849b)) {
            return "Xyz";
        }
        if (a(j2, f1850c)) {
            return "Lab";
        }
        return a(j2, f1851d) ? "Cmyk" : "Unknown";
    }
}
