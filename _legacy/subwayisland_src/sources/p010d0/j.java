package p010d0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f2449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f2450e;
    public static final j f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ j[] f2451g;

    static {
        j jVar = new j("Initial", 0);
        f2449d = jVar;
        j jVar2 = new j("Main", 1);
        f2450e = jVar2;
        j jVar3 = new j("Final", 2);
        f = jVar3;
        f2451g = new j[]{jVar, jVar2, jVar3};
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f2451g.clone();
    }
}
