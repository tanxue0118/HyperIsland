package p027k0;

import C.C0005c0;
import C.C0006d;
import C.C0042v0;
import C.C0046x0;
import C.D;
import C.Y0;
import C.r;
import K.a;
import p024j0.d0;

/* JADX INFO: renamed from: k0.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0214l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y0 f3536a = new Y0(Q.f3409m);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Y0 f3537b = new Y0(Q.f3410n);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Y0 f3538c = new Y0(Q.f3411o);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Y0 f3539d = new Y0(Q.f3412p);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Y0 f3540e = new Y0(Q.f3417u);
    public static final Y0 f = new Y0(Q.f3413q);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Y0 f3541g = new Y0(Q.f3414r);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Y0 f3542h = new Y0(Q.f3416t);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Y0 f3543i = new Y0(Q.f3415s);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Y0 f3544j = new Y0(Q.f3418v);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Y0 f3545k = new Y0(Q.f3419w);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Y0 f3546l = new Y0(Q.f3420x);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Y0 f3547m = new Y0(Q.f3398B);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Y0 f3548n = new Y0(Q.f3397A);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Y0 f3549o = new Y0(Q.f3399C);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Y0 f3550p = new Y0(Q.f3400D);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Y0 f3551q = new Y0(Q.f3401E);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Y0 f3552r = new Y0(Q.f3402F);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Y0 f3553s = new Y0(Q.f3421y);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final D f3554t = new D(C0005c0.f448i, Q.f3422z);

    public static final void a(d0 d0Var, C0198d0 c0198d0, a aVar, r rVar, int i2) {
        int i3;
        rVar.R(874662829);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? rVar.f(d0Var) : rVar.h(d0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? rVar.f(c0198d0) : rVar.h(c0198d0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.h(aVar) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && rVar.y()) {
            rVar.L();
        } else {
            C0234w c0234w = (C0234w) d0Var;
            C0042v0 c0042v0A = f3536a.a(c0234w.getAccessibilityManager());
            C0042v0 c0042v0A2 = f3537b.a(c0234w.getAutofill());
            C0042v0 c0042v0A3 = f3538c.a(c0234w.getAutofillTree());
            C0042v0 c0042v0A4 = f3539d.a(c0234w.getClipboardManager());
            C0042v0 c0042v0A5 = f.a(c0234w.getDensity());
            C0042v0 c0042v0A6 = f3541g.a(c0234w.getFocusOwner());
            C0042v0 c0042v0A7 = f3542h.a(c0234w.getFontLoader());
            c0042v0A7.f = false;
            C0042v0 c0042v0A8 = f3543i.a(c0234w.getFontFamilyResolver());
            c0042v0A8.f = false;
            C0006d.b(new C0042v0[]{c0042v0A, c0042v0A2, c0042v0A3, c0042v0A4, c0042v0A5, c0042v0A6, c0042v0A7, c0042v0A8, f3544j.a(c0234w.getHapticFeedBack()), f3545k.a(c0234w.getInputModeManager()), f3546l.a(c0234w.getLayoutDirection()), f3547m.a(c0234w.getTextInputService()), f3548n.a(c0234w.getSoftwareKeyboardController()), f3549o.a(c0234w.getTextToolbar()), f3550p.a(c0198d0), f3551q.a(c0234w.getViewConfiguration()), f3552r.a(c0234w.getWindowInfo()), f3553s.a(c0234w.getPointerIconService()), f3540e.a(c0234w.getGraphicsContext())}, aVar, rVar, ((i3 >> 3) & 112) | 8);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new C0212k0(d0Var, c0198d0, aVar, i2, 0);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
