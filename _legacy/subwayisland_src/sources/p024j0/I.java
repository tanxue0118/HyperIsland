package p024j0;

import E.d;
import com.subwayisland.XposedInit;
import p025j1.l;
import p027k0.C0234w;
import v1.c;
import w1.i;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class I extends j implements c {
    public static final I f = new I(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final I f3100g = new I(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final I f3101h = new I(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final I f3102i = new I(1, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final I f3103j = new I(1, 4);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final I f3104k = new I(1, 5);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final I f3105l = new I(1, 6);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final I f3106m = new I(1, 7);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final I f3107n = new I(1, 8);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final I f3108o = new I(1, 9);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final I f3109p = new I(1, 10);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final I f3110q = new I(1, 11);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3111e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ I(int i2, int i3) {
        super(i2);
        this.f3111e = i3;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f3111e) {
            case 0:
                h0 h0Var = (h0) obj;
                if (h0Var.e()) {
                    h0Var.f3205e.Y(h0Var);
                }
                return l.f3281a;
            case 1:
                c0 c0Var = ((X) obj).f3167G;
                if (c0Var != null) {
                    c0Var.invalidate();
                }
                return l.f3281a;
            case 2:
                X x2 = (X) obj;
                if (x2.e()) {
                    C0182q c0182q = x2.f3163C;
                    if (c0182q == null) {
                        x2.V0(true);
                    } else {
                        C0182q c0182q2 = X.f3158I;
                        c0182q2.getClass();
                        c0182q2.f3223a = c0182q.f3223a;
                        c0182q2.f3224b = c0182q.f3224b;
                        c0182q2.f3225c = c0182q.f3225c;
                        c0182q2.f3226d = c0182q.f3226d;
                        c0182q2.f3227e = c0182q.f3227e;
                        c0182q2.f = c0182q.f;
                        c0182q2.f3228g = c0182q.f3228g;
                        c0182q2.f3229h = c0182q.f3229h;
                        c0182q2.f3230i = c0182q.f3230i;
                        x2.V0(true);
                        if (c0182q2.f3223a != c0182q.f3223a || c0182q2.f3224b != c0182q.f3224b || c0182q2.f3225c != c0182q.f3225c || c0182q2.f3226d != c0182q.f3226d || c0182q2.f3227e != c0182q.f3227e || c0182q2.f != c0182q.f || c0182q2.f3228g != c0182q.f3228g || c0182q2.f3229h != c0182q.f3229h || c0182q2.f3230i != c0182q.f3230i) {
                            C0190z c0190z = x2.f3168o;
                            H h2 = c0190z.f3239A;
                            if (h2.f3092m > 0) {
                                if (h2.f3091l || h2.f3090k) {
                                    c0190z.I(false);
                                }
                                h2.f3096q.a0();
                            }
                            C0234w c0234w = c0190z.f3257l;
                            if (c0234w != null) {
                                ((d) c0234w.f3624K.f3132e.f1145e).b(c0190z);
                                c0190z.f3246H = true;
                                c0234w.C(null);
                            }
                        }
                    }
                }
                return l.f3281a;
            case 3:
                a0 a0Var = (a0) obj;
                if (a0Var.e()) {
                    a0Var.f3181d.X();
                }
                return l.f3281a;
            case 4:
                i.c(obj, "null cannot be cast to non-null type androidx.compose.ui.node.OwnerScope");
                return Boolean.valueOf(!((e0) obj).e());
            case 5:
                C0190z c0190z2 = (C0190z) obj;
                if (c0190z2.A()) {
                    c0190z2.I(false);
                }
                return l.f3281a;
            case 6:
                C0190z c0190z3 = (C0190z) obj;
                if (c0190z3.A()) {
                    c0190z3.I(false);
                }
                return l.f3281a;
            case 7:
                C0190z c0190z4 = (C0190z) obj;
                if (c0190z4.A()) {
                    c0190z4.G(false);
                }
                return l.f3281a;
            case XposedInit.$stable /* 8 */:
                C0190z c0190z5 = (C0190z) obj;
                if (c0190z5.A()) {
                    c0190z5.G(false);
                }
                return l.f3281a;
            case 9:
                C0190z c0190z6 = (C0190z) obj;
                if (c0190z6.A()) {
                    C0190z.H(c0190z6, false, 7);
                }
                return l.f3281a;
            case 10:
                C0190z c0190z7 = (C0190z) obj;
                if (c0190z7.A()) {
                    C0190z.J(c0190z7, false, 7);
                }
                return l.f3281a;
            default:
                C0190z c0190z8 = (C0190z) obj;
                if (c0190z8.A()) {
                    c0190z8.y();
                }
                return l.f3281a;
        }
    }
}
