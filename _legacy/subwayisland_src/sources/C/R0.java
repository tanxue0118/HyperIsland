package C;

/* JADX INFO: loaded from: classes.dex */
public final class R0 extends M.B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f401c;

    public R0(Object obj) {
        this.f401c = obj;
    }

    @Override // M.B
    public final void a(M.B b2) {
        w1.i.c(b2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
        this.f401c = ((R0) b2).f401c;
    }

    @Override // M.B
    public final M.B b() {
        return new R0(this.f401c);
    }
}
