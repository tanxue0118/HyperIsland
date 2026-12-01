package C;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: C.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0048y0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC0048y0 f584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC0048y0 f585e;
    public static final EnumC0048y0 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC0048y0 f586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC0048y0 f587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final EnumC0048y0 f588i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ EnumC0048y0[] f589j;

    static {
        EnumC0048y0 enumC0048y0 = new EnumC0048y0("ShutDown", 0);
        f584d = enumC0048y0;
        EnumC0048y0 enumC0048y1 = new EnumC0048y0("ShuttingDown", 1);
        f585e = enumC0048y1;
        EnumC0048y0 enumC0048y2 = new EnumC0048y0("Inactive", 2);
        f = enumC0048y2;
        EnumC0048y0 enumC0048y3 = new EnumC0048y0("InactivePendingWork", 3);
        f586g = enumC0048y3;
        EnumC0048y0 enumC0048y4 = new EnumC0048y0("Idle", 4);
        f587h = enumC0048y4;
        EnumC0048y0 enumC0048y5 = new EnumC0048y0("PendingWork", 5);
        f588i = enumC0048y5;
        f589j = new EnumC0048y0[]{enumC0048y0, enumC0048y1, enumC0048y2, enumC0048y3, enumC0048y4, enumC0048y5};
    }

    public static EnumC0048y0 valueOf(String str) {
        return (EnumC0048y0) Enum.valueOf(EnumC0048y0.class, str);
    }

    public static EnumC0048y0[] values() {
        return (EnumC0048y0[]) f589j.clone();
    }
}
