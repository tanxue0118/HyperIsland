package p024j0;

import C.G;
import U.c;
import V.F;
import java.util.HashMap;
import java.util.Map;
import p000a.a;
import p018h0.f;
import p018h0.v;
import p028k1.w;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f3022a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3026e;
    public InterfaceC0166a f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3028h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3023b = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f3027g = new HashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public A(InterfaceC0166a interfaceC0166a, int i2) {
        this.f3028h = i2;
        this.f3022a = (v) interfaceC0166a;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [v1.e, w1.g] */
    /* JADX WARN: Type inference failed for: r8v5, types: [h0.v, j0.a] */
    public static final void a(A a2, f fVar, int i2, X x2) {
        a2.getClass();
        float f = i2;
        long jB = a.b(f, f);
        while (true) {
            switch (a2.f3028h) {
                case 0:
                    F f2 = X.f3157H;
                    jB = x2.T0(jB, true);
                    break;
                default:
                    L lA0 = x2.A0();
                    i.b(lA0);
                    long j2 = lA0.f3120p;
                    jB = c.h(a.b((int) (j2 >> 32), (int) (j2 & 4294967295L)), jB);
                    break;
            }
            x2 = x2.f3170q;
            i.b(x2);
            if (x2.equals(a2.f3022a.A())) {
                int iRound = Math.round(fVar instanceof f ? c.e(jB) : c.d(jB));
                HashMap map = a2.f3027g;
                if (map.containsKey(fVar)) {
                    int iIntValue = ((Number) w.C(map, fVar)).intValue();
                    f fVar2 = p018h0.c.f2740a;
                    iRound = ((Number) fVar.f2746a.g(Integer.valueOf(iIntValue), Integer.valueOf(iRound))).intValue();
                }
                map.put(fVar, Integer.valueOf(iRound));
                return;
            }
            if (a2.b(x2).containsKey(fVar)) {
                float fC = a2.c(x2, fVar);
                jB = a.b(fC, fC);
            }
        }
    }

    public final Map b(X x2) {
        switch (this.f3028h) {
            case 0:
                return x2.l0().b();
            default:
                L lA0 = x2.A0();
                i.b(lA0);
                return lA0.l0().b();
        }
    }

    public final int c(X x2, f fVar) {
        switch (this.f3028h) {
            case 0:
                return x2.a0(fVar);
            default:
                L lA0 = x2.A0();
                i.b(lA0);
                return lA0.a0(fVar);
        }
    }

    public final boolean d() {
        return this.f3024c || this.f3025d || this.f3026e;
    }

    public final boolean e() {
        h();
        return this.f != null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [h0.v, j0.a] */
    public final void f() {
        this.f3023b = true;
        ?? r2 = this.f3022a;
        InterfaceC0166a interfaceC0166aP = r2.p();
        if (interfaceC0166aP == null) {
            return;
        }
        if (this.f3024c) {
            interfaceC0166aP.requestLayout();
        }
        if (this.f3025d) {
            r2.E();
        }
        if (this.f3026e) {
            r2.requestLayout();
        }
        interfaceC0166aP.b().f();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [h0.v, j0.a] */
    public final void g() {
        HashMap map = this.f3027g;
        map.clear();
        G g2 = new G(13, this);
        ?? r2 = this.f3022a;
        r2.M(g2);
        map.putAll(b(r2.A()));
        this.f3023b = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [h0.v, j0.a] */
    /* JADX WARN: Type inference failed for: r1v1, types: [j0.a] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public final void h() {
        InterfaceC0166a interfaceC0166a;
        A aB;
        A aB2;
        boolean zD = d();
        ?? r2 = this.f3022a;
        ?? r3 = r2;
        if (!zD) {
            InterfaceC0166a interfaceC0166aP = r2.p();
            if (interfaceC0166aP == null) {
                return;
            }
            interfaceC0166a = interfaceC0166aP.b().f;
            if (interfaceC0166a == null || !interfaceC0166a.b().d()) {
                r3 = interfaceC0166a;
                InterfaceC0166a interfaceC0166a2 = this.f;
                if (interfaceC0166a2 == null || interfaceC0166a2.b().d()) {
                    return;
                }
                InterfaceC0166a interfaceC0166aP2 = interfaceC0166a2.p();
                if (interfaceC0166aP2 != null && (aB2 = interfaceC0166aP2.b()) != null) {
                    aB2.h();
                }
                InterfaceC0166a interfaceC0166aP3 = interfaceC0166a2.p();
                r3 = (interfaceC0166aP3 == null || (aB = interfaceC0166aP3.b()) == null) ? 0 : aB.f;
            }
        }
        r3 = interfaceC0166a;
        this.f = r3;
    }
}
