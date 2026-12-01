package p027k0;

import C.A0;
import C.C0005c0;
import C.C0006d;
import C.C0029o0;
import C.C0043w;
import C.L;
import E.d;
import E0.j;
import F1.C0068o;
import F1.C0076x;
import H0.q;
import I0.t;
import M.C0089b;
import M.p;
import O.n;
import O.o;
import P.a;
import P.f;
import T.s;
import V.AbstractC0106m;
import V.C0095b;
import V.F;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.focus.b;
import androidx.compose.ui.semantics.EmptySemanticsElement;
import androidx.lifecycle.H;
import androidx.lifecycle.InterfaceC0112e;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import p010d0.h;
import p010d0.u;
import p010d0.w;
import p018h0.k;
import p018h0.x;
import p018h0.y;
import p023j.D;
import p023j.v;
import p024j0.A;
import p024j0.AbstractC0174i;
import p024j0.B;
import p024j0.C0167b;
import p024j0.C0179n;
import p024j0.C0181p;
import p024j0.C0190z;
import p024j0.M;
import p024j0.N;
import p024j0.X;
import p024j0.c0;
import p024j0.d0;
import p024j0.f0;
import p024j0.i0;
import p024j0.j0;
import p024j0.l0;
import p030m.AbstractC0248g;
import p033n.AbstractC0274s;
import p035n1.i;
import p039p0.l;
import p041q0.m;
import p055x0.g;
import p057y0.e;
import v1.c;

/* JADX INFO: renamed from: k0.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0234w extends ViewGroup implements d0, j0, InterfaceC0112e {

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static Class f3611B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static Method f3612C0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public c f3613A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final C0226s f3614A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final a f3615B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f3616C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final C0205h f3617D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final f0 f3618E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f3619F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public C0202f0 f3620G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public C0222p0 f3621H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public E0.a f3622I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f3623J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final N f3624K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final C0200e0 f3625L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public long f3626M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final int[] f3627N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final float[] f3628O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final float[] f3629P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public long f3630Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f3631R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public long f3632S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f3633T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final C0029o0 f3634U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final L f3635V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public c f3636W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC0207i f3637a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final ViewTreeObserverOnScrollChangedListenerC0209j f3638b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final ViewTreeObserverOnTouchModeChangeListenerC0211k f3639c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f3640d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final p057y0.c f3641d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3642e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final e f3643e0;
    public final B f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final AtomicReference f3644f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0029o0 f3645g;
    public final C0229t0 g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f3646h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final C0229t0 f3647h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public i f3648i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final C0029o0 f3649i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ViewOnDragListenerC0220o0 f3650j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f3651j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final P0 f3652k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final C0029o0 f3653k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final A0.i f3654l;
    public final Z.b l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0190z f3655m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final p001a0.c f3656m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0234w f3657n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final p021i0.b f3658n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final m f3659o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final Y f3660o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final J f3661p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public MotionEvent f3662p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Q.e f3663q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public long f3664q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C0203g f3665r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final I1.i f3666r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final I1.i f3667s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final d f3668s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final f f3669t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final RunnableC0232v f3670t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayList f3671u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final H0.a f3672u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ArrayList f3673v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f3674v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f3675w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final C0230u f3676w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f3677x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final C0204g0 f3678x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final p010d0.e f3679y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f3680y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Y.a f3681z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final l f3682z0;

    /* JADX WARN: Type inference failed for: r2v15, types: [k0.i] */
    /* JADX WARN: Type inference failed for: r2v16, types: [k0.j] */
    /* JADX WARN: Type inference failed for: r2v17, types: [k0.k] */
    public C0234w(Context context, i iVar) {
        j jVar;
        super(context);
        this.f3640d = 9205357640488583168L;
        this.f3642e = true;
        this.f = new B();
        E0.d dVarA = p000a.a.a(context);
        C0005c0 c0005c0 = C0005c0.f446g;
        this.f3645g = C0006d.E(dVarA, c0005c0);
        p041q0.c cVar = new p041q0.c();
        EmptySemanticsElement emptySemanticsElement = new EmptySemanticsElement(cVar);
        this.f3646h = new b(new q(1, this, C0234w.class, "registerOnEndApplyChangesListener", "registerOnEndApplyChangesListener(Lkotlin/jvm/functions/Function0;)V", 0, 2), new C0219o(2, this, C0234w.class, "onRequestFocusForOwner", "onRequestFocusForOwner-7o62pno(Landroidx/compose/ui/focus/FocusDirection;Landroidx/compose/ui/geometry/Rect;)Z", 0), new T.e(0, this, C0234w.class, "onClearFocusForOwner", "onClearFocusForOwner()V", 0, 3), new C0221p(this, C0234w.class, "layoutDirection", "getLayoutDirection()Landroidx/compose/ui/unit/LayoutDirection;", 0));
        ViewOnDragListenerC0220o0 viewOnDragListenerC0220o0 = new ViewOnDragListenerC0220o0();
        this.f3648i = iVar;
        this.f3650j = viewOnDragListenerC0220o0;
        this.f3652k = new P0();
        o oVarA = androidx.compose.ui.input.key.a.a(O.l.f1545a, new r(this, 0));
        o oVarA2 = androidx.compose.ui.input.rotary.a.a();
        this.f3654l = new A0.i(12);
        C0190z c0190z = new C0190z(3, 0, false);
        c0190z.O(y.f2768a);
        c0190z.M(getDensity());
        c0190z.P(emptySemanticsElement.d(oVarA2).d(oVarA).d(((b) getFocusOwner()).f2170g).d(viewOnDragListenerC0220o0.f3568c));
        this.f3655m = c0190z;
        this.f3657n = this;
        this.f3659o = new m(getRoot(), cVar);
        J j2 = new J(this);
        this.f3661p = j2;
        this.f3663q = new Q.e(this, new T.e(0, this, P.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", 1, 2));
        C0203g c0203g = new C0203g();
        Object systemService = context.getSystemService("accessibility");
        w1.i.c(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.f3665r = c0203g;
        this.f3667s = new I1.i(this);
        this.f3669t = new f();
        this.f3671u = new ArrayList();
        this.f3679y = new p010d0.e();
        C0190z root = getRoot();
        Y.a aVar = new Y.a();
        aVar.f1942b = root;
        C0181p c0181p = (C0181p) root.f3271z.f549c;
        A0.o oVar = new A0.o();
        oVar.f40a = c0181p;
        oVar.f41b = new h(0);
        oVar.f42c = new v(10);
        aVar.f1943c = oVar;
        aVar.f1944d = new A0.i(17);
        aVar.f1945e = new C0179n();
        this.f3681z = aVar;
        this.f3613A = C0217n.f;
        this.f3615B = new a(this, getAutofillTree());
        this.f3617D = new C0205h(context);
        this.f3618E = new f0(new r(this, 1));
        this.f3624K = new N(getRoot());
        this.f3625L = new C0200e0(ViewConfiguration.get(context));
        this.f3626M = p004b0.c.d(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.f3627N = new int[]{0, 0};
        AbstractC0106m.k();
        this.f3628O = AbstractC0106m.k();
        this.f3629P = AbstractC0106m.k();
        this.f3630Q = -1L;
        this.f3632S = 9187343241974906880L;
        this.f3633T = true;
        C0005c0 c0005c1 = C0005c0.f448i;
        this.f3634U = C0006d.E(null, c0005c1);
        this.f3635V = C0006d.y(new C0230u(this, 1));
        this.f3637a0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: k0.i
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f3524a.G();
            }
        };
        this.f3638b0 = new ViewTreeObserver.OnScrollChangedListener() { // from class: k0.j
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.f3526a.G();
            }
        };
        this.f3639c0 = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: k0.k
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z2) {
                p001a0.c cVar2 = this.f3529a.f3656m0;
                int i2 = z2 ? 1 : 2;
                cVar2.getClass();
                cVar2.f2003a.setValue(new p001a0.a(i2));
            }
        };
        this.f3641d0 = new p057y0.c(getView(), this);
        e eVar = new e();
        new AtomicReference(null);
        this.f3643e0 = eVar;
        this.f3644f0 = new AtomicReference(null);
        getTextInputService();
        this.g0 = new C0229t0();
        this.f3647h0 = new C0229t0();
        this.f3649i0 = C0006d.E(g.a(context), c0005c0);
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = Build.VERSION.SDK_INT;
        this.f3651j0 = i2 >= 31 ? configuration.fontWeightAdjustment : 0;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        j jVar2 = j.f732d;
        if (layoutDirection != 0) {
            jVar = layoutDirection != 1 ? null : j.f733e;
        } else {
            jVar = jVar2;
        }
        this.f3653k0 = C0006d.E(jVar != null ? jVar : jVar2, c0005c1);
        this.l0 = new Z.b(this);
        this.f3656m0 = new p001a0.c(isInTouchMode() ? 1 : 2);
        p021i0.b bVar = new p021i0.b();
        new d(new C0167b[16]);
        new d(new p004b0.c[16]);
        new d(new C0190z[16]);
        new d(new p004b0.c[16]);
        this.f3658n0 = bVar;
        this.f3660o0 = new Y(this);
        this.f3666r0 = new I1.i(11);
        this.f3668s0 = new d(new v1.a[16]);
        this.f3670t0 = new RunnableC0232v(this);
        this.f3672u0 = new H0.a(7, this);
        this.f3676w0 = new C0230u(this, 0);
        this.f3678x0 = new C0204g0();
        addOnAttachStateChangeListener(this.f3663q);
        setWillNotDraw(false);
        setFocusable(true);
        O.f3392a.a(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        R0.g.a(this, j2);
        setOnDragListener(viewOnDragListenerC0220o0);
        getRoot().d(this);
        K.f3367a.a(this);
        this.f3682z0 = i2 >= 31 ? new l() : null;
        this.f3614A0 = new C0226s(this);
    }

    public static final void e(C0234w c0234w, int i2, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        int iE;
        J j2 = c0234w.f3661p;
        if (w1.i.a(str, j2.f3336E)) {
            int iE2 = j2.f3334C.e(i2);
            if (iE2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iE2);
                return;
            }
            return;
        }
        if (!w1.i.a(str, j2.f3337F) || (iE = j2.f3335D.e(i2)) == -1) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, iE);
    }

    @p025j1.a
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C0213l get_viewTreeOwners() {
        return (C0213l) this.f3634U.getValue();
    }

    public static final boolean h(C0234w c0234w, T.b bVar, U.d dVar) {
        Integer numI;
        if (c0234w.isFocused() || c0234w.hasFocus()) {
            return true;
        }
        return super.requestFocus((bVar == null || (numI = T.d.I(bVar.f1634a)) == null) ? 130 : numI.intValue(), dVar != null ? AbstractC0106m.y(dVar) : null);
    }

    public static void i(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt instanceof C0234w) {
                ((C0234w) childAt).u();
            } else if (childAt instanceof ViewGroup) {
                i((ViewGroup) childAt);
            }
        }
    }

    public static long j(int i2) {
        long j2;
        long j3;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                j2 = ((long) 0) << 32;
                size = Integer.MAX_VALUE;
            } else {
                if (mode != 1073741824) {
                    throw new IllegalStateException();
                }
                j3 = size;
                j2 = j3 << 32;
            }
            return j2 | j3;
        }
        j2 = ((long) 0) << 32;
        j3 = size;
        return j2 | j3;
    }

    public static void m(C0190z c0190z) {
        c0190z.w();
        d dVarT = c0190z.t();
        int i2 = dVarT.f;
        if (i2 > 0) {
            Object[] objArr = dVarT.f706d;
            int i3 = 0;
            do {
                m((C0190z) objArr[i3]);
                i3++;
            } while (i3 < i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:35:0x0079  */
    public static boolean o(MotionEvent motionEvent) {
        boolean z2;
        float x2 = motionEvent.getX();
        if (Float.isInfinite(x2) || Float.isNaN(x2)) {
            z2 = true;
        } else {
            float y2 = motionEvent.getY();
            if (Float.isInfinite(y2) || Float.isNaN(y2)) {
                z2 = true;
            } else {
                float rawX = motionEvent.getRawX();
                if (Float.isInfinite(rawX) || Float.isNaN(rawX)) {
                    z2 = true;
                } else {
                    float rawY = motionEvent.getRawY();
                    if (Float.isInfinite(rawY) || Float.isNaN(rawY)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
            }
        }
        if (!z2) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i2 = 1; i2 < pointerCount; i2++) {
                float x3 = motionEvent.getX(i2);
                if (Float.isInfinite(x3) || Float.isNaN(x3)) {
                    z2 = true;
                } else {
                    float y3 = motionEvent.getY(i2);
                    if (Float.isInfinite(y3) || Float.isNaN(y3) || !C0235w0.f3683a.a(motionEvent, i2)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    break;
                }
            }
        }
        return z2;
    }

    private void setDensity(E0.b bVar) {
        this.f3645g.setValue(bVar);
    }

    private void setFontFamilyResolver(p055x0.d dVar) {
        this.f3649i0.setValue(dVar);
    }

    private void setLayoutDirection(j jVar) {
        this.f3653k0.setValue(jVar);
    }

    private final void set_viewTreeOwners(C0213l c0213l) {
        this.f3634U.setValue(c0213l);
    }

    public final void A() {
        if (this.f3631R) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.f3630Q) {
            this.f3630Q = jCurrentAnimationTimeMillis;
            C0204g0 c0204g0 = this.f3678x0;
            float[] fArr = this.f3628O;
            c0204g0.a(this, fArr);
            P.k(fArr, this.f3629P);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.f3627N;
            view.getLocationOnScreen(iArr);
            float f = iArr[0];
            float f2 = iArr[1];
            view.getLocationInWindow(iArr);
            this.f3632S = p000a.a.b(f - iArr[0], f2 - iArr[1]);
        }
    }

    public final void B(c0 c0Var) {
        I1.i iVar;
        Reference referencePoll;
        d dVar;
        if (this.f3621H != null) {
            t tVar = K0.f3368s;
        }
        do {
            iVar = this.f3666r0;
            referencePoll = ((ReferenceQueue) iVar.f).poll();
            dVar = (d) iVar.f1145e;
            if (referencePoll != null) {
                dVar.l(referencePoll);
            }
        } while (referencePoll != null);
        dVar.b(new WeakReference(c0Var, (ReferenceQueue) iVar.f));
    }

    public final void C(C0190z c0190z) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (c0190z != null) {
            while (c0190z != null && c0190z.f3239A.f3096q.f3068n == 1) {
                if (!this.f3623J) {
                    C0190z c0190zQ = c0190z.q();
                    if (c0190zQ == null) {
                        break;
                    }
                    long j2 = ((C0181p) c0190zQ.f3271z.f549c).f2762g;
                    if (E0.a.f(j2) && E0.a.e(j2)) {
                        break;
                    }
                }
                c0190z = c0190z.q();
            }
            if (c0190z == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final long D(long j2) {
        A();
        return AbstractC0106m.r(this.f3629P, p000a.a.b(U.c.d(j2) - U.c.d(this.f3632S), U.c.e(j2) - U.c.e(this.f3632S)));
    }

    public final int E(MotionEvent motionEvent) {
        Object obj;
        int iC = 0;
        if (this.f3680y0) {
            this.f3680y0 = false;
            int metaState = motionEvent.getMetaState();
            this.f3652k.getClass();
            P0.f3395b.setValue(new w(metaState));
        }
        p010d0.e eVar = this.f3679y;
        I1.i iVarA = eVar.a(motionEvent, this);
        Y.a aVar = this.f3681z;
        if (iVarA != null) {
            ArrayList arrayList = (ArrayList) iVarA.f1145e;
            int size = arrayList.size() - 1;
            if (size < 0) {
                obj = null;
                break;
            }
            while (true) {
                int i2 = size - 1;
                obj = arrayList.get(size);
                if (((u) obj).f2479e) {
                    break;
                }
                if (i2 < 0) {
                    obj = null;
                    break;
                }
                size = i2;
            }
            u uVar = (u) obj;
            if (uVar != null) {
                this.f3640d = uVar.f2478d;
            }
            iC = aVar.c(iVarA, this, p(motionEvent));
            int actionMasked = motionEvent.getActionMasked();
            if ((actionMasked == 0 || actionMasked == 5) && (iC & 1) == 0) {
                int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                eVar.f2433c.delete(pointerId);
                eVar.f2432b.delete(pointerId);
            }
        } else {
            aVar.d();
        }
        return iC;
    }

    public final void F(MotionEvent motionEvent, int i2, long j2, boolean z2) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i2 != 9 && i2 != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i3 = 0; i3 < pointerCount; i3++) {
            pointerPropertiesArr[i3] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i4 = 0; i4 < pointerCount; i4++) {
            pointerCoordsArr[i4] = new MotionEvent.PointerCoords();
        }
        int i5 = 0;
        while (i5 < pointerCount) {
            int i6 = ((actionIndex < 0 || i5 < actionIndex) ? 0 : 1) + i5;
            motionEvent.getPointerProperties(i6, pointerPropertiesArr[i5]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i5];
            motionEvent.getPointerCoords(i6, pointerCoords);
            long jR = r(p000a.a.b(pointerCoords.x, pointerCoords.y));
            pointerCoords.x = U.c.d(jR);
            pointerCoords.y = U.c.e(jR);
            i5++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j2 : motionEvent.getDownTime(), j2, i2, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z2 ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        I1.i iVarA = this.f3679y.a(motionEventObtain, this);
        w1.i.b(iVarA);
        this.f3681z.c(iVarA, this, true);
        motionEventObtain.recycle();
    }

    public final void G() {
        int[] iArr = this.f3627N;
        getLocationOnScreen(iArr);
        long j2 = this.f3626M;
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        boolean z2 = false;
        int i4 = iArr[0];
        if (i2 != i4 || i3 != iArr[1]) {
            this.f3626M = p004b0.c.d(i4, iArr[1]);
            if (i2 != Integer.MAX_VALUE && i3 != Integer.MAX_VALUE) {
                getRoot().f3239A.f3096q.a0();
                z2 = true;
            }
        }
        this.f3624K.a(z2);
    }

    @Override // androidx.lifecycle.InterfaceC0112e
    public final void a(androidx.lifecycle.t tVar) {
        setShowLayoutBounds(C0229t0.a());
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        a aVar = this.f3615B;
        if (aVar != null) {
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                int iKeyAt = sparseArray.keyAt(i2);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(iKeyAt);
                P.d dVar = P.d.f1562a;
                if (dVar.d(autofillValue)) {
                    dVar.i(autofillValue).toString();
                    if (aVar.f1559b.f1564a.get(Integer.valueOf(iKeyAt)) != null) {
                        throw new ClassCastException();
                    }
                } else {
                    if (dVar.b(autofillValue)) {
                        throw new C0076x("An operation is not implemented: b/138604541: Add onFill() callback for date");
                    }
                    if (dVar.c(autofillValue)) {
                        throw new C0076x("An operation is not implemented: b/138604541: Add onFill() callback for list");
                    }
                    if (dVar.e(autofillValue)) {
                        throw new C0076x("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i2) {
        return this.f3661p.f(false, i2, this.f3640d);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i2) {
        return this.f3661p.f(true, i2, this.f3640d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z2;
        if (!isAttachedToWindow()) {
            m(getRoot());
        }
        s(true);
        synchronized (p.f1419b) {
            D d2 = ((C0089b) p.f1425i.get()).f1386h;
            z2 = d2 != null && d2.h();
        }
        if (z2) {
            p.a();
        }
        this.f3675w = true;
        A0.i iVar = this.f3654l;
        C0095b c0095b = (C0095b) iVar.f33e;
        Canvas canvas2 = c0095b.f1748a;
        c0095b.f1748a = canvas;
        getRoot().j(c0095b, null);
        ((C0095b) iVar.f33e).f1748a = canvas2;
        if (!this.f3671u.isEmpty()) {
            int size = this.f3671u.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((c0) this.f3671u.get(i2)).h();
            }
        }
        if (K0.f3372w) {
            int iSave = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
        }
        this.f3671u.clear();
        this.f3675w = false;
        ArrayList arrayList = this.f3673v;
        if (arrayList != null) {
            this.f3671u.addAll(arrayList);
            arrayList.clear();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        p014f0.a aVar;
        int size;
        C0043w c0043w;
        n nVarE;
        C0043w c0043w2;
        if (this.f3674v0) {
            H0.a aVar2 = this.f3672u0;
            removeCallbacks(aVar2);
            if (motionEvent.getActionMasked() == 8) {
                this.f3674v0 = false;
            } else {
                aVar2.run();
            }
        }
        if (motionEvent.getActionMasked() != 8) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (o(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (!motionEvent.isFromSource(4194304)) {
            return (l(motionEvent) & 1) != 0;
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        motionEvent.getAxisValue(26);
        getContext();
        R0.h.b(viewConfiguration);
        getContext();
        R0.h.a(viewConfiguration);
        motionEvent.getEventTime();
        motionEvent.getDeviceId();
        b bVar = (b) getFocusOwner();
        if (bVar.f2169e.a()) {
            throw new IllegalStateException("Dispatching rotary event while focus system is invalidated.");
        }
        s sVarG = T.d.g(bVar.f2168d);
        if (sVarG != null) {
            n nVar = sVarG.f1546d;
            if (!nVar.f1557p) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            C0190z c0190zL = p000a.a.L(sVarG);
            loop0: while (true) {
                if (c0190zL == null) {
                    nVarE = null;
                    break;
                }
                if ((((n) c0190zL.f3271z.f).f1548g & 16384) != 0) {
                    while (nVar != null) {
                        if ((nVar.f & 16384) != 0) {
                            d dVar = null;
                            nVarE = nVar;
                            while (nVarE != null) {
                                if (nVarE instanceof p014f0.a) {
                                    break loop0;
                                }
                                if ((nVarE.f & 16384) != 0 && (nVarE instanceof AbstractC0174i)) {
                                    int i2 = 0;
                                    for (n nVar2 = ((AbstractC0174i) nVarE).f3207r; nVar2 != null; nVar2 = nVar2.f1550i) {
                                        if ((nVar2.f & 16384) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                nVarE = nVar2;
                                            } else {
                                                if (dVar == null) {
                                                    dVar = new d(new n[16]);
                                                }
                                                if (nVarE != null) {
                                                    dVar.b(nVarE);
                                                    nVarE = null;
                                                }
                                                dVar.b(nVar2);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                nVarE = p000a.a.e(dVar);
                            }
                        }
                        nVar = nVar.f1549h;
                    }
                }
                c0190zL = c0190zL.q();
                nVar = (c0190zL == null || (c0043w2 = c0190zL.f3271z) == null) ? null : (l0) c0043w2.f551e;
            }
            aVar = (p014f0.a) nVarE;
        } else {
            aVar = null;
        }
        if (aVar == null) {
            return false;
        }
        p014f0.a aVar3 = aVar;
        n nVar3 = aVar3.f1546d;
        if (!nVar3.f1557p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        n nVar4 = nVar3.f1549h;
        C0190z c0190zL2 = p000a.a.L(aVar);
        ArrayList arrayList = null;
        while (c0190zL2 != null) {
            if ((((n) c0190zL2.f3271z.f).f1548g & 16384) != 0) {
                while (nVar4 != null) {
                    if ((nVar4.f & 16384) != 0) {
                        n nVarE2 = nVar4;
                        d dVar2 = null;
                        while (nVarE2 != null) {
                            if (nVarE2 instanceof p014f0.a) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(nVarE2);
                            } else if ((nVarE2.f & 16384) != 0 && (nVarE2 instanceof AbstractC0174i)) {
                                int i3 = 0;
                                for (n nVar5 = ((AbstractC0174i) nVarE2).f3207r; nVar5 != null; nVar5 = nVar5.f1550i) {
                                    if ((nVar5.f & 16384) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            nVarE2 = nVar5;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new d(new n[16]);
                                            }
                                            if (nVarE2 != null) {
                                                dVar2.b(nVarE2);
                                                nVarE2 = null;
                                            }
                                            dVar2.b(nVar5);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            nVarE2 = p000a.a.e(dVar2);
                        }
                    }
                    nVar4 = nVar4.f1549h;
                }
            }
            c0190zL2 = c0190zL2.q();
            nVar4 = (c0190zL2 == null || (c0043w = c0190zL2.f3271z) == null) ? null : (l0) c0043w.f551e;
        }
        if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
            while (true) {
                int i4 = size - 1;
                ((p014f0.a) arrayList.get(size)).getClass();
                if (i4 < 0) {
                    break;
                }
                size = i4;
            }
        }
        n nVarE3 = aVar3.f1546d;
        d dVar3 = null;
        while (nVarE3 != null) {
            if (nVarE3 instanceof p014f0.a) {
            } else if ((nVarE3.f & 16384) != 0 && (nVarE3 instanceof AbstractC0174i)) {
                int i5 = 0;
                for (n nVar6 = ((AbstractC0174i) nVarE3).f3207r; nVar6 != null; nVar6 = nVar6.f1550i) {
                    if ((nVar6.f & 16384) != 0) {
                        i5++;
                        if (i5 == 1) {
                            nVarE3 = nVar6;
                        } else {
                            if (dVar3 == null) {
                                dVar3 = new d(new n[16]);
                            }
                            if (nVarE3 != null) {
                                dVar3.b(nVarE3);
                                nVarE3 = null;
                            }
                            dVar3.b(nVar6);
                        }
                    }
                }
                if (i5 == 1) {
                }
            }
            nVarE3 = p000a.a.e(dVar3);
        }
        n nVarE4 = aVar3.f1546d;
        d dVar4 = null;
        while (nVarE4 != null) {
            if (nVarE4 instanceof p014f0.a) {
            } else if ((nVarE4.f & 16384) != 0 && (nVarE4 instanceof AbstractC0174i)) {
                int i6 = 0;
                for (n nVar7 = ((AbstractC0174i) nVarE4).f3207r; nVar7 != null; nVar7 = nVar7.f1550i) {
                    if ((nVar7.f & 16384) != 0) {
                        i6++;
                        if (i6 == 1) {
                            nVarE4 = nVar7;
                        } else {
                            if (dVar4 == null) {
                                dVar4 = new d(new n[16]);
                            }
                            if (nVarE4 != null) {
                                dVar4.b(nVarE4);
                                nVarE4 = null;
                            }
                            dVar4.b(nVar7);
                        }
                    }
                }
                if (i6 == 1) {
                }
            }
            nVarE4 = p000a.a.e(dVar4);
        }
        if (arrayList == null) {
            return false;
        }
        int size2 = arrayList.size();
        for (int i7 = 0; i7 < size2; i7++) {
            C0217n c0217n = ((p014f0.a) arrayList.get(i7)).f2532q;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i2;
        boolean z2 = this.f3674v0;
        H0.a aVar = this.f3672u0;
        if (z2) {
            removeCallbacks(aVar);
            aVar.run();
        }
        if (o(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        J j2 = this.f3661p;
        AccessibilityManager accessibilityManager = j2.f3347g;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            C0234w c0234w = j2.f3345d;
            if (action == 7 || action == 9) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                c0234w.s(true);
                C0179n c0179n = new C0179n();
                C0190z root = c0234w.getRoot();
                long jB = p000a.a.b(x2, y2);
                C0043w c0043w = root.f3271z;
                X x3 = (X) c0043w.f550d;
                F f = X.f3157H;
                ((X) c0043w.f550d).G0(X.f3160K, x3.z0(jB, true), c0179n, true, true);
                int iX = p028k1.m.X(c0179n);
                while (true) {
                    if (-1 < iX) {
                        Object obj = c0179n.f3216d[iX];
                        w1.i.c(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                        C0190z c0190zL = p000a.a.L((n) obj);
                        if (c0234w.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(c0190zL) == null) {
                            if (c0190zL.f3271z.f(8)) {
                                int iX2 = j2.x(c0190zL.f3251e);
                                if (P.l(AbstractC0274s.a(c0190zL, false))) {
                                    i2 = iX2;
                                    break;
                                }
                            }
                            iX--;
                        }
                    }
                    i2 = Integer.MIN_VALUE;
                    break;
                }
                c0234w.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                int i3 = j2.f3346e;
                if (i3 != i2) {
                    j2.f3346e = i2;
                    J.B(j2, i2, 128, null, 12);
                    J.B(j2, i3, 256, null, 12);
                }
            } else if (action == 10) {
                int i4 = j2.f3346e;
                if (i4 == Integer.MIN_VALUE) {
                    c0234w.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                } else if (i4 != Integer.MIN_VALUE) {
                    j2.f3346e = Integer.MIN_VALUE;
                    J.B(j2, Integer.MIN_VALUE, 128, null, 12);
                    J.B(j2, i4, 256, null, 12);
                }
            }
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10 && p(motionEvent)) {
                if (motionEvent.getToolType(0) == 3 && motionEvent.getButtonState() != 0) {
                    return false;
                }
                MotionEvent motionEvent2 = this.f3662p0;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                this.f3662p0 = MotionEvent.obtainNoHistory(motionEvent);
                this.f3674v0 = true;
                postDelayed(aVar, 8L);
                return false;
            }
        } else if (!q(motionEvent)) {
            return false;
        }
        return (l(motionEvent) & 1) != 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return ((b) getFocusOwner()).b(keyEvent, new A0(this, 6, keyEvent));
        }
        int metaState = keyEvent.getMetaState();
        this.f3652k.getClass();
        P0.f3395b.setValue(new w(metaState));
        return ((b) getFocusOwner()).b(keyEvent, T.g.f) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        C0043w c0043w;
        if (isFocused()) {
            b bVar = (b) getFocusOwner();
            if (bVar.f2169e.a()) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            } else {
                s sVarG = T.d.g(bVar.f2168d);
                if (sVarG != null) {
                    n nVar = sVarG.f1546d;
                    if (!nVar.f1557p) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    C0190z c0190zL = p000a.a.L(sVarG);
                    while (c0190zL != null) {
                        if ((((n) c0190zL.f3271z.f).f1548g & 131072) != 0) {
                            while (nVar != null) {
                                if ((nVar.f & 131072) != 0) {
                                    n nVarE = nVar;
                                    d dVar = null;
                                    while (nVarE != null) {
                                        if ((nVarE.f & 131072) != 0 && (nVarE instanceof AbstractC0174i)) {
                                            int i2 = 0;
                                            for (n nVar2 = ((AbstractC0174i) nVarE).f3207r; nVar2 != null; nVar2 = nVar2.f1550i) {
                                                if ((nVar2.f & 131072) != 0) {
                                                    i2++;
                                                    if (i2 == 1) {
                                                        nVarE = nVar2;
                                                    } else {
                                                        if (dVar == null) {
                                                            dVar = new d(new n[16]);
                                                        }
                                                        if (nVarE != null) {
                                                            dVar.b(nVarE);
                                                            nVarE = null;
                                                        }
                                                        dVar.b(nVar2);
                                                    }
                                                }
                                            }
                                            if (i2 == 1) {
                                            }
                                        }
                                        nVarE = p000a.a.e(dVar);
                                    }
                                }
                                nVar = nVar.f1549h;
                            }
                        }
                        c0190zL = c0190zL.q();
                        nVar = (c0190zL == null || (c0043w = c0190zL.f3271z) == null) ? null : (l0) c0043w.f551e;
                    }
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f3674v0) {
            H0.a aVar = this.f3672u0;
            removeCallbacks(aVar);
            MotionEvent motionEvent2 = this.f3662p0;
            w1.i.b(motionEvent2);
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.f3674v0 = false;
            } else {
                aVar.run();
            }
        }
        if (o(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && !q(motionEvent)) {
            return false;
        }
        int iL = l(motionEvent);
        if ((iL & 2) != 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return (iL & 1) != 0;
    }

    public final View findViewByAccessibilityIdTraversal(int i2) throws IllegalAccessException, InvocationTargetException {
        try {
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i2));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i2) {
        if (view != null) {
            U.d dVarD = T.d.d(view);
            T.b bVarJ = T.d.J(i2);
            if (w1.i.a(((b) getFocusOwner()).c(bVarJ != null ? bVarJ.f1634a : 6, dVarD, C0217n.f3559g), Boolean.TRUE)) {
                return this;
            }
        }
        return super.focusSearch(view, i2);
    }

    public final C0202f0 getAndroidViewsHandler$ui_release() {
        if (this.f3620G == null) {
            C0202f0 c0202f0 = new C0202f0(getContext());
            this.f3620G = c0202f0;
            addView(c0202f0, -1);
            requestLayout();
        }
        C0202f0 c0202f1 = this.f3620G;
        w1.i.b(c0202f1);
        return c0202f1;
    }

    public P.b getAutofill() {
        return this.f3615B;
    }

    public f getAutofillTree() {
        return this.f3669t;
    }

    public final c getConfigurationChangeObserver() {
        return this.f3613A;
    }

    public final Q.e getContentCaptureManager$ui_release() {
        return this.f3663q;
    }

    public i getCoroutineContext() {
        return this.f3648i;
    }

    public E0.b getDensity() {
        return (E0.b) this.f3645g.getValue();
    }

    public R.a getDragAndDropManager() {
        return this.f3650j;
    }

    public T.h getFocusOwner() {
        return this.f3646h;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        p025j1.l lVar;
        U.d dVarV = v();
        if (dVarV != null) {
            rect.left = Math.round(dVarV.f1683a);
            rect.top = Math.round(dVarV.f1684b);
            rect.right = Math.round(dVarV.f1685c);
            rect.bottom = Math.round(dVarV.f1686d);
            lVar = p025j1.l.f3281a;
        } else {
            lVar = null;
        }
        if (lVar == null) {
            super.getFocusedRect(rect);
        }
    }

    public p055x0.d getFontFamilyResolver() {
        return (p055x0.d) this.f3649i0.getValue();
    }

    public p055x0.c getFontLoader() {
        return this.f3647h0;
    }

    public V.v getGraphicsContext() {
        return this.f3667s;
    }

    public Z.a getHapticFeedBack() {
        return this.l0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.f3624K.f3129b.l();
    }

    public p001a0.b getInputModeManager() {
        return this.f3656m0;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.f3630Q;
    }

    @Override // android.view.View, android.view.ViewParent
    public j getLayoutDirection() {
        return (j) this.f3653k0.getValue();
    }

    public long getMeasureIteration() {
        N n2 = this.f3624K;
        if (n2.f3130c) {
            return n2.f3133g;
        }
        p000a.a.S("measureIteration should be only used during the measure/layout pass");
        throw null;
    }

    public p021i0.b getModifierLocalManager() {
        return this.f3658n0;
    }

    public p018h0.u getPlacementScope() {
        int i2 = x.f2767b;
        return new k(1, this);
    }

    public p010d0.p getPointerIconService() {
        return this.f3614A0;
    }

    public C0190z getRoot() {
        return this.f3655m;
    }

    public j0 getRootForTest() {
        return this.f3657n;
    }

    public final boolean getScrollCaptureInProgress$ui_release() {
        l lVar;
        if (Build.VERSION.SDK_INT < 31 || (lVar = this.f3682z0) == null) {
            return false;
        }
        return ((Boolean) lVar.f4487a.getValue()).booleanValue();
    }

    public m getSemanticsOwner() {
        return this.f3659o;
    }

    public B getSharedDrawScope() {
        return this.f;
    }

    public boolean getShowLayoutBounds() {
        return this.f3619F;
    }

    public f0 getSnapshotObserver() {
        return this.f3618E;
    }

    public E0 getSoftwareKeyboardController() {
        return this.g0;
    }

    public e getTextInputService() {
        return this.f3643e0;
    }

    public F0 getTextToolbar() {
        return this.f3660o0;
    }

    public View getView() {
        return this;
    }

    public I0 getViewConfiguration() {
        return this.f3625L;
    }

    public final C0213l getViewTreeOwners() {
        return (C0213l) this.f3635V.getValue();
    }

    public O0 getWindowInfo() {
        return this.f3652k;
    }

    public final void k(C0190z c0190z, boolean z2) {
        this.f3624K.d(c0190z, z2);
    }

    public final int l(MotionEvent motionEvent) {
        int actionMasked;
        float[] fArr = this.f3628O;
        removeCallbacks(this.f3670t0);
        try {
            this.f3630Q = AnimationUtils.currentAnimationTimeMillis();
            this.f3678x0.a(this, fArr);
            P.k(fArr, this.f3629P);
            long jR = AbstractC0106m.r(fArr, p000a.a.b(motionEvent.getX(), motionEvent.getY()));
            this.f3632S = p000a.a.b(motionEvent.getRawX() - U.c.d(jR), motionEvent.getRawY() - U.c.e(jR));
            boolean z2 = true;
            this.f3631R = true;
            s(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent2 = this.f3662p0;
                boolean z3 = motionEvent2 != null && motionEvent2.getToolType(0) == 3;
                Y.a aVar = this.f3681z;
                if (motionEvent2 != null) {
                    if ((motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) ? false : true) {
                        if (motionEvent2.getButtonState() != 0 || (actionMasked = motionEvent2.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                            aVar.d();
                        } else if (motionEvent2.getActionMasked() != 10 && z3) {
                            F(motionEvent2, 10, motionEvent2.getEventTime(), true);
                        }
                    }
                }
                boolean z4 = motionEvent.getToolType(0) == 3;
                if (!z3 && z4 && actionMasked2 != 3 && actionMasked2 != 9 && p(motionEvent)) {
                    F(motionEvent, 9, motionEvent.getEventTime(), true);
                }
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                MotionEvent motionEvent3 = this.f3662p0;
                if (motionEvent3 != null && motionEvent3.getAction() == 10) {
                    MotionEvent motionEvent4 = this.f3662p0;
                    int pointerId = motionEvent4 != null ? motionEvent4.getPointerId(0) : -1;
                    int action = motionEvent.getAction();
                    p010d0.e eVar = this.f3679y;
                    if (action == 9 && motionEvent.getHistorySize() == 0) {
                        if (pointerId >= 0) {
                            eVar.f2433c.delete(pointerId);
                            eVar.f2432b.delete(pointerId);
                        }
                    } else if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                        MotionEvent motionEvent5 = this.f3662p0;
                        float x2 = motionEvent5 != null ? motionEvent5.getX() : Float.NaN;
                        MotionEvent motionEvent6 = this.f3662p0;
                        boolean z5 = (x2 == motionEvent.getX() && (motionEvent6 != null ? motionEvent6.getY() : Float.NaN) == motionEvent.getY()) ? false : true;
                        MotionEvent motionEvent7 = this.f3662p0;
                        if ((motionEvent7 != null ? motionEvent7.getEventTime() : -1L) == motionEvent.getEventTime()) {
                            z2 = false;
                        }
                        if (z5 || z2) {
                            if (pointerId >= 0) {
                                eVar.f2433c.delete(pointerId);
                                eVar.f2432b.delete(pointerId);
                            }
                            ((h) ((A0.o) aVar.f1943c).f41b).f2444a.g();
                        }
                    }
                }
                this.f3662p0 = MotionEvent.obtainNoHistory(motionEvent);
                int iE = E(motionEvent);
                Trace.endSection();
                this.f3631R = false;
                return iE;
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            this.f3631R = false;
            throw th2;
        }
    }

    public final void n(C0190z c0190z) {
        int i2 = 0;
        this.f3624K.m(c0190z, false);
        d dVarT = c0190z.t();
        int i3 = dVarT.f;
        if (i3 > 0) {
            Object[] objArr = dVarT.f706d;
            do {
                n((C0190z) objArr[i2]);
                i2++;
            } while (i2 < i3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        androidx.lifecycle.v vVarA;
        androidx.lifecycle.t tVar;
        super.onAttachedToWindow();
        this.f3652k.f3396a.setValue(Boolean.valueOf(hasWindowFocus()));
        n(getRoot());
        m(getRoot());
        getSnapshotObserver().f3197a.d();
        a aVar = this.f3615B;
        if (aVar != null) {
            P.e.f1563a.a(aVar);
        }
        androidx.lifecycle.t tVarB = H.b(this);
        p005b1.f fVarS = p000a.a.s(this);
        C0213l viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (tVarB != null && fVarS != null && (tVarB != (tVar = viewTreeOwners.f3534a) || fVarS != tVar))) {
            if (tVarB == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (fVarS == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (vVarA = viewTreeOwners.f3534a.a()) != null) {
                vVarA.f(this);
            }
            tVarB.a().a(this);
            C0213l c0213l = new C0213l(tVarB, fVarS);
            set_viewTreeOwners(c0213l);
            c cVar = this.f3636W;
            if (cVar != null) {
                cVar.j(c0213l);
            }
            this.f3636W = null;
        }
        int i2 = isInTouchMode() ? 1 : 2;
        p001a0.c cVar2 = this.f3656m0;
        cVar2.getClass();
        cVar2.f2003a.setValue(new p001a0.a(i2));
        C0213l viewTreeOwners2 = getViewTreeOwners();
        androidx.lifecycle.v vVarA2 = viewTreeOwners2 != null ? viewTreeOwners2.f3534a.a() : null;
        if (vVarA2 == null) {
            p000a.a.U("No lifecycle owner exists");
            throw null;
        }
        vVarA2.a(this);
        vVarA2.a(this.f3663q);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f3637a0);
        getViewTreeObserver().addOnScrollChangedListener(this.f3638b0);
        getViewTreeObserver().addOnTouchModeChangeListener(this.f3639c0);
        if (Build.VERSION.SDK_INT >= 31) {
            M.f3388a.b(this);
        }
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        if (this.f3644f0.get() != null) {
            throw new ClassCastException();
        }
        this.f3641d0.getClass();
        return false;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setDensity(p000a.a.a(getContext()));
        int i2 = Build.VERSION.SDK_INT;
        if ((i2 >= 31 ? configuration.fontWeightAdjustment : 0) != this.f3651j0) {
            this.f3651j0 = i2 >= 31 ? configuration.fontWeightAdjustment : 0;
            setFontFamilyResolver(g.a(getContext()));
        }
        this.f3613A.j(configuration);
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        if (this.f3644f0.get() != null) {
            throw new ClassCastException();
        }
        this.f3641d0.getClass();
        return null;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        Q.e eVar = this.f3663q;
        eVar.getClass();
        Q.c.f1577a.b(eVar, jArr, iArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        M.w wVar = getSnapshotObserver().f3197a;
        M.g gVar = wVar.f1450g;
        if (gVar != null) {
            gVar.a();
        }
        wVar.b();
        C0213l viewTreeOwners = getViewTreeOwners();
        androidx.lifecycle.v vVarA = viewTreeOwners != null ? viewTreeOwners.f3534a.a() : null;
        if (vVarA == null) {
            p000a.a.U("No lifecycle owner exists");
            throw null;
        }
        vVarA.f(this.f3663q);
        vVarA.f(this);
        a aVar = this.f3615B;
        if (aVar != null) {
            P.e.f1563a.b(aVar);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f3637a0);
        getViewTreeObserver().removeOnScrollChangedListener(this.f3638b0);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.f3639c0);
        if (Build.VERSION.SDK_INT >= 31) {
            M.f3388a.a(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z2, int i2, Rect rect) {
        super.onFocusChanged(z2, i2, rect);
        if (z2 || hasFocus()) {
            return;
        }
        b bVar = (b) getFocusOwner();
        T.t tVar = bVar.f;
        boolean z3 = tVar.f1670a;
        s sVar = bVar.f2168d;
        if (z3) {
            T.d.e(sVar, true, true);
            return;
        }
        try {
            tVar.f1670a = true;
            T.d.e(sVar, true, true);
        } finally {
            T.t.b(tVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        this.f3624K.h(this.f3676w0);
        this.f3622I = null;
        G();
        if (this.f3620G != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i4 - i2, i5 - i3);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        N n2 = this.f3624K;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                n(getRoot());
            }
            long j2 = j(i2);
            int i4 = (int) (j2 >>> 32);
            int i5 = (int) (j2 & 4294967295L);
            long j3 = j(i3);
            int i6 = (int) (4294967295L & j3);
            int iMin = Math.min((int) (j3 >>> 32), 262142);
            int iMin2 = Integer.MAX_VALUE;
            int iMin3 = i6 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i6, 262142);
            int iJ = p004b0.c.j(iMin3 == Integer.MAX_VALUE ? iMin : iMin3);
            if (i5 != Integer.MAX_VALUE) {
                iMin2 = Math.min(iJ, i5);
            }
            long jA = p004b0.c.a(Math.min(iJ, i4), iMin2, iMin, iMin3);
            E0.a aVar = this.f3622I;
            if (aVar == null) {
                this.f3622I = new E0.a(jA);
                this.f3623J = false;
            } else if (!E0.a.b(aVar.f718a, jA)) {
                this.f3623J = true;
            }
            n2.n(jA);
            n2.i();
            setMeasuredDimension(getRoot().f3239A.f3096q.f2760d, getRoot().f3239A.f3096q.f2761e);
            if (this.f3620G != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().f3239A.f3096q.f2760d, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().f3239A.f3096q.f2761e, 1073741824));
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i2) {
        a aVar;
        if (viewStructure == null || (aVar = this.f3615B) == null) {
            return;
        }
        P.c cVar = P.c.f1561a;
        f fVar = aVar.f1559b;
        int iA = cVar.a(viewStructure, fVar.f1564a.size());
        for (Map.Entry entry : fVar.f1564a.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            if (entry.getValue() != null) {
                throw new ClassCastException();
            }
            ViewStructure viewStructureB = cVar.b(viewStructure, iA);
            if (viewStructureB != null) {
                P.d dVar = P.d.f1562a;
                AutofillId autofillIdA = dVar.a(viewStructure);
                w1.i.b(autofillIdA);
                dVar.g(viewStructureB, autofillIdA, iIntValue);
                cVar.d(viewStructureB, iIntValue, aVar.f1558a.getContext().getPackageName(), null, null);
                dVar.h(viewStructureB, 1);
                throw null;
            }
            iA++;
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        j jVar;
        if (this.f3642e) {
            j jVar2 = j.f732d;
            if (i2 != 0) {
                jVar = i2 != 1 ? null : j.f733e;
            } else {
                jVar = jVar2;
            }
            if (jVar != null) {
                jVar2 = jVar;
            }
            setLayoutDirection(jVar2);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        l lVar;
        if (Build.VERSION.SDK_INT < 31 || (lVar = this.f3682z0) == null) {
            return;
        }
        lVar.a(this, getSemanticsOwner(), getCoroutineContext(), consumer);
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        Q.e eVar = this.f3663q;
        eVar.getClass();
        Q.c.f1577a.c(eVar, longSparseArray);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z2) {
        boolean zA;
        this.f3652k.f3396a.setValue(Boolean.valueOf(z2));
        this.f3680y0 = true;
        super.onWindowFocusChanged(z2);
        if (!z2 || getShowLayoutBounds() == (zA = C0229t0.a())) {
            return;
        }
        setShowLayoutBounds(zA);
        m(getRoot());
    }

    public final boolean p(MotionEvent motionEvent) {
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        return 0.0f <= x2 && x2 <= ((float) getWidth()) && 0.0f <= y2 && y2 <= ((float) getHeight());
    }

    public final boolean q(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.f3662p0) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    public final long r(long j2) {
        A();
        long jR = AbstractC0106m.r(this.f3628O, j2);
        return p000a.a.b(U.c.d(this.f3632S) + U.c.d(jR), U.c.e(this.f3632S) + U.c.e(jR));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i2, Rect rect) {
        if (isFocused()) {
            return true;
        }
        int iOrdinal = ((b) getFocusOwner()).f2168d.x0().ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return super.requestFocus(i2, rect);
        }
        if (iOrdinal != 3) {
            throw new C0068o();
        }
        T.b bVarJ = T.d.J(i2);
        int i3 = bVarJ != null ? bVarJ.f1634a : 7;
        Boolean boolC = ((b) getFocusOwner()).c(i3, rect != null ? new U.d(rect.left, rect.top, rect.right, rect.bottom) : null, new C0228t(i3));
        if (boolC != null) {
            return boolC.booleanValue();
        }
        return false;
    }

    public final void s(boolean z2) {
        C0230u c0230u;
        N n2 = this.f3624K;
        if (n2.f3129b.l() || ((d) n2.f3132e.f1145e).k()) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z2) {
                try {
                    c0230u = this.f3676w0;
                } finally {
                    Trace.endSection();
                }
            } else {
                c0230u = null;
            }
            if (n2.h(c0230u)) {
                requestLayout();
            }
            n2.a(false);
            if (this.f3677x) {
                getViewTreeObserver().dispatchOnGlobalLayout();
                this.f3677x = false;
            }
        }
    }

    public void setAccessibilityEventBatchIntervalMillis(long j2) {
        this.f3661p.f3348h = j2;
    }

    public final void setConfigurationChangeObserver(c cVar) {
        this.f3613A = cVar;
    }

    public final void setContentCaptureManager$ui_release(Q.e eVar) {
        this.f3663q = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [O.n] */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [O.n] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [E.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [E.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public void setCoroutineContext(i iVar) {
        int i2;
        int i3;
        this.f3648i = iVar;
        n nVar = (n) getRoot().f3271z.f;
        if (nVar instanceof p010d0.D) {
            ((p010d0.D) nVar).x0();
        }
        n nVar2 = nVar.f1546d;
        if (!nVar2.f1557p) {
            p000a.a.T("visitSubtree called on an unattached node");
            throw null;
        }
        n nVar3 = nVar2.f1550i;
        C0190z c0190zL = p000a.a.L(nVar);
        int[] iArrCopyOf = new int[16];
        d[] dVarArr = new d[16];
        int i4 = 0;
        while (c0190zL != null) {
            if (nVar3 == null) {
                nVar3 = (n) c0190zL.f3271z.f;
            }
            if ((nVar3.f1548g & 16) != 0) {
                while (nVar3 != null) {
                    if ((nVar3.f & 16) != 0) {
                        ?? E2 = nVar3;
                        ?? dVar = 0;
                        while (E2 != 0) {
                            if (E2 instanceof i0) {
                                i0 i0Var = (i0) E2;
                                if (i0Var instanceof p010d0.D) {
                                    ((p010d0.D) i0Var).x0();
                                }
                            } else if ((E2.f & 16) != 0 && (E2 instanceof AbstractC0174i)) {
                                n nVar4 = ((AbstractC0174i) E2).f3207r;
                                int i5 = 0;
                                while (nVar4 != null) {
                                    if ((nVar4.f & 16) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            E2 = E2;
                                            dVar = dVar;
                                            dVar = dVar;
                                            E2 = nVar4;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new d(new n[16]);
                                            }
                                            if (E2 != 0) {
                                                dVar.b(E2);
                                                E2 = 0;
                                            }
                                            dVar.b(nVar4);
                                        }
                                    } else {
                                        E2 = E2;
                                        dVar = dVar;
                                    }
                                    nVar4 = nVar4.f1550i;
                                    E2 = E2;
                                    dVar = dVar;
                                }
                                if (i5 == 1) {
                                    E2 = E2;
                                    dVar = dVar;
                                } else {
                                    E2 = E2;
                                    dVar = dVar;
                                }
                            }
                            E2 = p000a.a.e(dVar);
                        }
                    }
                    nVar3 = nVar3.f1550i;
                }
            }
            d dVarT = c0190zL.t();
            if (!dVarT.j()) {
                if (i4 >= iArrCopyOf.length) {
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length * 2);
                    w1.i.d(iArrCopyOf, "copyOf(this, newSize)");
                    Object[] objArrCopyOf = Arrays.copyOf(dVarArr, dVarArr.length * 2);
                    w1.i.d(objArrCopyOf, "copyOf(this, newSize)");
                    dVarArr = (d[]) objArrCopyOf;
                }
                iArrCopyOf[i4] = dVarT.f - 1;
                dVarArr[i4] = dVarT;
                i4++;
            }
            if (i4 <= 0 || (i3 = iArrCopyOf[(i2 = i4 - 1)]) < 0) {
                c0190zL = null;
            } else {
                if (i4 <= 0) {
                    throw new IllegalStateException("Cannot call pop() on an empty stack. Guard with a call to isNotEmpty()");
                }
                d dVar2 = dVarArr[i2];
                w1.i.b(dVar2);
                if (i3 > 0) {
                    iArrCopyOf[i2] = iArrCopyOf[i2] - 1;
                } else if (i3 == 0) {
                    dVarArr[i2] = null;
                    i4--;
                }
                c0190zL = (C0190z) dVar2.f706d[i3];
            }
            nVar3 = null;
        }
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j2) {
        this.f3630Q = j2;
    }

    public final void setOnViewTreeOwnersAvailable(c cVar) {
        C0213l viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            cVar.j(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.f3636W = cVar;
    }

    public void setShowLayoutBounds(boolean z2) {
        this.f3619F = z2;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void t(c0 c0Var, boolean z2) {
        ArrayList arrayList = this.f3671u;
        if (!z2) {
            if (this.f3675w) {
                return;
            }
            arrayList.remove(c0Var);
            ArrayList arrayList2 = this.f3673v;
            if (arrayList2 != null) {
                arrayList2.remove(c0Var);
                return;
            }
            return;
        }
        if (!this.f3675w) {
            arrayList.add(c0Var);
            return;
        }
        ArrayList arrayList3 = this.f3673v;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            this.f3673v = arrayList3;
        }
        arrayList3.add(c0Var);
    }

    public final void u() {
        if (this.f3616C) {
            M.w wVar = getSnapshotObserver().f3197a;
            synchronized (wVar.f) {
                try {
                    d dVar = wVar.f;
                    int i2 = dVar.f;
                    int i3 = 0;
                    for (int i4 = 0; i4 < i2; i4++) {
                        M.v vVar = (M.v) dVar.f706d[i4];
                        vVar.e();
                        if (!(vVar.f.f2924e != 0)) {
                            i3++;
                        } else if (i3 > 0) {
                            Object[] objArr = dVar.f706d;
                            objArr[i4 - i3] = objArr[i4];
                        }
                    }
                    int i5 = i2 - i3;
                    p028k1.k.f0(dVar.f706d, i5, i2);
                    dVar.f = i5;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f3616C = false;
        }
        C0202f0 c0202f0 = this.f3620G;
        if (c0202f0 != null) {
            i(c0202f0);
        }
        while (this.f3668s0.k()) {
            int i6 = this.f3668s0.f;
            for (int i7 = 0; i7 < i6; i7++) {
                Object[] objArr2 = this.f3668s0.f706d;
                v1.a aVar = (v1.a) objArr2[i7];
                objArr2[i7] = null;
                if (aVar != null) {
                    aVar.d();
                }
            }
            this.f3668s0.n(0, i6);
        }
    }

    public final U.d v() {
        if (isFocused()) {
            s sVarG = T.d.g(((b) getFocusOwner()).f2168d);
            if (sVarG != null) {
                return T.d.j(sVarG);
            }
            return null;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return T.d.d(viewFindFocus);
        }
        return null;
    }

    public final void w(C0190z c0190z) {
        J j2 = this.f3661p;
        j2.f3365y = true;
        if (j2.r()) {
            j2.t(c0190z);
        }
        Q.e eVar = this.f3663q;
        eVar.f1589k = true;
        if (eVar.g() && eVar.f1590l.add(c0190z)) {
            eVar.f1591m.x(p025j1.l.f3281a);
        }
    }

    public final void x(C0190z c0190z, boolean z2, boolean z3, boolean z4) {
        C0190z c0190zQ;
        C0190z c0190zQ2;
        p024j0.F f;
        A a2;
        N n2 = this.f3624K;
        if (!z2) {
            if (n2.m(c0190z, z3) && z4) {
                C(c0190z);
                return;
            }
            return;
        }
        n2.getClass();
        if (c0190z.f == null) {
            p000a.a.T("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
            throw null;
        }
        p024j0.H h2 = c0190z.f3239A;
        int iB = AbstractC0248g.b(h2.f3082b);
        if (iB != 0) {
            if (iB == 1) {
                return;
            }
            if (iB != 2 && iB != 3) {
                if (iB != 4) {
                    throw new C0068o();
                }
                if (!h2.f || z3) {
                    h2.f = true;
                    h2.f3083c = true;
                    if (c0190z.f3247I) {
                        return;
                    }
                    boolean zA = w1.i.a(c0190z.C(), Boolean.TRUE);
                    I1.i iVar = n2.f3129b;
                    if ((zA || (h2.f && (c0190z.o() == 1 || !((f = h2.f3097r) == null || (a2 = f.f3047s) == null || !a2.e())))) && ((c0190zQ = c0190z.q()) == null || !c0190zQ.f3239A.f)) {
                        iVar.h(c0190z, true);
                    } else if ((c0190z.B() || N.f(c0190z)) && ((c0190zQ2 = c0190z.q()) == null || !c0190zQ2.f3239A.f3083c)) {
                        iVar.h(c0190z, false);
                    }
                    if (n2.f3131d || !z4) {
                        return;
                    }
                    C(c0190z);
                    return;
                }
                return;
            }
        }
        n2.f3134h.b(new M(c0190z, true, z3));
    }

    public final void y(C0190z c0190z, boolean z2, boolean z3) {
        N n2 = this.f3624K;
        if (!z2) {
            n2.getClass();
            int iB = AbstractC0248g.b(c0190z.f3239A.f3082b);
            if (iB == 0 || iB == 1 || iB == 2 || iB == 3) {
                return;
            }
            if (iB != 4) {
                throw new C0068o();
            }
            p024j0.H h2 = c0190z.f3239A;
            if (!z3 && c0190z.B() == h2.f3096q.f3075u && (h2.f3083c || h2.f3084d)) {
                return;
            }
            h2.f3084d = true;
            h2.f3085e = true;
            if (!c0190z.f3247I && h2.f3096q.f3075u) {
                C0190z c0190zQ = c0190z.q();
                if ((c0190zQ == null || !c0190zQ.f3239A.f3084d) && (c0190zQ == null || !c0190zQ.f3239A.f3083c)) {
                    n2.f3129b.h(c0190z, false);
                }
                if (n2.f3131d) {
                    return;
                }
                C(null);
                return;
            }
            return;
        }
        n2.getClass();
        int iB2 = AbstractC0248g.b(c0190z.f3239A.f3082b);
        if (iB2 != 0) {
            if (iB2 == 1) {
                return;
            }
            if (iB2 != 2) {
                if (iB2 == 3) {
                    return;
                }
                if (iB2 != 4) {
                    throw new C0068o();
                }
            }
        }
        p024j0.H h3 = c0190z.f3239A;
        if ((h3.f || h3.f3086g) && !z3) {
            return;
        }
        h3.f3086g = true;
        h3.f3087h = true;
        h3.f3084d = true;
        h3.f3085e = true;
        if (c0190z.f3247I) {
            return;
        }
        C0190z c0190zQ2 = c0190z.q();
        boolean zA = w1.i.a(c0190z.C(), Boolean.TRUE);
        I1.i iVar = n2.f3129b;
        if (zA && ((c0190zQ2 == null || !c0190zQ2.f3239A.f) && (c0190zQ2 == null || !c0190zQ2.f3239A.f3086g))) {
            iVar.h(c0190z, true);
        } else if (c0190z.B() && ((c0190zQ2 == null || !c0190zQ2.f3239A.f3084d) && (c0190zQ2 == null || !c0190zQ2.f3239A.f3083c))) {
            iVar.h(c0190z, false);
        }
        if (n2.f3131d) {
            return;
        }
        C(null);
    }

    public final void z() {
        J j2 = this.f3661p;
        j2.f3365y = true;
        if (j2.r() && !j2.f3341J) {
            j2.f3341J = true;
            j2.f3352l.post(j2.f3342K);
        }
        Q.e eVar = this.f3663q;
        eVar.f1589k = true;
        if (!eVar.g() || eVar.f1597s) {
            return;
        }
        eVar.f1597s = true;
        eVar.f1592n.post(eVar.f1598t);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2) {
        w1.i.b(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i2, layoutParams, true);
    }

    public C0203g getAccessibilityManager() {
        return this.f3665r;
    }

    public C0205h getClipboardManager() {
        return this.f3617D;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, int i3) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i2;
        layoutParamsGenerateDefaultLayoutParams.height = i3;
        addViewInLayout(view, -1, layoutParamsGenerateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i2, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }
}
