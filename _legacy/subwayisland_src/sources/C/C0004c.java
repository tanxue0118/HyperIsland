package C;

/* JADX INFO: renamed from: C.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0004c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f444a;

    public C0004c(int i2) {
        this.f444a = i2;
    }

    public final boolean a() {
        return this.f444a != Integer.MIN_VALUE;
    }

    public final String toString() {
        return super.toString() + "{ location = " + this.f444a + " }";
    }
}
