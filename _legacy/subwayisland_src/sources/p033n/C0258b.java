package p033n;

import F1.InterfaceC0075w;
import o1.a;
import p025j1.l;
import p035n1.d;
import p040q.g;
import p1.i;
import v1.e;

/* JADX INFO: renamed from: n.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0258b extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3947h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p040q.i f3948i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ g f3949j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0258b(p040q.i iVar, g gVar, d dVar) {
        super(2, dVar);
        this.f3948i = iVar;
        this.f3949j = gVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new C0258b(this.f3948i, this.f3949j, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0258b) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f3947h;
        if (i2 == 0) {
            p000a.a.V(obj);
            this.f3947h = 1;
            if (this.f3948i.a(this.f3949j, this) == aVar) {
                return aVar;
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
