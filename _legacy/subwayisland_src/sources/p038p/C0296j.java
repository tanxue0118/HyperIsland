package p038p;

import F1.AbstractC0077y;
import F1.InterfaceC0075w;
import F1.V;
import java.util.concurrent.CancellationException;
import o1.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: renamed from: p.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0296j extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4324h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f4325i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0297k f4326j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ E0 f4327k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0288d f4328l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0296j(C0297k c0297k, E0 e2, InterfaceC0288d interfaceC0288d, d dVar) {
        super(2, dVar);
        this.f4326j = c0297k;
        this.f4327k = e2;
        this.f4328l = interfaceC0288d;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        C0296j c0296j = new C0296j(this.f4326j, this.f4327k, this.f4328l, dVar);
        c0296j.f4325i = obj;
        return c0296j;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0296j) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f4324h;
        C0297k c0297k = this.f4326j;
        try {
            try {
                if (i2 == 0) {
                    p000a.a.V(obj);
                    V vH = AbstractC0077y.h(((InterfaceC0075w) this.f4325i).y());
                    c0297k.f4338z = true;
                    q0 q0Var = c0297k.f4330r;
                    C0295i c0295i = new C0295i(this.f4327k, c0297k, this.f4328l, vH, null);
                    this.f4324h = 1;
                    if (q0Var.e(1, c0295i, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p000a.a.V(obj);
                }
                c0297k.f4333u.e();
                c0297k.f4338z = false;
                c0297k.f4333u.b(null);
                c0297k.f4336x = false;
                return l.f3281a;
            } catch (CancellationException e2) {
                throw e2;
            }
        } catch (Throwable th) {
            c0297k.f4338z = false;
            c0297k.f4333u.b(null);
            c0297k.f4336x = false;
            throw th;
        }
    }
}
