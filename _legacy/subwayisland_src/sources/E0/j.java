package E0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f733e;
    public static final /* synthetic */ j[] f;

    static {
        j jVar = new j("Ltr", 0);
        f732d = jVar;
        j jVar2 = new j("Rtl", 1);
        f733e = jVar2;
        f = new j[]{jVar, jVar2};
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f.clone();
    }
}
