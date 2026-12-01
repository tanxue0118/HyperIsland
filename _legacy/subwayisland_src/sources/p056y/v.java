package p056y;

import F1.InterfaceC0075w;
import I1.n;
import o1.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class v extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5469h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f5470i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ w f5471j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar, d dVar) {
        super(2, dVar);
        this.f5471j = wVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        v vVar = new v(this.f5471j, dVar);
        vVar.f5470i = obj;
        return vVar;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((v) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f5469h;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
            return l.f3281a;
        }
        p000a.a.V(obj);
        InterfaceC0075w interfaceC0075w = (InterfaceC0075w) this.f5470i;
        w wVar = this.f5471j;
        I1.v vVar = wVar.f5472q.f4503a;
        n nVar = new n(wVar, 3, interfaceC0075w);
        this.f5469h = 1;
        I1.v.j(vVar, nVar, this);
        return aVar;
    }
}
