package p033n;

import F1.InterfaceC0075w;
import o1.a;
import p025j1.l;
import p035n1.d;
import p040q.k;
import p1.i;
import v1.e;

/* JADX INFO: renamed from: n.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0261e extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3976h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0281z f3977i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ k f3978j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0261e(C0281z c0281z, k kVar, d dVar) {
        super(2, dVar);
        this.f3977i = c0281z;
        this.f3978j = kVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new C0261e(this.f3977i, this.f3978j, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0261e) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f3976h;
        if (i2 == 0) {
            p000a.a.V(obj);
            p040q.i iVar = this.f3977i.f4079s;
            if (iVar != null) {
                this.f3976h = 1;
                if (iVar.a(this.f3978j, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
        }
        return l.f3281a;
    }
}
