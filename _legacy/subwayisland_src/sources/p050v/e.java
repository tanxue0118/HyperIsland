package p050v;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f4967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f4968e;
    public static final /* synthetic */ e[] f;

    /* JADX INFO: Fake field, exist only in values array */
    e EF0;

    static {
        e eVar = new e("Cursor", 0);
        e eVar2 = new e("SelectionStart", 1);
        f4967d = eVar2;
        e eVar3 = new e("SelectionEnd", 2);
        f4968e = eVar3;
        f = new e[]{eVar, eVar2, eVar3};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f.clone();
    }
}
