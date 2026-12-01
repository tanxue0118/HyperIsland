package V0;

/* JADX INFO: loaded from: classes.dex */
public final class o implements n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1815e = -1;
    public int f = -1;

    public o(int i2) {
        this.f1814d = i2;
    }

    @Override // V0.n
    public final Object a() {
        return this;
    }

    @Override // V0.n
    public final boolean c(CharSequence charSequence, int i2, int i3, t tVar) {
        int i4 = this.f1814d;
        if (i2 > i4 || i4 >= i3) {
            return i3 <= i4;
        }
        this.f1815e = i2;
        this.f = i3;
        return false;
    }
}
