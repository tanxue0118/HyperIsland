package F1;

/* JADX INFO: loaded from: classes.dex */
public final class H implements Q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f775d;

    public H(boolean z2) {
        this.f775d = z2;
    }

    @Override // F1.Q
    public final boolean b() {
        return this.f775d;
    }

    @Override // F1.Q
    public final g0 c() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.f775d ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
