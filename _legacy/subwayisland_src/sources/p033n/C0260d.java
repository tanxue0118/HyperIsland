package p033n;

import F1.AbstractC0077y;
import F1.InterfaceC0075w;
import F1.V;
import o1.a;
import p025j1.l;
import p035n1.d;
import p038p.P;
import p040q.h;
import p040q.j;
import p040q.k;
import p1.i;
import v1.e;

/* JADX INFO: renamed from: n.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0260d extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3967h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3968i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f3969j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ P f3970k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f3971l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p040q.i f3972m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0281z f3973n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0260d(P p2, long j2, p040q.i iVar, C0281z c0281z, d dVar) {
        super(2, dVar);
        this.f3970k = p2;
        this.f3971l = j2;
        this.f3972m = iVar;
        this.f3973n = c0281z;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        C0260d c0260d = new C0260d(this.f3970k, this.f3971l, this.f3972m, this.f3973n, dVar);
        c0260d.f3969j = obj;
        return c0260d;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0260d) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0094  */
    /* JADX WARN: Code duplicated, block: B:31:0x00aa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b7 A[RETURN] */
    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        V vO;
        Object objE;
        boolean z2;
        k kVar;
        p040q.l lVar;
        p040q.l lVar2;
        a aVar = a.f4158d;
        int i2 = this.f3968i;
        l lVar3 = l.f3281a;
        C0281z c0281z = this.f3973n;
        p040q.i iVar = this.f3972m;
        if (i2 != 0) {
            if (i2 == 1) {
                vO = (V) this.f3969j;
                p000a.a.V(obj);
                objE = obj;
            } else if (i2 == 2) {
                z2 = this.f3967h;
                p000a.a.V(obj);
                if (z2) {
                    kVar = new k(this.f3971l);
                    lVar = new p040q.l(kVar);
                    this.f3969j = lVar;
                    this.f3968i = 3;
                    if (iVar.a(kVar, this) == aVar) {
                        return aVar;
                    }
                    lVar2 = lVar;
                    this.f3969j = null;
                    this.f3968i = 4;
                    if (iVar.a(lVar2, this) == aVar) {
                        return aVar;
                    }
                }
            } else if (i2 == 3) {
                lVar2 = (p040q.l) this.f3969j;
                p000a.a.V(obj);
                this.f3969j = null;
                this.f3968i = 4;
                if (iVar.a(lVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i2 != 4 && i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p000a.a.V(obj);
            }
            c0281z.f4072C = null;
            return lVar3;
        }
        p000a.a.V(obj);
        vO = AbstractC0077y.o((InterfaceC0075w) this.f3969j, null, 0, new C0259c(this.f3973n, this.f3971l, this.f3972m, null), 3);
        this.f3969j = vO;
        this.f3968i = 1;
        objE = this.f3970k.e(this);
        if (objE == aVar) {
            return aVar;
        }
        boolean zBooleanValue = ((Boolean) objE).booleanValue();
        if (vO.b()) {
            this.f3969j = null;
            this.f3967h = zBooleanValue;
            this.f3968i = 2;
            vO.a(null);
            Object objJ = vO.j(this);
            if (objJ != aVar) {
                objJ = lVar3;
            }
            if (objJ == aVar) {
                return aVar;
            }
            z2 = zBooleanValue;
            if (z2) {
                kVar = new k(this.f3971l);
                lVar = new p040q.l(kVar);
                this.f3969j = lVar;
                this.f3968i = 3;
                if (iVar.a(kVar, this) == aVar) {
                    return aVar;
                }
                lVar2 = lVar;
                this.f3969j = null;
                this.f3968i = 4;
                if (iVar.a(lVar2, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            k kVar2 = c0281z.f4072C;
            if (kVar2 != null) {
                h lVar4 = zBooleanValue ? new p040q.l(kVar2) : new j(kVar2);
                this.f3969j = null;
                this.f3968i = 5;
                if (iVar.a(lVar4, this) == aVar) {
                    return aVar;
                }
            }
        }
        c0281z.f4072C = null;
        return lVar3;
    }
}
