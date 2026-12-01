package p010d0;

import F1.AbstractC0077y;
import F1.C0059f;
import F1.InterfaceC0075w;
import o1.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class A extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2405h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f2406i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ B f2407j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(long j2, B b2, d dVar) {
        super(2, dVar);
        this.f2406i = j2;
        this.f2407j = b2;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new A(this.f2406i, this.f2407j, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((A) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        C0059f c0059f;
        a aVar = a.f4158d;
        int i2 = this.f2405h;
        long j2 = this.f2406i;
        if (i2 != 0) {
            if (i2 == 1) {
                p000a.a.V(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p000a.a.V(obj);
            }
            c0059f = this.f2407j.f;
            if (c0059f != null) {
                c0059f.e(p000a.a.k(new k(j2)));
            }
            return l.f3281a;
        }
        p000a.a.V(obj);
        this.f2405h = 1;
        if (AbstractC0077y.d(j2 - 1, this) == aVar) {
            return aVar;
        }
        this.f2405h = 2;
        if (AbstractC0077y.d(1L, this) == aVar) {
            return aVar;
        }
        c0059f = this.f2407j.f;
        if (c0059f != null) {
            c0059f.e(p000a.a.k(new k(j2)));
        }
        return l.f3281a;
    }
}
