package p058z;

import C.C0005c0;
import C.C0006d;
import C.C0024m;
import C.D;
import C.InterfaceC0017i0;
import C.Y0;
import C.r;
import E0.e;
import V.q;
import p030m.K;
import p033n.Q;
import p056y.f;
import p056y.u;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y0 f5683a = new Y0(C0368j.f5658m);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final D f5684b = new D(C0005c0.f448i, C0368j.f5657l);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x f5685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x f5686d;

    static {
        long j2 = q.f1774g;
        f5685c = new x(true, Float.NaN, j2);
        f5686d = new x(false, Float.NaN, j2);
    }

    public static final Q a(float f, r rVar, int i2, int i3) {
        x xVar;
        Q q2;
        boolean z2 = true;
        boolean z3 = (i3 & 1) != 0;
        if ((i3 & 2) != 0) {
            f = Float.NaN;
        }
        long j2 = q.f1774g;
        rVar.Q(-1280632857);
        if (((Boolean) rVar.k(f5683a)).booleanValue()) {
            K k2 = u.f5468a;
            InterfaceC0017i0 interfaceC0017i0H = C0006d.H(new q(j2), rVar);
            boolean z4 = (((i2 & 14) ^ 6) > 4 && rVar.g(z3)) || (i2 & 6) == 4;
            if ((((i2 & 112) ^ 48) <= 32 || !rVar.c(f)) && (i2 & 48) != 32) {
                z2 = false;
            }
            boolean z5 = z4 | z2;
            Object objH = rVar.H();
            if (z5 || objH == C0024m.f475a) {
                objH = new f(z3, f, interfaceC0017i0H);
                rVar.Y(objH);
            }
            q2 = (f) objH;
        } else {
            if (e.a(f, Float.NaN) && q.c(j2, j2)) {
                xVar = z3 ? f5685c : f5686d;
            } else {
                xVar = new x(z3, f, j2);
            }
            q2 = xVar;
        }
        rVar.q(false);
        return q2;
    }
}
