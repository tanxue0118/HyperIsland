package p052w;

import A0.i;
import V.q;
import java.util.List;
import p000a.a;
import p025j1.l;
import p045s0.B;
import p045s0.C;
import p045s0.C0325e;
import p045s0.F;
import p055x0.d;
import v1.c;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class m extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5106e;
    public final /* synthetic */ n f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(n nVar, int i2) {
        super(1);
        this.f5106e = i2;
        this.f = nVar;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        C c2;
        switch (this.f5106e) {
            case 0:
                List list = (List) obj;
                n nVar = this.f;
                C c3 = nVar.w0().f5061n;
                if (c3 != null) {
                    B b2 = c3.f4712a;
                    C0325e c0325e = b2.f4703a;
                    F f = nVar.f5115r;
                    i iVar = nVar.f5108B;
                    c2 = new C(new B(c0325e, F.d(f, iVar != null ? iVar.v() : q.f1774g, 0L, null, null, null, 0L, null, 0, 0L, 16777214), b2.f4705c, b2.f4706d, b2.f4707e, b2.f, b2.f4708g, b2.f4709h, b2.f4710i, b2.f4711j), c3.f4713b, c3.f4714c);
                    list.add(c2);
                } else {
                    c2 = null;
                }
                return Boolean.valueOf(c2 != null);
            case 1:
                C0325e c0325e2 = (C0325e) obj;
                n nVar2 = this.f;
                l lVar = nVar2.f5113G;
                if (lVar == null) {
                    l lVar2 = new l(nVar2.f5114q, c0325e2);
                    d dVar = new d(c0325e2, nVar2.f5115r, nVar2.f5116s, nVar2.f5118u, nVar2.f5119v, nVar2.f5120w, nVar2.f5121x, nVar2.f5122y);
                    dVar.c(nVar2.w0().f5058k);
                    lVar2.f5105d = dVar;
                    nVar2.f5113G = lVar2;
                } else if (!w1.i.a(c0325e2, lVar.f5103b)) {
                    lVar.f5103b = c0325e2;
                    d dVar2 = lVar.f5105d;
                    if (dVar2 != null) {
                        F f2 = nVar2.f5115r;
                        d dVar3 = nVar2.f5116s;
                        int i2 = nVar2.f5118u;
                        boolean z2 = nVar2.f5119v;
                        int i3 = nVar2.f5120w;
                        int i4 = nVar2.f5121x;
                        List list2 = nVar2.f5122y;
                        dVar2.f5049a = c0325e2;
                        dVar2.f5050b = f2;
                        dVar2.f5051c = dVar3;
                        dVar2.f5052d = i2;
                        dVar2.f5053e = z2;
                        dVar2.f = i3;
                        dVar2.f5054g = i4;
                        dVar2.f5055h = list2;
                        dVar2.f5059l = null;
                        dVar2.f5061n = null;
                        dVar2.f5063p = -1;
                        dVar2.f5062o = -1;
                        l lVar3 = l.f3281a;
                    }
                }
                p004b0.c.H(nVar2);
                a.y(nVar2);
                a.x(nVar2);
                return Boolean.TRUE;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                n nVar3 = this.f;
                l lVar4 = nVar3.f5113G;
                if (lVar4 == null) {
                    return Boolean.FALSE;
                }
                c cVar = nVar3.f5109C;
                if (cVar != null) {
                    cVar.j(lVar4);
                }
                l lVar5 = nVar3.f5113G;
                if (lVar5 != null) {
                    lVar5.f5104c = zBooleanValue;
                }
                p004b0.c.H(nVar3);
                a.y(nVar3);
                a.x(nVar3);
                return Boolean.TRUE;
        }
    }
}
