package p038p;

import A0.i;
import C.Y0;
import H1.b;
import p025j1.l;
import p027k0.AbstractC0214l0;
import p028k1.w;
import p033n.h0;
import v1.a;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class D extends j implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4190e;
    public final /* synthetic */ i0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D(i0 i0Var, int i2) {
        super(0);
        this.f4190e = i2;
        this.f = i0Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    @Override // v1.a
    public final Object d() {
        boolean z2;
        switch (this.f4190e) {
            case 0:
                b bVar = this.f.f4320w;
                if (bVar != null) {
                    bVar.x(C0302p.f4373a);
                }
                return l.f3281a;
            case 1:
                q0 q0Var = this.f.f4310F;
                if (!q0Var.f4379a.b()) {
                    h0 h0Var = q0Var.f4380b;
                    z2 = h0Var != null ? h0Var.e() : false;
                }
                return Boolean.valueOf(!z2);
            default:
                Y0 y1 = AbstractC0214l0.f;
                i0 i0Var = this.f;
                i0Var.f4309E.f1145e = new i(20, new i((E0.b) w.u(i0Var, y1)));
                return l.f3281a;
        }
    }
}
