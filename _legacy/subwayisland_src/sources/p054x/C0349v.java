package p054x;

import F1.AbstractC0077y;
import o1.a;
import p010d0.D;
import p025j1.l;
import p035n1.d;
import p050v.q;
import p1.i;
import v1.e;

/* JADX INFO: renamed from: x.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0349v extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5348h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f5349i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ q f5350j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0349v(q qVar, d dVar) {
        super(2, dVar);
        this.f5350j = qVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        C0349v c0349v = new C0349v(this.f5350j, dVar);
        c0349v.f5349i = obj;
        return c0349v;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0349v) b((D) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f5348h;
        l lVar = l.f3281a;
        if (i2 == 0) {
            p000a.a.V(obj);
            D d2 = (D) this.f5349i;
            this.f5348h = 1;
            Object objC = AbstractC0077y.c(new p050v.l(d2, this.f5350j, null), this);
            if (objC != aVar) {
                objC = lVar;
            }
            if (objC == aVar) {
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
