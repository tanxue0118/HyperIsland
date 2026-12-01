package I1;

import F1.AbstractC0077y;
import F1.InterfaceC0075w;
import p030m.C0245d;
import p054x.N;
import p056y.C0354a;
import p058z.K;

/* JADX INFO: loaded from: classes.dex */
public final class n implements InterfaceC0085f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1162e;
    public final /* synthetic */ Object f;

    public /* synthetic */ n(Object obj, int i2, Object obj2) {
        this.f1161d = i2;
        this.f1162e = obj;
        this.f = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x015b  */
    /* JADX WARN: Type inference failed for: r13v3, types: [p1.i, v1.e] */
    @Override // I1.InterfaceC0085f
    public final Object a(Object obj, p035n1.d dVar) throws Throwable {
        m mVar;
        switch (this.f1161d) {
            case 0:
                if (dVar instanceof m) {
                    mVar = (m) dVar;
                    int i2 = mVar.f1158i;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        mVar.f1158i = i2 - Integer.MIN_VALUE;
                    } else {
                        mVar = new m(this, dVar);
                    }
                } else {
                    mVar = new m(this, dVar);
                }
                Object objG = mVar.f1157h;
                o1.a aVar = o1.a.f4158d;
                int i3 = mVar.f1158i;
                if (i3 == 0) {
                    p000a.a.V(objG);
                    mVar.f1156g = this;
                    mVar.f1160k = obj;
                    mVar.f1158i = 1;
                    objG = ((p1.i) this.f1162e).g(obj, mVar);
                    if (objG == aVar) {
                        return aVar;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = mVar.f1160k;
                    this = mVar.f1156g;
                    p000a.a.V(objG);
                }
                if (!((Boolean) objG).booleanValue()) {
                    return p025j1.l.f3281a;
                }
                ((w1.t) this.f).f5165d = obj;
                throw new J1.a(this);
            case 1:
                long j2 = ((U.c) obj).f1681a;
                C0245d c0245d = (C0245d) this.f1162e;
                boolean zA = p000a.a.A(((U.c) c0245d.c()).f1681a);
                p025j1.l lVar = p025j1.l.f3281a;
                if (zA && p000a.a.A(j2) && U.c.e(((U.c) c0245d.c()).f1681a) != U.c.e(j2)) {
                    AbstractC0077y.o((InterfaceC0075w) this.f, null, 0, new N(c0245d, j2, null), 3);
                    return lVar;
                }
                Object objD = c0245d.d(new U.c(j2), dVar);
                return objD == o1.a.f4158d ? objD : lVar;
            case 2:
                p040q.h hVar = (p040q.h) obj;
                boolean z2 = hVar instanceof p040q.k;
                C0354a c0354a = (C0354a) this.f1162e;
                if (z2) {
                    p040q.k kVar = (p040q.k) hVar;
                    p056y.r rVarA = c0354a.f5406k;
                    if (rVarA == null) {
                        rVarA = p056y.A.a(c0354a.f5405j);
                        c0354a.f5406k = rVarA;
                        w1.i.b(rVarA);
                    }
                    p056y.t tVarA = rVarA.a(c0354a);
                    tVarA.b(kVar, c0354a.f, c0354a.f5409n, c0354a.f5410o, ((V.q) c0354a.f5403h.getValue()).f1776a, ((p056y.h) c0354a.f5404i.getValue()).f5430d, c0354a.f5411p);
                    c0354a.f5407l.setValue(tVarA);
                } else if (hVar instanceof p040q.l) {
                    p040q.k kVar2 = ((p040q.l) hVar).f4506a;
                    p056y.t tVar = (p056y.t) c0354a.f5407l.getValue();
                    if (tVar != null) {
                        tVar.d();
                    }
                } else if (hVar instanceof p040q.j) {
                    p040q.k kVar3 = ((p040q.j) hVar).f4504a;
                    p056y.t tVar2 = (p056y.t) c0354a.f5407l.getValue();
                    if (tVar2 != null) {
                        tVar2.d();
                    }
                } else {
                    c0354a.f5401e.b(hVar, (InterfaceC0075w) this.f);
                }
                return p025j1.l.f3281a;
            case 3:
                p040q.h hVar2 = (p040q.h) obj;
                boolean z3 = hVar2 instanceof p040q.m;
                p056y.w wVar = (p056y.w) this.f1162e;
                if (!z3) {
                    Y.a aVar2 = wVar.f5477v;
                    if (aVar2 == null) {
                        aVar2 = new Y.a(wVar.f5476u, wVar.f5473r);
                        p000a.a.x(wVar);
                        wVar.f5477v = aVar2;
                    }
                    aVar2.b(hVar2, (InterfaceC0075w) this.f);
                } else if (wVar.f5480y) {
                    wVar.x0((p040q.m) hVar2);
                } else {
                    wVar.f5481z.a(hVar2);
                }
                return p025j1.l.f3281a;
            default:
                p040q.h hVar3 = (p040q.h) obj;
                boolean z4 = hVar3 instanceof p040q.k;
                w1.r rVar = (w1.r) this.f1162e;
                if (z4) {
                    rVar.f5163d++;
                } else if ((hVar3 instanceof p040q.l) || (hVar3 instanceof p040q.j)) {
                    rVar.f5163d--;
                }
                boolean z5 = rVar.f5163d > 0;
                K k2 = (K) this.f;
                if (k2.f5562s != z5) {
                    k2.f5562s = z5;
                    p000a.a.y(k2);
                }
                return p025j1.l.f3281a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n(v1.e eVar, w1.t tVar) {
        this.f1161d = 0;
        this.f1162e = (p1.i) eVar;
        this.f = tVar;
    }
}
