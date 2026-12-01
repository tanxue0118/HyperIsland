package p056y;

import F1.InterfaceC0075w;
import I1.n;
import I1.v;
import o1.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class g extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5423h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f5424i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p040q.i f5425j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0354a f5426k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(p040q.i iVar, C0354a c0354a, d dVar) {
        super(2, dVar);
        this.f5425j = iVar;
        this.f5426k = c0354a;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        g gVar = new g(this.f5425j, this.f5426k, dVar);
        gVar.f5424i = obj;
        return gVar;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((g) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f5423h;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
            return l.f3281a;
        }
        p000a.a.V(obj);
        InterfaceC0075w interfaceC0075w = (InterfaceC0075w) this.f5424i;
        v vVar = this.f5425j.f4503a;
        n nVar = new n(this.f5426k, 2, interfaceC0075w);
        this.f5423h = 1;
        v.j(vVar, nVar, this);
        return aVar;
    }
}
