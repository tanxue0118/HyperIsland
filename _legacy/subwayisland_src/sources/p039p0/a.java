package p039p0;

import F1.InterfaceC0075w;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class a extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4449h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f f4450i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Runnable f4451j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(f fVar, Runnable runnable, d dVar) {
        super(2, dVar);
        this.f4450i = fVar;
        this.f4451j = runnable;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new a(this.f4450i, this.f4451j, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((a) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        o1.a aVar = o1.a.f4158d;
        int i2 = this.f4449h;
        l lVar = l.f3281a;
        f fVar = this.f4450i;
        if (i2 == 0) {
            p000a.a.V(obj);
            j jVar = fVar.f4476e;
            this.f4449h = 1;
            Object objA = jVar.a(0.0f - jVar.f4485c, this);
            if (objA != aVar) {
                objA = lVar;
            }
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
        }
        l lVar2 = fVar.f4474c;
        lVar2.f4487a.setValue(Boolean.FALSE);
        this.f4451j.run();
        return lVar;
    }
}
