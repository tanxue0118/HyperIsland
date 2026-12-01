package p033n;

import F1.InterfaceC0075w;
import o1.a;
import p025j1.l;
import p035n1.d;
import p040q.f;
import p1.i;
import v1.e;

/* JADX INFO: renamed from: n.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0257a extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3943h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p040q.i f3944i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ f f3945j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0257a(p040q.i iVar, f fVar, d dVar) {
        super(2, dVar);
        this.f3944i = iVar;
        this.f3945j = fVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new C0257a(this.f3944i, this.f3945j, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0257a) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f3943h;
        if (i2 == 0) {
            p000a.a.V(obj);
            this.f3943h = 1;
            if (this.f3944i.a(this.f3945j, this) == aVar) {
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
