package p033n;

import C.C0003b0;
import F1.C0072t;
import F1.InterfaceC0075w;
import F1.V;
import N1.a;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import p025j1.l;
import p030m.AbstractC0248g;
import p035n1.d;
import p035n1.g;
import p038p.C0299m;
import p038p.C0301o;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f3957h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f3958i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C0301o f3959j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d0 f3960k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3961l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f3962m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f3963n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ d0 f3964o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0299m f3965p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0301o f3966q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(int i2, d0 d0Var, C0299m c0299m, C0301o c0301o, d dVar) {
        super(2, dVar);
        this.f3963n = i2;
        this.f3964o = d0Var;
        this.f3965p = c0299m;
        this.f3966q = c0301o;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        c0 c0Var = new c0(this.f3963n, this.f3964o, this.f3965p, this.f3966q, dVar);
        c0Var.f3962m = obj;
        return c0Var;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((c0) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        b0 b0Var;
        d0 d0Var;
        e eVar;
        C0301o c0301o;
        a aVar;
        d0 d0Var2;
        Throwable th;
        b0 b0Var2;
        a aVar2;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        o1.a aVar3 = o1.a.f4158d;
        ?? r2 = this.f3961l;
        try {
            try {
                if (r2 == 0) {
                    p000a.a.V(obj);
                    g gVarK = ((InterfaceC0075w) this.f3962m).y().k(C0072t.f843e);
                    w1.i.b(gVarK);
                    b0Var = new b0(this.f3963n, (V) gVarK);
                    loop2: while (true) {
                        d0Var = this.f3964o;
                        AtomicReference atomicReference3 = d0Var.f3974a;
                        b0 b0Var3 = (b0) atomicReference3.get();
                        if (b0Var3 != null && AbstractC0248g.a(b0Var.f3950a, b0Var3.f3950a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(b0Var3, b0Var)) {
                                if (b0Var3 != null) {
                                    b0Var3.f3951b.a(new C0003b0("Mutation interrupted", 5));
                                }
                                this.f3962m = b0Var;
                                N1.d dVar = d0Var.f3975b;
                                this.f3957h = dVar;
                                eVar = this.f3965p;
                                this.f3958i = eVar;
                                C0301o c0301o2 = this.f3966q;
                                this.f3959j = c0301o2;
                                this.f3960k = d0Var;
                                this.f3961l = 1;
                                if (dVar.c(null, this) != aVar3) {
                                    c0301o = c0301o2;
                                    aVar = dVar;
                                    break loop2;
                                }
                                return aVar3;
                            }
                        } while (atomicReference3.get() == b0Var3);
                    }
                } else {
                    if (r2 != 1) {
                        if (r2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        d0Var2 = (d0) this.f3958i;
                        a aVar4 = this.f3957h;
                        b0Var2 = (b0) this.f3962m;
                        try {
                            p000a.a.V(obj);
                            aVar2 = aVar4;
                            atomicReference2 = d0Var2.f3974a;
                            while (!atomicReference2.compareAndSet(b0Var2, null) && atomicReference2.get() == b0Var2) {
                            }
                            ((N1.d) aVar2).d(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = d0Var2.f3974a;
                            while (!atomicReference.compareAndSet(b0Var2, null)) {
                            }
                            throw th;
                        }
                    }
                    d0 d0Var3 = this.f3960k;
                    c0301o = this.f3959j;
                    e eVar2 = (e) this.f3958i;
                    a aVar5 = this.f3957h;
                    b0 b0Var4 = (b0) this.f3962m;
                    p000a.a.V(obj);
                    d0Var = d0Var3;
                    b0Var = b0Var4;
                    eVar = eVar2;
                    aVar = aVar5;
                }
                this.f3962m = b0Var;
                this.f3957h = aVar;
                this.f3958i = d0Var;
                this.f3959j = null;
                this.f3960k = null;
                this.f3961l = 2;
                Object objG = eVar.g(c0301o, this);
                if (objG == aVar3) {
                    return aVar3;
                }
                d0Var2 = d0Var;
                obj = objG;
                b0Var2 = b0Var;
                aVar2 = aVar;
                atomicReference2 = d0Var2.f3974a;
                while (!atomicReference2.compareAndSet(b0Var2, null)) {
                }
                ((N1.d) aVar2).d(null);
                return obj;
            } catch (Throwable th3) {
                d0Var2 = d0Var;
                th = th3;
                b0Var2 = b0Var;
                atomicReference = d0Var2.f3974a;
                while (!atomicReference.compareAndSet(b0Var2, null) && atomicReference.get() == b0Var2) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            ((N1.d) r2).d(null);
            throw th4;
        }
    }
}
