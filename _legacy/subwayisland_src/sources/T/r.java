package T;

import F1.C0068o;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r f1664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r f1665e;
    public static final r f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ r[] f1666g;

    static {
        r rVar = new r("Active", 0);
        f1664d = rVar;
        r rVar2 = new r("ActiveParent", 1);
        f1665e = rVar2;
        r rVar3 = new r("Captured", 2);
        r rVar4 = new r("Inactive", 3);
        f = rVar4;
        f1666g = new r[]{rVar, rVar2, rVar3, rVar4};
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f1666g.clone();
    }

    public final boolean a() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return true;
            }
            if (iOrdinal != 3) {
                throw new C0068o();
            }
        }
        return false;
    }
}
