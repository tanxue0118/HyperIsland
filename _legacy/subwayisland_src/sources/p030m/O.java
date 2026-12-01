package p030m;

/* JADX INFO: loaded from: classes.dex */
public interface O {
    long a(p pVar, p pVar2, p pVar3);

    default void c() {
    }

    default p e(p pVar, p pVar2, p pVar3) {
        return g(a(pVar, pVar2, pVar3), pVar, pVar2, pVar3);
    }

    p g(long j2, p pVar, p pVar2, p pVar3);

    p i(long j2, p pVar, p pVar2, p pVar3);
}
