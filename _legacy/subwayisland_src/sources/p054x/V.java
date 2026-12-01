package p054x;

import o1.a;
import p010d0.D;
import p025j1.l;
import p032m1.b;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class V extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5230h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f5231i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ W f5232j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0350w f5233k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(W w2, C0350w c0350w, d dVar) {
        super(2, dVar);
        this.f5232j = w2;
        this.f5233k = c0350w;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        V v2 = new V(this.f5232j, this.f5233k, dVar);
        v2.f5231i = obj;
        return v2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((V) b((D) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f5230h;
        l lVar = l.f3281a;
        if (i2 == 0) {
            p000a.a.V(obj);
            D d2 = (D) this.f5231i;
            U u2 = new U(0, this.f5233k);
            this.f5230h = 1;
            Object objD = b.d(d2, new S(u2, null), this);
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
