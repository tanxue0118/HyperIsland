package p058z;

import C.AbstractC0026n;
import C.C0006d;
import C.InterfaceC0038t0;
import C.Y0;
import C.r;
import E0.b;
import O.l;
import O.o;
import V.AbstractC0106m;
import V.I;
import V.q;
import androidx.compose.material3.MinimumInteractiveModifier;
import p018h0.n;
import p024j0.C0169d;
import p024j0.C0170e;
import p024j0.C0175j;
import p024j0.InterfaceC0171f;
import p027k0.AbstractC0214l0;
import p028k1.w;
import p040q.i;
import p042r.m;
import v1.a;
import v1.e;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class B extends j implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f5500e;
    public final /* synthetic */ I f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f5501g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f5502h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i f5503i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f5504j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ a f5505k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f5506l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ K.a f5507m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(o oVar, I i2, long j2, float f, i iVar, boolean z2, a aVar, float f2, K.a aVar2) {
        super(2);
        this.f5500e = oVar;
        this.f = i2;
        this.f5501g = j2;
        this.f5502h = f;
        this.f5503i = iVar;
        this.f5504j = z2;
        this.f5505k = aVar;
        this.f5506l = f2;
        this.f5507m = aVar2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        r rVar = (r) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && rVar.y()) {
            rVar.L();
        } else {
            Y0 y1 = r.f5679a;
            o oVarD = this.f5500e.d(MinimumInteractiveModifier.f2145a);
            C0367i c0367i = (C0367i) rVar.k(AbstractC0369k.f5664a);
            boolean zBooleanValue = ((Boolean) rVar.k(AbstractC0369k.f5665b)).booleanValue();
            long j2 = c0367i.f5641p;
            long j3 = this.f5501g;
            if (q.c(j3, j2) && zBooleanValue) {
                float f = this.f5502h;
                boolean zA = E0.e.a(f, 0);
                j3 = c0367i.f5641p;
                if (!zA) {
                    j3 = AbstractC0106m.j(q.b(((((float) Math.log(f + 1)) * 4.5f) + 2.0f) / 100.0f, c0367i.f5645t), j3);
                }
            }
            float fJ0 = ((b) rVar.k(AbstractC0214l0.f)).j0(this.f5506l);
            l lVar = l.f1545a;
            I i2 = this.f;
            o oVarC = androidx.compose.foundation.a.c(w.r(androidx.compose.foundation.a.b(oVarD.d(fJ0 > 0.0f ? androidx.compose.ui.graphics.a.a(lVar, 0.0f, fJ0, i2, false, 124895) : lVar).d(lVar), j3, i2), i2), this.f5503i, w.a(0.0f, rVar, 0, 7), this.f5504j, null, null, this.f5505k);
            n nVarE = m.e(O.b.f1522d, true);
            int i3 = rVar.f507N;
            InterfaceC0038t0 interfaceC0038t0M = rVar.m();
            o oVarD2 = O.a.d(rVar, oVarC);
            InterfaceC0171f.f3196c.getClass();
            C0175j c0175j = C0170e.f3192b;
            rVar.S();
            if (rVar.f506M) {
                rVar.l(c0175j);
            } else {
                rVar.b0();
            }
            C0006d.L(rVar, nVarE, C0170e.f3195e);
            C0006d.L(rVar, interfaceC0038t0M, C0170e.f3194d);
            C0169d c0169d = C0170e.f;
            if (rVar.f506M || !w1.i.a(rVar.H(), Integer.valueOf(i3))) {
                AbstractC0026n.k(i3, rVar, i3, c0169d);
            }
            C0006d.L(rVar, oVarD2, C0170e.f3193c);
            this.f5507m.g(rVar, 0);
            rVar.q(true);
        }
        return p025j1.l.f3281a;
    }
}
