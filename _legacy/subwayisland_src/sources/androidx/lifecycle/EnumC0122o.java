package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.lifecycle.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0122o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC0122o f2256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC0122o f2257e;
    public static final EnumC0122o f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC0122o f2258g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC0122o f2259h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ EnumC0122o[] f2260i;

    static {
        EnumC0122o enumC0122o = new EnumC0122o("DESTROYED", 0);
        f2256d = enumC0122o;
        EnumC0122o enumC0122o2 = new EnumC0122o("INITIALIZED", 1);
        f2257e = enumC0122o2;
        EnumC0122o enumC0122o3 = new EnumC0122o("CREATED", 2);
        f = enumC0122o3;
        EnumC0122o enumC0122o4 = new EnumC0122o("STARTED", 3);
        f2258g = enumC0122o4;
        EnumC0122o enumC0122o5 = new EnumC0122o("RESUMED", 4);
        f2259h = enumC0122o5;
        f2260i = new EnumC0122o[]{enumC0122o, enumC0122o2, enumC0122o3, enumC0122o4, enumC0122o5};
    }

    public static EnumC0122o valueOf(String str) {
        return (EnumC0122o) Enum.valueOf(EnumC0122o.class, str);
    }

    public static EnumC0122o[] values() {
        return (EnumC0122o[]) f2260i.clone();
    }
}
