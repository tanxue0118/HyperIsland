package p038p;

import H1.b;
import o1.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.c;
import v1.e;
import w1.t;

/* JADX INFO: loaded from: classes.dex */
public final class I extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t f4217h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4218i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f4219j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ t f4220k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ i0 f4221l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(t tVar, i0 i0Var, d dVar) {
        super(2, dVar);
        this.f4220k = tVar;
        this.f4221l = i0Var;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        I i2 = new I(this.f4220k, this.f4221l, dVar);
        i2.f4219j = obj;
        return i2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((I) b((c) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0041 -> B:25:0x0053). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x004d -> B:24:0x0050). Please report as a decompilation issue!!! */
    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        c cVar;
        t tVar;
        Object obj2;
        AbstractC0305t abstractC0305t;
        a aVar = a.f4158d;
        int i2 = this.f4218i;
        if (i2 == 0) {
            p000a.a.V(obj);
            cVar = (c) this.f4219j;
            tVar = this.f4220k;
            obj2 = tVar.f5165d;
            if (!(obj2 instanceof C0304s) || (obj2 instanceof C0302p)) {
                return l.f3281a;
            }
            abstractC0305t = null;
            C0303q c0303q = obj2 instanceof C0303q ? (C0303q) obj2 : null;
            if (c0303q != null) {
                cVar.j(c0303q);
            }
            b bVar = this.f4221l.f4320w;
            if (bVar != null) {
                this.f4219j = cVar;
                this.f4217h = tVar;
                this.f4218i = 1;
                obj = bVar.f(this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            tVar.f5165d = abstractC0305t;
            tVar = this.f4220k;
            obj2 = tVar.f5165d;
            if (obj2 instanceof C0304s) {
            }
            return l.f3281a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        tVar = this.f4217h;
        cVar = (c) this.f4219j;
        p000a.a.V(obj);
        abstractC0305t = (AbstractC0305t) obj;
        tVar.f5165d = abstractC0305t;
        tVar = this.f4220k;
        obj2 = tVar.f5165d;
        if (obj2 instanceof C0304s) {
        }
        return l.f3281a;
    }
}
