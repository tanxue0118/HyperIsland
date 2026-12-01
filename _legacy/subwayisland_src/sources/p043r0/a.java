package p043r0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f4677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f4678e;
    public static final /* synthetic */ a[] f;

    static {
        a aVar = new a("On", 0);
        f4677d = aVar;
        a aVar2 = new a("Off", 1);
        f4678e = aVar2;
        f = new a[]{aVar, aVar2, new a("Indeterminate", 2)};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f.clone();
    }
}
