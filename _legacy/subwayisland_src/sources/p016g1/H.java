package p016g1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final H f2590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final H f2591e;
    public static final /* synthetic */ H[] f;

    static {
        H h2 = new H("SUBWAY", 0);
        f2590d = h2;
        H h3 = new H("BUS", 1);
        f2591e = h3;
        f = new H[]{h2, h3};
    }

    public static H valueOf(String str) {
        return (H) Enum.valueOf(H.class, str);
    }

    public static H[] values() {
        return (H[]) f.clone();
    }

    public final String a() {
        return this == f2591e ? "公交" : "地铁";
    }
}
