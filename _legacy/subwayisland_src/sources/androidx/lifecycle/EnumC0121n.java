package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.lifecycle.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0121n {
    private static final /* synthetic */ EnumC0121n[] $VALUES;
    public static final C0119l Companion;
    public static final EnumC0121n ON_ANY;
    public static final EnumC0121n ON_CREATE;
    public static final EnumC0121n ON_DESTROY;
    public static final EnumC0121n ON_PAUSE;
    public static final EnumC0121n ON_RESUME;
    public static final EnumC0121n ON_START;
    public static final EnumC0121n ON_STOP;

    static {
        EnumC0121n enumC0121n = new EnumC0121n("ON_CREATE", 0);
        ON_CREATE = enumC0121n;
        EnumC0121n enumC0121n2 = new EnumC0121n("ON_START", 1);
        ON_START = enumC0121n2;
        EnumC0121n enumC0121n3 = new EnumC0121n("ON_RESUME", 2);
        ON_RESUME = enumC0121n3;
        EnumC0121n enumC0121n4 = new EnumC0121n("ON_PAUSE", 3);
        ON_PAUSE = enumC0121n4;
        EnumC0121n enumC0121n5 = new EnumC0121n("ON_STOP", 4);
        ON_STOP = enumC0121n5;
        EnumC0121n enumC0121n6 = new EnumC0121n("ON_DESTROY", 5);
        ON_DESTROY = enumC0121n6;
        EnumC0121n enumC0121n7 = new EnumC0121n("ON_ANY", 6);
        ON_ANY = enumC0121n7;
        $VALUES = new EnumC0121n[]{enumC0121n, enumC0121n2, enumC0121n3, enumC0121n4, enumC0121n5, enumC0121n6, enumC0121n7};
        Companion = new C0119l();
    }

    public static EnumC0121n valueOf(String str) {
        return (EnumC0121n) Enum.valueOf(EnumC0121n.class, str);
    }

    public static EnumC0121n[] values() {
        return (EnumC0121n[]) $VALUES.clone();
    }

    public final EnumC0122o a() {
        switch (AbstractC0120m.f2255a[ordinal()]) {
            case 1:
            case 2:
                return EnumC0122o.f;
            case 3:
            case 4:
                return EnumC0122o.f2258g;
            case 5:
                return EnumC0122o.f2259h;
            case 6:
                return EnumC0122o.f2256d;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
