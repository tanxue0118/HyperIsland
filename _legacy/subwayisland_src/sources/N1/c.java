package N1;

import F1.C0059f;
import F1.InterfaceC0058e;
import F1.t0;
import K1.s;
import K1.u;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p025j1.l;

/* JADX INFO: loaded from: classes.dex */
public final class c implements InterfaceC0058e, t0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0059f f1502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f1503e;
    public final /* synthetic */ d f;

    public c(d dVar, C0059f c0059f, Object obj) {
        this.f = dVar;
        this.f1502d = c0059f;
        this.f1503e = obj;
    }

    @Override // F1.InterfaceC0058e
    public final boolean A(Throwable th) {
        return this.f1502d.A(th);
    }

    @Override // F1.t0
    public final void a(s sVar, int i2) throws IllegalAccessException, InvocationTargetException {
        this.f1502d.a(sVar, i2);
    }

    @Override // p035n1.d
    public final void e(Object obj) throws IllegalAccessException, InvocationTargetException {
        this.f1502d.e(obj);
    }

    @Override // F1.InterfaceC0058e
    public final void h(Object obj, v1.c cVar) throws IllegalAccessException, InvocationTargetException {
        l lVar = l.f3281a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d.f1504g;
        d dVar = this.f;
        atomicReferenceFieldUpdater.set(dVar, this.f1503e);
        this.f1502d.h(lVar, new b(dVar, this, 0));
    }

    @Override // F1.InterfaceC0058e
    public final u u(Object obj, v1.c cVar) {
        d dVar = this.f;
        b bVar = new b(dVar, this, 1);
        u uVarU = this.f1502d.u((l) obj, bVar);
        if (uVarU != null) {
            d.f1504g.set(dVar, this.f1503e);
        }
        return uVarU;
    }

    @Override // p035n1.d
    public final p035n1.i w() {
        return this.f1502d.f817h;
    }

    @Override // F1.InterfaceC0058e
    public final void z(Object obj) {
        this.f1502d.z(obj);
    }
}
