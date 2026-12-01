package p054x;

import M.x;
import o1.a;
import p010d0.B;
import p010d0.s;
import p025j1.l;
import p035n1.d;
import p052w.i;
import p052w.j;
import p1.h;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class D extends h implements e {
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f5175g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j f5176h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ x f5177i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ i f5178j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(j jVar, x xVar, i iVar, d dVar) {
        super(dVar);
        this.f5176h = jVar;
        this.f5177i = xVar;
        this.f5178j = iVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        D d2 = new D(this.f5176h, this.f5177i, this.f5178j, dVar);
        d2.f5175g = obj;
        return d2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((D) b((B) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x0080 A[RETURN] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object, java.util.List] */
    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        B b2;
        a aVar = a.f4158d;
        int i2 = this.f;
        if (i2 != 0) {
            if (i2 == 1) {
                b2 = (B) this.f5175g;
                p000a.a.V(obj);
            } else {
                if (i2 != 2 && i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p000a.a.V(obj);
            }
            return l.f3281a;
        }
        p000a.a.V(obj);
        b2 = (B) this.f5175g;
        this.f5175g = b2;
        this.f = 1;
        obj = Y.h(b2, this);
        if (obj == aVar) {
            return aVar;
        }
        p010d0.i iVar = (p010d0.i) obj;
        if (Y.s(iVar) && (iVar.f2447c & 33) != 0) {
            ?? r2 = iVar.f2445a;
            int size = r2.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    this.f5175g = null;
                    this.f = 2;
                    if (Y.j(b2, this.f5176h, this.f5177i, iVar, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (((s) r2.get(i3)).b()) {
                        break;
                    }
                    i3++;
                }
            }
            if (!Y.s(iVar)) {
                this.f5175g = null;
                this.f = 3;
                if (Y.k(b2, this.f5178j, iVar, this) == aVar) {
                    return aVar;
                }
            }
        } else if (!Y.s(iVar)) {
            this.f5175g = null;
            this.f = 3;
            if (Y.k(b2, this.f5178j, iVar, this) == aVar) {
                return aVar;
            }
        }
        return l.f3281a;
    }
}
