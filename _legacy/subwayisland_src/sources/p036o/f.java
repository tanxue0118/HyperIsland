package p036o;

import C.G;
import o1.a;
import p010d0.B;
import p010d0.j;
import p010d0.s;
import p025j1.l;
import p032m1.b;
import p035n1.d;
import p038p.A0;
import p1.h;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class f extends h implements e {
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f4122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ G f4123h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(G g2, d dVar) {
        super(dVar);
        this.f4123h = g2;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        f fVar = new f(this.f4123h, dVar);
        fVar.f4122g = obj;
        return fVar;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((f) b((B) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005c  */
    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        B b2;
        s sVar;
        a aVar = a.f4158d;
        int i2 = this.f;
        if (i2 != 0) {
            if (i2 == 1) {
                b2 = (B) this.f4122g;
                p000a.a.V(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p000a.a.V(obj);
            }
            sVar = (s) obj;
            if (sVar != null) {
                sVar.a();
            }
            return l.f3281a;
        }
        p000a.a.V(obj);
        b2 = (B) this.f4122g;
        this.f4122g = b2;
        this.f = 1;
        obj = b.b(b2, this);
        if (obj == aVar) {
            return aVar;
        }
        s sVar2 = (s) obj;
        sVar2.a();
        G g2 = this.f4123h;
        ((o) g2.f).f4146a.setValue(new m(sVar2.f2462c));
        this.f4122g = null;
        this.f = 2;
        obj = A0.c(b2, j.f2450e, this);
        if (obj == aVar) {
            return aVar;
        }
        sVar = (s) obj;
        if (sVar != null) {
            sVar.a();
        }
        return l.f3281a;
    }
}
