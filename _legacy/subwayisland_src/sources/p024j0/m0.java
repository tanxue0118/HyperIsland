package p024j0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m0 f3213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m0 f3214e;
    public static final m0 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ m0[] f3215g;

    static {
        m0 m0Var = new m0("ContinueTraversal", 0);
        f3213d = m0Var;
        m0 m0Var2 = new m0("SkipSubtreeAndContinueTraversal", 1);
        f3214e = m0Var2;
        m0 m0Var3 = new m0("CancelTraversal", 2);
        f = m0Var3;
        f3215g = new m0[]{m0Var, m0Var2, m0Var3};
    }

    public static m0 valueOf(String str) {
        return (m0) Enum.valueOf(m0.class, str);
    }

    public static m0[] values() {
        return (m0[]) f3215g.clone();
    }
}
