package M;

/* JADX INFO: loaded from: classes.dex */
public final class r extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public G.c f1428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1430e;

    public r(G.c cVar) {
        this.f1428c = cVar;
    }

    @Override // M.B
    public final void a(B b2) {
        synchronized (u.f1433a) {
            w1.i.c(b2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord.assign$lambda$0>");
            this.f1428c = ((r) b2).f1428c;
            this.f1429d = ((r) b2).f1429d;
            this.f1430e = ((r) b2).f1430e;
        }
    }

    @Override // M.B
    public final B b() {
        return new r(this.f1428c);
    }
}
