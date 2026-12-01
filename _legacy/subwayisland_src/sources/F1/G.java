package F1;

/* JADX INFO: loaded from: classes.dex */
public final class G implements j0, v1.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f774e;

    public /* synthetic */ G(int i2, Object obj) {
        this.f773d = i2;
        this.f774e = obj;
    }

    public final void a(Throwable th) {
        switch (this.f773d) {
            case 0:
                ((F) this.f774e).a();
                break;
            default:
                ((v1.c) this.f774e).j(th);
                break;
        }
    }

    @Override // v1.c
    public final /* bridge */ /* synthetic */ Object j(Object obj) {
        switch (this.f773d) {
            case 0:
                a((Throwable) obj);
                break;
            default:
                a((Throwable) obj);
                break;
        }
        return p025j1.l.f3281a;
    }

    public final String toString() {
        switch (this.f773d) {
            case 0:
                return "DisposeOnCancel[" + ((F) this.f774e) + ']';
            default:
                return "InvokeOnCancel[" + ((v1.c) this.f774e).getClass().getSimpleName() + '@' + AbstractC0077y.g(this) + ']';
        }
    }
}
