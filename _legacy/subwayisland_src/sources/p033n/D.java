package p033n;

import F1.AbstractC0077y;
import O.n;
import V.q;
import X.b;
import X.d;
import X.f;
import p024j0.B;
import p024j0.InterfaceC0176k;
import p040q.i;

/* JADX INFO: loaded from: classes.dex */
public final class D extends n implements InterfaceC0176k {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final i f3881q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3882r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3883s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3884t;

    public D(i iVar) {
        this.f3881q = iVar;
    }

    @Override // p024j0.InterfaceC0176k
    public final void b(B b2) {
        b2.b();
        boolean z2 = this.f3882r;
        b bVar = b2.f3029d;
        if (z2) {
            b2.r(q.b(0.3f, q.f1770b), 0L, (58 & 4) != 0 ? d.g0(b2.a(), 0L) : bVar.a(), 1.0f, f.f1934b, null, (58 & 64) != 0 ? 3 : 0);
        } else if (this.f3883s || this.f3884t) {
            b2.r(q.b(0.1f, q.f1770b), 0L, (58 & 4) != 0 ? d.g0(b2.a(), 0L) : bVar.a(), 1.0f, f.f1934b, null, (58 & 64) != 0 ? 3 : 0);
        }
    }

    @Override // O.n
    public final void o0() {
        AbstractC0077y.o(k0(), null, 0, new C(this, null), 3);
    }
}
