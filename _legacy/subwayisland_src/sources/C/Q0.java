package C;

/* JADX INFO: loaded from: classes.dex */
public final class Q0 extends M.B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f400c;

    public Q0(int i2) {
        this.f400c = i2;
    }

    @Override // M.B
    public final void a(M.B b2) {
        w1.i.c(b2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.f400c = ((Q0) b2).f400c;
    }

    @Override // M.B
    public final M.B b() {
        return new Q0(this.f400c);
    }
}
