package p1;

/* JADX INFO: loaded from: classes.dex */
public final class b implements p035n1.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f4493d = new b();

    @Override // p035n1.d
    public final void e(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    public final String toString() {
        return "This continuation is already complete";
    }

    @Override // p035n1.d
    public final p035n1.i w() {
        throw new IllegalStateException("This continuation is already complete");
    }
}
