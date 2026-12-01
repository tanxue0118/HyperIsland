package C;

/* JADX INFO: renamed from: C.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0022l extends IllegalStateException {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f473d;

    public C0022l(String str) {
        this.f473d = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f473d;
    }
}
