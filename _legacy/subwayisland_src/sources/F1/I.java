package F1;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class I extends J {
    public final C0059f f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ L f776g;

    public I(L l2, long j2, C0059f c0059f) {
        this.f776g = l2;
        this.f777d = j2;
        this.f778e = -1;
        this.f = c0059f;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, InvocationTargetException {
        this.f.E(this.f776g);
    }

    @Override // F1.J
    public final String toString() {
        return super.toString() + this.f;
    }
}
