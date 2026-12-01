package p027k0;

import A0.i;
import A0.n;
import C.C0;
import C.C0034r0;
import I0.t;
import U.b;
import V.AbstractC0106m;
import V.C;
import V.C0095b;
import V.D;
import V.F;
import V.M;
import V.o;
import Y.c;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p024j0.c0;

/* JADX INFO: loaded from: classes.dex */
public final class K0 extends View implements c0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final t f3368s = new t(1);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static Method f3369t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static Field f3370u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static boolean f3371v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static boolean f3372w;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0234w f3373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0222p0 f3374e;
    public C0 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0034r0 f3375g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0237x0 f3376h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3377i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Rect f3378j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3379k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3380l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i f3381m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0231u0 f3382n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f3383o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3384p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final long f3385q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f3386r;

    public K0(C0234w c0234w, C0222p0 c0222p0, C0 c2, C0034r0 c0034r0) {
        super(c0234w.getContext());
        this.f3373d = c0234w;
        this.f3374e = c0222p0;
        this.f = c2;
        this.f3375g = c0034r0;
        this.f3376h = new C0237x0();
        this.f3381m = new i(12);
        this.f3382n = new C0231u0(I.f3329i);
        this.f3383o = M.f1744a;
        this.f3384p = true;
        setWillNotDraw(false);
        c0222p0.addView(this);
        this.f3385q = View.generateViewId();
    }

    private final D getManualClipPath() {
        if (getClipToOutline()) {
            C0237x0 c0237x0 = this.f3376h;
            if (c0237x0.f) {
                c0237x0.d();
                return c0237x0.f3688d;
            }
        }
        return null;
    }

    private final void setInvalidated(boolean z2) {
        if (z2 != this.f3379k) {
            this.f3379k = z2;
            this.f3373d.t(this, z2);
        }
    }

    @Override // p024j0.c0
    public final void a(b bVar, boolean z2) {
        C0231u0 c0231u0 = this.f3382n;
        if (!z2) {
            AbstractC0106m.s(c0231u0.b(this), bVar);
            return;
        }
        float[] fArrA = c0231u0.a(this);
        if (fArrA != null) {
            AbstractC0106m.s(fArrA, bVar);
            return;
        }
        bVar.f1677a = 0.0f;
        bVar.f1678b = 0.0f;
        bVar.f1679c = 0.0f;
        bVar.f1680d = 0.0f;
    }

    @Override // p024j0.c0
    public final void b(C0 c2, C0034r0 c0034r0) {
        this.f3374e.addView(this);
        this.f3377i = false;
        this.f3380l = false;
        this.f3383o = M.f1744a;
        this.f = c2;
        this.f3375g = c0034r0;
    }

    @Override // p024j0.c0
    public final void c(o oVar, c cVar) {
        boolean z2 = getElevation() > 0.0f;
        this.f3380l = z2;
        if (z2) {
            oVar.g();
        }
        this.f3374e.a(oVar, this, getDrawingTime());
        if (this.f3380l) {
            oVar.m();
        }
    }

    @Override // p024j0.c0
    public final boolean d(long j2) {
        C c2;
        float fD = U.c.d(j2);
        float fE = U.c.e(j2);
        if (this.f3377i) {
            return 0.0f <= fD && fD < ((float) getWidth()) && 0.0f <= fE && fE < ((float) getHeight());
        }
        if (!getClipToOutline()) {
            return true;
        }
        C0237x0 c0237x0 = this.f3376h;
        if (c0237x0.f3695l && (c2 = c0237x0.f3686b) != null) {
            return P.m(c2, U.c.d(j2), U.c.e(j2), null, null);
        }
        return true;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z2;
        i iVar = this.f3381m;
        C0095b c0095b = (C0095b) iVar.f33e;
        Canvas canvas2 = c0095b.f1748a;
        c0095b.f1748a = canvas;
        if (getManualClipPath() == null && canvas.isHardwareAccelerated()) {
            z2 = false;
        } else {
            c0095b.i();
            this.f3376h.a(c0095b);
            z2 = true;
        }
        C0 c2 = this.f;
        if (c2 != null) {
            c2.g(c0095b, null);
        }
        if (z2) {
            c0095b.a();
        }
        ((C0095b) iVar.f33e).f1748a = canvas2;
        setInvalidated(false);
    }

    @Override // p024j0.c0
    public final void e() {
        setInvalidated(false);
        C0234w c0234w = this.f3373d;
        c0234w.f3616C = true;
        this.f = null;
        this.f3375g = null;
        c0234w.B(this);
        this.f3374e.removeViewInLayout(this);
    }

    @Override // p024j0.c0
    public final long f(long j2, boolean z2) {
        C0231u0 c0231u0 = this.f3382n;
        if (!z2) {
            return AbstractC0106m.r(c0231u0.b(this), j2);
        }
        float[] fArrA = c0231u0.a(this);
        if (fArrA != null) {
            return AbstractC0106m.r(fArrA, j2);
        }
        return 9187343241974906880L;
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // p024j0.c0
    public final void g(long j2) {
        int i2 = (int) (j2 >> 32);
        int left = getLeft();
        C0231u0 c0231u0 = this.f3382n;
        if (i2 != left) {
            offsetLeftAndRight(i2 - getLeft());
            c0231u0.c();
        }
        int i3 = (int) (j2 & 4294967295L);
        if (i3 != getTop()) {
            offsetTopAndBottom(i3 - getTop());
            c0231u0.c();
        }
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    public final C0222p0 getContainer() {
        return this.f3374e;
    }

    public long getLayerId() {
        return this.f3385q;
    }

    public final C0234w getOwnerView() {
        return this.f3373d;
    }

    public long getOwnerViewId() {
        return J0.a(this.f3373d);
    }

    @Override // p024j0.c0
    public final void h() {
        if (!this.f3379k || f3372w) {
            return;
        }
        P.t(this);
        setInvalidated(false);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f3384p;
    }

    @Override // p024j0.c0
    public final void i(F f) {
        C0034r0 c0034r0;
        int i2 = f.f1699d | this.f3386r;
        if ((i2 & 4096) != 0) {
            long j2 = f.f1711q;
            this.f3383o = j2;
            setPivotX(M.a(j2) * getWidth());
            setPivotY(M.b(this.f3383o) * getHeight());
        }
        if ((i2 & 1) != 0) {
            setScaleX(f.f1700e);
        }
        if ((i2 & 2) != 0) {
            setScaleY(f.f);
        }
        if ((i2 & 4) != 0) {
            setAlpha(f.f1701g);
        }
        if ((i2 & 8) != 0) {
            setTranslationX(f.f1702h);
        }
        if ((i2 & 16) != 0) {
            setTranslationY(f.f1703i);
        }
        if ((i2 & 32) != 0) {
            setElevation(f.f1704j);
        }
        if ((i2 & 1024) != 0) {
            setRotation(f.f1709o);
        }
        if ((i2 & 256) != 0) {
            setRotationX(f.f1707m);
        }
        if ((i2 & 512) != 0) {
            setRotationY(f.f1708n);
        }
        if ((i2 & 2048) != 0) {
            setCameraDistancePx(f.f1710p);
        }
        boolean z2 = true;
        boolean z3 = getManualClipPath() != null;
        boolean z4 = f.f1713s;
        n nVar = AbstractC0106m.f1767a;
        boolean z5 = z4 && f.f1712r != nVar;
        if ((i2 & 24576) != 0) {
            this.f3377i = z4 && f.f1712r == nVar;
            k();
            setClipToOutline(z5);
        }
        boolean zC = this.f3376h.c(f.f1718x, f.f1701g, z5, f.f1704j, f.f1715u);
        C0237x0 c0237x0 = this.f3376h;
        if (c0237x0.f3689e) {
            setOutlineProvider(c0237x0.b() != null ? f3368s : null);
        }
        boolean z6 = getManualClipPath() != null;
        if (z3 != z6 || (z6 && zC)) {
            invalidate();
        }
        if (!this.f3380l && getElevation() > 0.0f && (c0034r0 = this.f3375g) != null) {
            c0034r0.d();
        }
        if ((i2 & 7963) != 0) {
            this.f3382n.c();
        }
        int i3 = Build.VERSION.SDK_INT;
        int i4 = i2 & 64;
        M0 m2 = M0.f3389a;
        if (i4 != 0) {
            m2.a(this, AbstractC0106m.z(f.f1705k));
        }
        if ((i2 & 128) != 0) {
            m2.b(this, AbstractC0106m.z(f.f1706l));
        }
        if (i3 >= 31 && (131072 & i2) != 0) {
            N0.f3391a.a(this, null);
        }
        if ((i2 & 32768) != 0) {
            int i5 = f.f1714t;
            if (AbstractC0106m.m(i5, 1)) {
                setLayerType(2, null);
            } else if (AbstractC0106m.m(i5, 2)) {
                setLayerType(0, null);
                z2 = false;
            } else {
                setLayerType(0, null);
            }
            this.f3384p = z2;
        }
        this.f3386r = f.f1699d;
    }

    @Override // android.view.View, p024j0.c0
    public final void invalidate() {
        if (this.f3379k) {
            return;
        }
        setInvalidated(true);
        super.invalidate();
        this.f3373d.invalidate();
    }

    @Override // p024j0.c0
    public final void j(long j2) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        if (i2 == getWidth() && i3 == getHeight()) {
            return;
        }
        setPivotX(M.a(this.f3383o) * i2);
        setPivotY(M.b(this.f3383o) * i3);
        setOutlineProvider(this.f3376h.b() != null ? f3368s : null);
        layout(getLeft(), getTop(), getLeft() + i2, getTop() + i3);
        k();
        this.f3382n.c();
    }

    public final void k() {
        Rect rect;
        if (this.f3377i) {
            Rect rect2 = this.f3378j;
            if (rect2 == null) {
                this.f3378j = new Rect(0, 0, getWidth(), getHeight());
            } else {
                w1.i.b(rect2);
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.f3378j;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    @Override // android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
    }

    public final void setCameraDistancePx(float f) {
        setCameraDistance(f * getResources().getDisplayMetrics().densityDpi);
    }
}
