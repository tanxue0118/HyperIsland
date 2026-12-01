package H;

/* JADX INFO: loaded from: classes.dex */
public final class p extends o {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f911g;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f911g) {
            case 0:
                int i2 = this.f;
                this.f = i2 + 2;
                Object[] objArr = this.f909d;
                return new a(objArr[i2], objArr[i2 + 1]);
            case 1:
                int i3 = this.f;
                this.f = i3 + 2;
                return this.f909d[i3];
            default:
                int i4 = this.f;
                this.f = i4 + 2;
                return this.f909d[i4 + 1];
        }
    }
}
