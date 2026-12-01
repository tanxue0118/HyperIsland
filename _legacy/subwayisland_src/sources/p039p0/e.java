package p039p0;

import U.c;
import o1.a;
import p025j1.l;
import p035n1.d;
import p041q0.f;
import p041q0.g;
import p041q0.o;
import p1.i;

/* JADX INFO: loaded from: classes.dex */
public final class e extends i implements v1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4469i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ float f4470j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ f f4471k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, d dVar) {
        super(2, dVar);
        this.f4471k = fVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        e eVar = new e(this.f4471k, dVar);
        eVar.f4470j = ((Number) obj).floatValue();
        return eVar;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((e) b(Float.valueOf(((Number) obj).floatValue()), (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        boolean z2;
        a aVar = a.f4158d;
        int i2 = this.f4469i;
        if (i2 == 0) {
            p000a.a.V(obj);
            float f = this.f4470j;
            f fVar = this.f4471k;
            Object obj2 = fVar.f4472a.f4550d.f4542d.get(g.f4522e);
            if (obj2 == null) {
                obj2 = null;
            }
            v1.e eVar = (v1.e) obj2;
            if (eVar == null) {
                p000a.a.U("Required value was null.");
                throw null;
            }
            boolean z3 = ((f) fVar.f4472a.f4550d.b(o.f4584p)).f4517c;
            if (z3) {
                f = -f;
            }
            c cVar = new c(p000a.a.b(0.0f, f));
            this.f4468h = z3;
            this.f4469i = 1;
            obj = eVar.g(cVar, this);
            if (obj == aVar) {
                return aVar;
            }
            z2 = z3;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = this.f4468h;
            p000a.a.V(obj);
        }
        long j2 = ((c) obj).f1681a;
        return new Float(z2 ? -c.e(j2) : c.e(j2));
    }
}
