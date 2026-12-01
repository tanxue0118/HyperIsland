package H;

/* JADX INFO: loaded from: classes.dex */
public final class q extends o {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f912g;

    public q(g gVar) {
        this.f912g = gVar;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.f;
        this.f = i2 + 2;
        Object[] objArr = this.f909d;
        return new b(this.f912g, objArr[i2], objArr[i2 + 1]);
    }
}
