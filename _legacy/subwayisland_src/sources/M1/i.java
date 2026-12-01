package M1;

import p030m.N;
import p030m.p;

/* JADX INFO: loaded from: classes.dex */
public final class i implements N {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1485d;

    @Override // p030m.O
    public p g(long j2, p pVar, p pVar2, p pVar3) {
        return pVar3;
    }

    @Override // p030m.O
    public p i(long j2, p pVar, p pVar2, p pVar3) {
        return j2 < ((long) this.f1485d) * 1000000 ? pVar : pVar2;
    }

    @Override // p030m.N
    public int j() {
        return this.f1485d;
    }

    @Override // p030m.N
    public int l() {
        return 0;
    }
}
