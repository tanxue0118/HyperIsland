package p052w;

import A0.i;
import E0.a;
import E0.b;
import V.q;
import java.util.List;
import p028k1.t;
import p028k1.w;
import p045s0.B;
import p045s0.C;
import p045s0.C0325e;
import p045s0.F;
import p045s0.l;
import p045s0.n;
import p055x0.d;
import v1.c;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class p extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5128e;
    public final /* synthetic */ q f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(q qVar, int i2) {
        super(1);
        this.f5128e = i2;
        this.f = qVar;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00da  */
    @Override // v1.c
    public final Object j(Object obj) {
        b bVar;
        C c2;
        C c3;
        switch (this.f5128e) {
            case 0:
                List list = (List) obj;
                q qVar = this.f;
                e eVarV0 = qVar.v0();
                F f = qVar.f5132r;
                i iVar = qVar.f5138x;
                F fD = F.d(f, iVar != null ? iVar.v() : q.f1774g, 0L, null, null, null, 0L, null, 0, 0L, 16777214);
                E0.j jVar = eVarV0.f5077o;
                if (jVar == null || (bVar = eVarV0.f5071i) == null) {
                    c2 = null;
                } else {
                    C0325e c0325e = new C0325e(eVarV0.f5064a, null, null, null);
                    if (eVarV0.f5072j == null || eVarV0.f5076n == null) {
                        c2 = null;
                    } else {
                        long jA = a.a(eVarV0.f5078p, 0, 0, 10);
                        t tVar = t.f3712d;
                        int i2 = eVarV0.f;
                        boolean z2 = eVarV0.f5068e;
                        int i3 = eVarV0.f5067d;
                        d dVar = eVarV0.f5066c;
                        c2 = new C(new B(c0325e, fD, tVar, i2, z2, i3, bVar, jVar, dVar, jA), new l(new n(c0325e, fD, tVar, bVar, dVar), jA, eVarV0.f, p000a.a.n(eVarV0.f5067d, 2)), eVarV0.f5074l);
                    }
                }
                if (c2 != null) {
                    list.add(c2);
                    c3 = c2;
                } else {
                    c3 = null;
                }
                return Boolean.valueOf(c3 != null);
            case 1:
                String str = ((C0325e) obj).f4747a;
                q qVar2 = this.f;
                o oVar = qVar2.f5130B;
                if (oVar == null) {
                    o oVar2 = new o(qVar2.f5131q, str);
                    e eVar = new e(str, qVar2.f5132r, qVar2.f5133s, qVar2.f5134t, qVar2.f5135u, qVar2.f5136v, qVar2.f5137w);
                    eVar.c(qVar2.v0().f5071i);
                    oVar2.f5127d = eVar;
                    qVar2.f5130B = oVar2;
                } else if (!w1.i.a(str, oVar.f5125b)) {
                    oVar.f5125b = str;
                    e eVar2 = oVar.f5127d;
                    if (eVar2 != null) {
                        F f2 = qVar2.f5132r;
                        d dVar2 = qVar2.f5133s;
                        int i4 = qVar2.f5134t;
                        boolean z3 = qVar2.f5135u;
                        int i5 = qVar2.f5136v;
                        int i6 = qVar2.f5137w;
                        eVar2.f5064a = str;
                        eVar2.f5065b = f2;
                        eVar2.f5066c = dVar2;
                        eVar2.f5067d = i4;
                        eVar2.f5068e = z3;
                        eVar2.f = i5;
                        eVar2.f5069g = i6;
                        eVar2.f5072j = null;
                        eVar2.f5076n = null;
                        eVar2.f5077o = null;
                        eVar2.f5079q = -1;
                        eVar2.f5080r = -1;
                        eVar2.f5078p = p004b0.c.y(0, 0, 0, 0);
                        eVar2.f5074l = w.b(0, 0);
                        eVar2.f5073k = false;
                        p025j1.l lVar = p025j1.l.f3281a;
                    }
                }
                p004b0.c.H(qVar2);
                p000a.a.y(qVar2);
                p000a.a.x(qVar2);
                return Boolean.TRUE;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                q qVar3 = this.f;
                o oVar3 = qVar3.f5130B;
                if (oVar3 == null) {
                    return Boolean.FALSE;
                }
                oVar3.f5126c = zBooleanValue;
                p004b0.c.H(qVar3);
                p000a.a.y(qVar3);
                p000a.a.x(qVar3);
                return Boolean.TRUE;
        }
    }
}
