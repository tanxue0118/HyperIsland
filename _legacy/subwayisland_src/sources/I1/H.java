package I1;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class H extends J1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1125a = AtomicReferenceFieldUpdater.newUpdater(H.class, Object.class, "_state");
    private volatile Object _state;

    @Override // J1.d
    public final boolean a(J1.b bVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1125a;
        if (atomicReferenceFieldUpdater.get(this) != null) {
            return false;
        }
        atomicReferenceFieldUpdater.set(this, w.f1199b);
        return true;
    }

    @Override // J1.d
    public final p035n1.d[] b(J1.b bVar) {
        f1125a.set(this, null);
        return J1.c.f1233a;
    }
}
