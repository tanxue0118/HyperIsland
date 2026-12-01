package F1;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends K1.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z f807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g0 f808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q f810e;

    public d0(Z z2, e0 e0Var, Q q2) {
        this.f809d = e0Var;
        this.f810e = q2;
        this.f807b = z2;
    }

    @Override // K1.b
    public final void b(Object obj, Object obj2) {
        K1.j jVar = (K1.j) obj;
        boolean z2 = obj2 == null;
        K1.j jVar2 = this.f807b;
        K1.j jVar3 = z2 ? jVar2 : this.f808c;
        if (jVar3 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = K1.j.f1321d;
            while (!atomicReferenceFieldUpdater.compareAndSet(jVar, this, jVar3)) {
                if (atomicReferenceFieldUpdater.get(jVar) != this) {
                    return;
                }
            }
            if (z2) {
                K1.j jVar4 = this.f808c;
                w1.i.b(jVar4);
                jVar2.k(jVar4);
            }
        }
    }

    @Override // K1.b
    public final K1.u c(Object obj) {
        if (this.f809d.Q() == this.f810e) {
            return null;
        }
        return K1.a.f1304e;
    }
}
