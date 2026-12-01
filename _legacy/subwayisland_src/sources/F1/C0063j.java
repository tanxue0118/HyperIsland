package F1;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: F1.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0063j extends X implements InterfaceC0062i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e0 f823h;

    public C0063j(e0 e0Var) {
        this.f823h = e0Var;
    }

    @Override // F1.InterfaceC0062i
    public final boolean e(Throwable th) {
        return o().I(th);
    }

    @Override // v1.c
    public final /* bridge */ /* synthetic */ Object j(Object obj) throws IllegalAccessException, InvocationTargetException {
        p((Throwable) obj);
        return p025j1.l.f3281a;
    }

    @Override // F1.Z
    public final void p(Throwable th) throws IllegalAccessException, InvocationTargetException {
        this.f823h.E(o());
    }
}
