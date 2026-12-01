package p030m;

import C.C0003b0;
import F1.C0072t;
import F1.InterfaceC0075w;
import F1.V;
import N1.a;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import p025j1.l;
import p035n1.d;
import p035n1.g;
import p1.i;
import v1.c;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class A extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f3732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f3733i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public B f3734j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3735k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f3736l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f3737m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ B f3738n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ i f3739o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public A(int i2, B b2, c cVar, d dVar) {
        super(2, dVar);
        this.f3737m = i2;
        this.f3738n = b2;
        this.f3739o = (i) cVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [p1.i, v1.c] */
    @Override // p1.a
    public final d b(Object obj, d dVar) {
        A a2 = new A(this.f3737m, this.f3738n, this.f3739o, dVar);
        a2.f3736l = obj;
        return a2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((A) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [v1.c] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        z zVar;
        B b2;
        ?? r3;
        a aVar;
        B b3;
        Throwable th;
        z zVar2;
        a aVar2;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        o1.a aVar3 = o1.a.f4158d;
        ?? r2 = this.f3735k;
        try {
            try {
                if (r2 == 0) {
                    p000a.a.V(obj);
                    g gVarK = ((InterfaceC0075w) this.f3736l).y().k(C0072t.f843e);
                    w1.i.b(gVarK);
                    zVar = new z(this.f3737m, (V) gVarK);
                    loop2: while (true) {
                        b2 = this.f3738n;
                        AtomicReference atomicReference3 = b2.f3740a;
                        z zVar3 = (z) atomicReference3.get();
                        if (zVar3 != null && AbstractC0248g.a(zVar.f3865a, zVar3.f3865a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(zVar3, zVar)) {
                                if (zVar3 != null) {
                                    zVar3.f3866b.a(new C0003b0("Mutation interrupted", 4));
                                }
                                this.f3736l = zVar;
                                N1.d dVar = b2.f3741b;
                                this.f3732h = dVar;
                                i iVar = this.f3739o;
                                this.f3733i = iVar;
                                this.f3734j = b2;
                                this.f3735k = 1;
                                if (dVar.c(null, this) != aVar3) {
                                    r3 = iVar;
                                    aVar = dVar;
                                    break loop2;
                                }
                                return aVar3;
                            }
                        } while (atomicReference3.get() == zVar3);
                    }
                } else {
                    if (r2 != 1) {
                        if (r2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        b3 = (B) this.f3733i;
                        a aVar4 = this.f3732h;
                        zVar2 = (z) this.f3736l;
                        try {
                            p000a.a.V(obj);
                            aVar2 = aVar4;
                            atomicReference2 = b3.f3740a;
                            while (!atomicReference2.compareAndSet(zVar2, null) && atomicReference2.get() == zVar2) {
                            }
                            ((N1.d) aVar2).d(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = b3.f3740a;
                            while (!atomicReference.compareAndSet(zVar2, null)) {
                            }
                            throw th;
                        }
                    }
                    B b4 = this.f3734j;
                    c cVar = (c) this.f3733i;
                    a aVar5 = this.f3732h;
                    z zVar4 = (z) this.f3736l;
                    p000a.a.V(obj);
                    b2 = b4;
                    zVar = zVar4;
                    r3 = cVar;
                    aVar = aVar5;
                }
                this.f3736l = zVar;
                this.f3732h = aVar;
                this.f3733i = b2;
                this.f3734j = null;
                this.f3735k = 2;
                Object objJ = r3.j(this);
                if (objJ == aVar3) {
                    return aVar3;
                }
                b3 = b2;
                obj = objJ;
                zVar2 = zVar;
                aVar2 = aVar;
                atomicReference2 = b3.f3740a;
                while (!atomicReference2.compareAndSet(zVar2, null)) {
                }
                ((N1.d) aVar2).d(null);
                return obj;
            } catch (Throwable th3) {
                b3 = b2;
                th = th3;
                zVar2 = zVar;
                atomicReference = b3.f3740a;
                while (!atomicReference.compareAndSet(zVar2, null) && atomicReference.get() == zVar2) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            ((N1.d) r2).d(null);
            throw th4;
        }
    }
}
