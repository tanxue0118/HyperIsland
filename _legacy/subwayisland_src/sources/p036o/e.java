package p036o;

import C.G;
import o1.a;
import p010d0.D;
import p025j1.l;
import p032m1.b;
import p035n1.d;
import p1.i;

/* JADX INFO: loaded from: classes.dex */
public final class e extends i implements v1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4119h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f4120i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ o f4121j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(o oVar, d dVar) {
        super(2, dVar);
        this.f4121j = oVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        e eVar = new e(this.f4121j, dVar);
        eVar.f4120i = obj;
        return eVar;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((e) b((D) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f4119h;
        l lVar = l.f3281a;
        if (i2 == 0) {
            p000a.a.V(obj);
            D d2 = (D) this.f4120i;
            G g2 = new G(24, this.f4121j);
            this.f4119h = 1;
            Object objD = b.d(d2, new f(g2, null), this);
            if (objD != aVar) {
                objD = lVar;
            }
            if (objD == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
        }
        return lVar;
    }
}
