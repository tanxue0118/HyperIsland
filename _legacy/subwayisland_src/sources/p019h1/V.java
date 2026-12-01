package p019h1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V f2828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final V f2829e;
    public static final V f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ V[] f2830g;

    static {
        V v2 = new V("Ok", 0);
        f2828d = v2;
        V v3 = new V("Warn", 1);
        f2829e = v3;
        V v4 = new V("Unknown", 2);
        f = v4;
        f2830g = new V[]{v2, v3, v4};
    }

    public static V valueOf(String str) {
        return (V) Enum.valueOf(V.class, str);
    }

    public static V[] values() {
        return (V[]) f2830g.clone();
    }
}
