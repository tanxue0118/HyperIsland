package p030m;

/* JADX INFO: renamed from: m.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0249h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0252k f3817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3818b;

    public C0249h(C0252k c0252k, int i2) {
        this.f3817a = c0252k;
        this.f3818b = i2;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("AnimationResult(endReason=");
        int i2 = this.f3818b;
        if (i2 != 1) {
            str = i2 != 2 ? "null" : "Finished";
        } else {
            str = "BoundReached";
        }
        sb.append(str);
        sb.append(", endState=");
        sb.append(this.f3817a);
        sb.append(')');
        return sb.toString();
    }
}
