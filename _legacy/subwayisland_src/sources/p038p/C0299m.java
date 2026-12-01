package p038p;

import C.C0029o0;
import o1.a;
import p025j1.l;
import p031m0.b;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: renamed from: p.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0299m extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4351h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f4352i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ b f4353j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p0 f4354k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0299m(b bVar, p0 p0Var, d dVar) {
        super(2, dVar);
        this.f4353j = bVar;
        this.f4354k = p0Var;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        C0299m c0299m = new C0299m(this.f4353j, this.f4354k, dVar);
        c0299m.f4352i = obj;
        return c0299m;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0299m) b((Q) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f4351h;
        b bVar = this.f4353j;
        try {
            if (i2 == 0) {
                p000a.a.V(obj);
                Q q2 = (Q) this.f4352i;
                ((C0029o0) bVar.f3871d).setValue(Boolean.TRUE);
                p0 p0Var = this.f4354k;
                this.f4351h = 1;
                if (p0Var.g(q2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p000a.a.V(obj);
            }
            ((C0029o0) bVar.f3871d).setValue(Boolean.FALSE);
            return l.f3281a;
        } catch (Throwable th) {
            ((C0029o0) bVar.f3871d).setValue(Boolean.FALSE);
            throw th;
        }
    }
}
