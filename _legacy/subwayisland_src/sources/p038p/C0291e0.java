package p038p;

import p000a.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: renamed from: p.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0291e0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f4282h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f4283i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0291e0(long j2, d dVar) {
        super(2, dVar);
        this.f4283i = j2;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        C0291e0 c0291e0 = new C0291e0(this.f4283i, dVar);
        c0291e0.f4282h = obj;
        return c0291e0;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) throws Throwable {
        C0291e0 c0291e0 = (C0291e0) b((n0) obj, (d) obj2);
        l lVar = l.f3281a;
        c0291e0.k(lVar);
        return lVar;
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a.V(obj);
        q0 q0Var = ((n0) this.f4282h).f4367a;
        q0.a(q0Var, q0Var.f4385h, this.f4283i, 1);
        return l.f3281a;
    }
}
