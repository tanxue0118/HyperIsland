package p058z;

import A0.i;
import p025j1.l;
import p028k1.w;
import p030m.K;
import p056y.A;
import p056y.C0355b;
import p056y.C0357d;
import p056y.h;
import p056y.u;
import v1.a;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class n extends j implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5668e;
    public final /* synthetic */ o f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(o oVar, int i2) {
        super(0);
        this.f5668e = i2;
        this.f = oVar;
    }

    @Override // v1.a
    public final Object d() {
        h hVar;
        o oVar = this.f;
        switch (this.f5668e) {
            case 0:
                u uVar = (u) w.u(oVar, w.f5684b);
                return (uVar == null || (hVar = uVar.f5681b) == null) ? v.f5682a : hVar;
            default:
                if (((u) w.u(oVar, w.f5684b)) == null) {
                    p056y.w wVar = oVar.f5673w;
                    if (wVar != null) {
                        oVar.w0(wVar);
                    }
                } else if (oVar.f5673w == null) {
                    i iVar = new i(25, oVar);
                    n nVar = new n(oVar, 0);
                    K k2 = u.f5468a;
                    boolean z2 = A.f5388a;
                    p040q.i iVar2 = oVar.f5669s;
                    boolean z3 = oVar.f5670t;
                    float f = oVar.f5671u;
                    p056y.w c0357d = z2 ? new C0357d(iVar2, z3, f, iVar, nVar) : new C0355b(iVar2, z3, f, iVar, nVar);
                    oVar.v0(c0357d);
                    oVar.f5673w = c0357d;
                }
                return l.f3281a;
        }
    }
}
