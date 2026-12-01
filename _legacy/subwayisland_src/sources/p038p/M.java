package p038p;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final M f4233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final M f4234e;
    public static final /* synthetic */ M[] f;

    static {
        M m2 = new M("Vertical", 0);
        f4233d = m2;
        M m3 = new M("Horizontal", 1);
        f4234e = m3;
        f = new M[]{m2, m3};
    }

    public static M valueOf(String str) {
        return (M) Enum.valueOf(M.class, str);
    }

    public static M[] values() {
        return (M[]) f.clone();
    }
}
