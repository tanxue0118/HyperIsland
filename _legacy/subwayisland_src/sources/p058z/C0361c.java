package p058z;

import F1.InterfaceC0075w;
import I1.v;
import M.t;
import o1.a;
import p025j1.l;
import p027k0.V0;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: renamed from: z.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0361c extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5589h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p040q.i f5590i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ t f5591j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0361c(p040q.i iVar, t tVar, d dVar) {
        super(2, dVar);
        this.f5590i = iVar;
        this.f5591j = tVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new C0361c(this.f5590i, this.f5591j, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0361c) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f5589h;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
            return l.f3281a;
        }
        p000a.a.V(obj);
        v vVar = this.f5590i.f4503a;
        V0 v2 = new V0(1, this.f5591j);
        this.f5589h = 1;
        v.j(vVar, v2, this);
        return aVar;
    }
}
