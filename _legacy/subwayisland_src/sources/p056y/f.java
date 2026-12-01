package p056y;

import C.AbstractC0026n;
import C.C0006d;
import C.C0024m;
import C.InterfaceC0017i0;
import C.Z;
import C.r;
import V.q;
import android.view.View;
import android.view.ViewGroup;
import p027k0.X;
import p033n.Q;
import p033n.S;
import p040q.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0017i0 f5422c;

    public f(boolean z2, float f, InterfaceC0017i0 interfaceC0017i0) {
        this.f5420a = z2;
        this.f5421b = f;
        this.f5422c = interfaceC0017i0;
    }

    @Override // p033n.Q
    public final S a(i iVar, r rVar) {
        long jB;
        rVar.Q(988743187);
        x xVar = (x) rVar.k(z.f5483a);
        InterfaceC0017i0 interfaceC0017i0 = this.f5422c;
        if (((q) interfaceC0017i0.getValue()).f1776a != 16) {
            rVar.Q(-303571590);
            rVar.q(false);
            jB = ((q) interfaceC0017i0.getValue()).f1776a;
        } else {
            rVar.Q(-303521246);
            jB = xVar.b(rVar);
            rVar.q(false);
        }
        InterfaceC0017i0 interfaceC0017i0H = C0006d.H(new q(jB), rVar);
        InterfaceC0017i0 interfaceC0017i0H2 = C0006d.H(xVar.a(rVar), rVar);
        rVar.Q(331259447);
        ViewGroup viewGroupB = A.b((View) rVar.k(X.f));
        boolean zF = rVar.f(iVar) | rVar.f(this) | rVar.f(viewGroupB);
        Object objH = rVar.H();
        Object obj = C0024m.f475a;
        if (zF || objH == obj) {
            objH = new C0354a(this.f5420a, this.f5421b, interfaceC0017i0H, interfaceC0017i0H2, viewGroupB);
            rVar.Y(objH);
        }
        C0354a c0354a = (C0354a) objH;
        rVar.q(false);
        boolean zF2 = rVar.f(iVar) | rVar.h(c0354a);
        Object objH2 = rVar.H();
        if (zF2 || objH2 == obj) {
            objH2 = new g(iVar, c0354a, null);
            rVar.Y(objH2);
        }
        e eVar = (e) objH2;
        p035n1.i iVarH = rVar.f509b.h();
        boolean zF3 = rVar.f(iVar) | rVar.f(c0354a);
        Object objH3 = rVar.H();
        if (zF3 || objH3 == obj) {
            objH3 = new Z(iVarH, eVar);
            rVar.Y(objH3);
        }
        rVar.q(false);
        return c0354a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f5420a == fVar.f5420a && E0.e.a(this.f5421b, fVar.f5421b) && this.f5422c.equals(fVar.f5422c);
    }

    public final int hashCode() {
        return this.f5422c.hashCode() + AbstractC0026n.a(this.f5421b, Boolean.hashCode(this.f5420a) * 31, 31);
    }
}
