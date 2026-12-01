package p030m;

/* JADX INFO: loaded from: classes.dex */
public interface N extends O {
    @Override // p030m.O
    default long a(p pVar, p pVar2, p pVar3) {
        return ((long) (l() + j())) * 1000000;
    }

    int j();

    int l();
}
