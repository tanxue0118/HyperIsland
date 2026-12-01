package C;

/* JADX INFO: loaded from: classes.dex */
public final class P0 extends M.B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f396c;

    public P0(float f) {
        this.f396c = f;
    }

    @Override // M.B
    public final void a(M.B b2) {
        w1.i.c(b2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.f396c = ((P0) b2).f396c;
    }

    @Override // M.B
    public final M.B b() {
        return new P0(this.f396c);
    }
}
