package p033n;

import F1.InterfaceC0075w;
import o1.a;
import p025j1.l;
import p035n1.d;
import p040q.k;
import p1.i;
import v1.e;

/* JADX INFO: renamed from: n.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0262f extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3982h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0281z f3983i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ k f3984j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0262f(C0281z c0281z, k kVar, d dVar) {
        super(2, dVar);
        this.f3983i = c0281z;
        this.f3984j = kVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new C0262f(this.f3983i, this.f3984j, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0262f) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f3982h;
        if (i2 == 0) {
            p000a.a.V(obj);
            p040q.i iVar = this.f3983i.f4079s;
            if (iVar != null) {
                p040q.l lVar = new p040q.l(this.f3984j);
                this.f3982h = 1;
                if (iVar.a(lVar, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
        }
        return l.f3281a;
    }
}
