package D0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f662e;
    public static final /* synthetic */ f[] f;

    static {
        f fVar = new f("Ltr", 0);
        f661d = fVar;
        f fVar2 = new f("Rtl", 1);
        f662e = fVar2;
        f = new f[]{fVar, fVar2};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f.clone();
    }
}
