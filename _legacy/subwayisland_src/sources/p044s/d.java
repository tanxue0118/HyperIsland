package p044s;

import F1.InterfaceC0075w;
import o1.a;
import p024j0.D;
import p024j0.X;
import p025j1.l;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class d extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4687h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f f4688i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ D f4689j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, D d2, p035n1.d dVar) {
        super(2, dVar);
        this.f4688i = fVar;
        this.f4689j = d2;
    }

    @Override // p1.a
    public final p035n1.d b(Object obj, p035n1.d dVar) {
        return new d(this.f4688i, this.f4689j, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((d) b((InterfaceC0075w) obj, (p035n1.d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a gVar;
        a aVar = a.f4158d;
        int i2 = this.f4687h;
        if (i2 == 0) {
            p000a.a.V(obj);
            f fVar = this.f4688i;
            if (fVar.f1557p) {
                if (fVar.f1546d.f1557p) {
                    gVar = (a) p000a.a.q(fVar, f.f4695s);
                    if (gVar == null) {
                        gVar = new g(fVar);
                    }
                } else {
                    gVar = null;
                }
                if (gVar != null) {
                    X xK = p000a.a.K(fVar);
                    this.f4687h = 1;
                    if (gVar.R(xK, this.f4689j, this) == aVar) {
                        return aVar;
                    }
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
