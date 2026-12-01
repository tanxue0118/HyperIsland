package I1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y f1203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y f1204e;
    public static final y f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ y[] f1205g;

    static {
        y yVar = new y("START", 0);
        f1203d = yVar;
        y yVar2 = new y("STOP", 1);
        f1204e = yVar2;
        y yVar3 = new y("STOP_AND_RESET_REPLAY_CACHE", 2);
        f = yVar3;
        f1205g = new y[]{yVar, yVar2, yVar3};
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) f1205g.clone();
    }
}
