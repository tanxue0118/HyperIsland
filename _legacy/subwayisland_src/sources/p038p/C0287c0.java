package p038p;

import p000a.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: renamed from: p.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0287c0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f4274h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f4275i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0287c0(long j2, d dVar) {
        super(2, dVar);
        this.f4275i = j2;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        C0287c0 c0287c0 = new C0287c0(this.f4275i, dVar);
        c0287c0.f4274h = obj;
        return c0287c0;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) throws Throwable {
        C0287c0 c0287c0 = (C0287c0) b((n0) obj, (d) obj2);
        l lVar = l.f3281a;
        c0287c0.k(lVar);
        return lVar;
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a.V(obj);
        q0 q0Var = ((n0) this.f4274h).f4367a;
        q0.a(q0Var, q0Var.f4385h, this.f4275i, 1);
        return l.f3281a;
    }
}
