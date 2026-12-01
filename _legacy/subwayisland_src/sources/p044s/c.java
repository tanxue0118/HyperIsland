package p044s;

import C.C0012g;
import F1.C0059f;
import F1.InterfaceC0075w;
import java.util.concurrent.CancellationException;
import p010d0.h;
import p024j0.X;
import p025j1.l;
import p033n.AbstractC0278w;
import p035n1.d;
import p038p.C0294h;
import p038p.C0297k;
import p1.i;
import v1.a;
import v1.e;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class c extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4683h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f f4684i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ X f4685j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ j f4686k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(f fVar, X x2, a aVar, d dVar) {
        super(2, dVar);
        this.f4684i = fVar;
        this.f4685j = x2;
        this.f4686k = (j) aVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [v1.a, w1.j] */
    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new c(this.f4684i, this.f4685j, this.f4686k, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((c) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
    /* JADX WARN: Type inference failed for: r6v0, types: [v1.a, w1.j] */
    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        Object objP;
        o1.a aVar = o1.a.f4158d;
        int i2 = this.f4683h;
        l lVar = l.f3281a;
        if (i2 == 0) {
            p000a.a.V(obj);
            f fVar = this.f4684i;
            C0297k c0297k = fVar.f4696q;
            b bVar = new b(fVar, this.f4685j, this.f4686k);
            this.f4683h = 1;
            c0297k.getClass();
            U.d dVar = (U.d) bVar.d();
            if (dVar == null || c0297k.x0(dVar, c0297k.f4337y)) {
                objP = lVar;
            } else {
                C0059f c0059f = new C0059f(1, AbstractC0278w.k(this));
                c0059f.r();
                C0294h c0294h = new C0294h(bVar, c0059f);
                h hVar = c0297k.f4333u;
                hVar.getClass();
                U.d dVar2 = (U.d) bVar.d();
                if (dVar2 == null) {
                    c0059f.e(lVar);
                } else {
                    c0059f.t(new C0012g(hVar, 17, c0294h));
                    E.d dVar3 = hVar.f2444a;
                    int i3 = new B1.d(0, dVar3.f - 1, 1).f262e;
                    if (i3 < 0) {
                        dVar3.a(0, c0294h);
                        break;
                    }
                    while (true) {
                        U.d dVar4 = (U.d) ((C0294h) dVar3.f706d[i3]).f4294a.d();
                        if (dVar4 != null) {
                            U.d dVarD = dVar2.d(dVar4);
                            if (!dVarD.equals(dVar2)) {
                                if (!dVarD.equals(dVar4)) {
                                    CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                    int i4 = dVar3.f - 1;
                                    if (i4 <= i3) {
                                        while (true) {
                                            ((C0294h) dVar3.f706d[i3]).f4295b.A(cancellationException);
                                            if (i4 == i3) {
                                                break;
                                            }
                                            i4++;
                                        }
                                    }
                                }
                            } else {
                                dVar3.a(i3 + 1, c0294h);
                                break;
                            }
                        }
                        if (i3 == 0) {
                            dVar3.a(0, c0294h);
                            break;
                        }
                        i3--;
                    }
                    if (!c0297k.f4338z) {
                        c0297k.y0();
                    }
                }
                objP = c0059f.p();
                if (objP != aVar) {
                    objP = lVar;
                }
            }
            if (objP == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
        }
        return lVar;
    }
}
