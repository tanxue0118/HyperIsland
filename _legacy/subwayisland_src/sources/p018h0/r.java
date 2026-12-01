package p018h0;

import E0.i;
import O.n;
import v1.c;

/* JADX INFO: loaded from: classes.dex */
public final class r extends n implements p024j0.r {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public c f2755q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f2756r;

    @Override // p024j0.r
    public final void T(long j2) {
        if (i.a(this.f2756r, j2)) {
            return;
        }
        this.f2755q.j(new i(j2));
        this.f2756r = j2;
    }

    @Override // O.n
    public final boolean l0() {
        return true;
    }
}
