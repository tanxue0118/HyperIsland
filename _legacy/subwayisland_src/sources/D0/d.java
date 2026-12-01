package D0;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f657c;

    static {
        a(0.0f);
        a(0.5f);
        f655a = 0.5f;
        a(-1.0f);
        f656b = -1.0f;
        a(1.0f);
        f657c = 1.0f;
    }

    public static void a(float f) {
        if ((0.0f > f || f > 1.0f) && f != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1");
        }
    }
}
