package p027k0;

import C.AbstractC0039u;
import C.C0;
import C.C0005c0;
import C.C0033q0;
import C.EnumC0048y0;
import C.G0;
import C.InterfaceC0007d0;
import C.Y;
import C.r;
import F1.AbstractC0077y;
import F1.O;
import G1.e;
import K.a;
import O.b;
import O.p;
import W.d;
import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.H;
import androidx.lifecycle.v;
import com.subwayisland.R;
import java.lang.ref.WeakReference;
import p004b0.c;
import p024j0.D;
import p024j0.d0;
import p035n1.i;
import p035n1.j;
import w1.t;

/* JADX INFO: renamed from: k0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0191a extends ViewGroup {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WeakReference f3474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IBinder f3475e;
    public f1 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AbstractC0039u f3476g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public D f3477h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3478i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3479j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3480k;

    public AbstractC0191a(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        setClipChildren(false);
        setClipToPadding(false);
        ViewOnAttachStateChangeListenerC0240z viewOnAttachStateChangeListenerC0240z = new ViewOnAttachStateChangeListenerC0240z(1, this);
        addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0240z);
        d dVar = new d(3);
        c.D(this).f1695a.add(dVar);
        this.f3477h = new D(this, viewOnAttachStateChangeListenerC0240z, dVar, 2);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    private final void setParentContext(AbstractC0039u abstractC0039u) {
        if (this.f3476g != abstractC0039u) {
            this.f3476g = abstractC0039u;
            if (abstractC0039u != null) {
                this.f3474d = null;
            }
            f1 f1Var = this.f;
            if (f1Var != null) {
                f1Var.e();
                this.f = null;
                if (isAttachedToWindow()) {
                    c();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.f3475e != iBinder) {
            this.f3475e = iBinder;
            this.f3474d = null;
        }
    }

    public abstract void a(int i2, r rVar);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        b();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        b();
        return super.addViewInLayout(view, i2, layoutParams);
    }

    public final void b() {
        if (this.f3479j) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    public final void c() {
        if (this.f == null) {
            try {
                this.f3479j = true;
                this.f = h1.a(this, f(), new a(-656146368, new C0(7, this), true));
            } finally {
                this.f3479j = false;
            }
        }
    }

    public void d(boolean z2, int i2, int i3, int i4, int i5) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i4 - i2) - getPaddingRight(), (i5 - i3) - getPaddingBottom());
        }
    }

    public void e(int i2, int i3) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i2, i3);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i2)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i3) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i3)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [C.u] */
    /* JADX WARN: Type inference failed for: r1v1, types: [C.u] */
    /* JADX WARN: Type inference failed for: r1v15, types: [C.G0] */
    /* JADX WARN: Type inference failed for: r1v2, types: [C.u] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v36 */
    public final AbstractC0039u f() {
        i iVar;
        C0033q0 c0033q0;
        AbstractC0039u abstractC0039u;
        int i2 = 2;
        ?? B2 = this.f3476g;
        if (B2 == 0) {
            B2 = b1.b(this);
            if (B2 == 0) {
                ViewParent parent = getParent();
                while (true) {
                    if (B2 != 0 || !(parent instanceof View)) {
                        B2 = B2;
                        break;
                    }
                    B2 = B2;
                    AbstractC0039u abstractC0039uB = b1.b((View) parent);
                    parent = parent.getParent();
                    B2 = abstractC0039uB;
                }
            }
            if (B2 != 0) {
                ?? r3 = (!(B2 instanceof G0) || ((EnumC0048y0) ((G0) B2).f323r.getValue()).compareTo(EnumC0048y0.f585e) > 0) ? B2 : 0;
                if (r3 != 0) {
                    this.f3474d = new WeakReference(r3);
                }
            } else {
                B2 = 0;
            }
            if (B2 == 0) {
                WeakReference weakReference = this.f3474d;
                if (weakReference == null || (abstractC0039u = (AbstractC0039u) weakReference.get()) == null || ((abstractC0039u instanceof G0) && ((EnumC0048y0) ((G0) abstractC0039u).f323r.getValue()).compareTo(EnumC0048y0.f585e) <= 0)) {
                    B2 = abstractC0039u;
                    B2 = abstractC0039u;
                    B2 = 0;
                }
                if (B2 == 0) {
                    if (!isAttachedToWindow()) {
                        p000a.a.T("Cannot locate windowRecomposer; View " + this + " is not attached to a window");
                        throw null;
                    }
                    Object parent2 = getParent();
                    View view = this;
                    while (parent2 instanceof View) {
                        View view2 = (View) parent2;
                        if (view2.getId() == 16908290) {
                            break;
                        }
                        view = view2;
                        parent2 = view2.getParent();
                    }
                    AbstractC0039u abstractC0039uB2 = b1.b(view);
                    if (abstractC0039uB2 == null) {
                        ((Q0) S0.f3428a.get()).getClass();
                        i iVar2 = j.f4096d;
                        p025j1.j jVar = C0196c0.f3491p;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            iVar = (i) C0196c0.f3491p.getValue();
                        } else {
                            iVar = (i) C0196c0.f3492q.get();
                            if (iVar == null) {
                                throw new IllegalStateException("no AndroidUiDispatcher for this thread");
                            }
                        }
                        i iVarT = iVar.t(iVar2);
                        InterfaceC0007d0 interfaceC0007d0 = (InterfaceC0007d0) iVarT.k(C0005c0.f445e);
                        if (interfaceC0007d0 != null) {
                            c0033q0 = new C0033q0(interfaceC0007d0);
                            Y y2 = (Y) c0033q0.f;
                            synchronized (y2.f431a) {
                                y2.f434d = false;
                            }
                        } else {
                            c0033q0 = null;
                        }
                        t tVar = new t();
                        i c0233v0 = (p) iVarT.k(b.f1534q);
                        if (c0233v0 == null) {
                            c0233v0 = new C0233v0();
                            tVar.f5165d = c0233v0;
                        }
                        if (c0033q0 != null) {
                            iVar2 = c0033q0;
                        }
                        i iVarT2 = iVarT.t(iVar2).t(c0233v0);
                        G0 g0 = new G0(iVarT2);
                        synchronized (g0.f308b) {
                            g0.f322q = true;
                        }
                        K1.d dVarA = AbstractC0077y.a(iVarT2);
                        androidx.lifecycle.t tVarB = H.b(view);
                        v vVarA = tVarB != null ? tVarB.a() : null;
                        if (vVarA == null) {
                            p000a.a.U("ViewTreeLifecycleOwner not found from " + view);
                            throw null;
                        }
                        view.addOnAttachStateChangeListener(new T0(view, g0));
                        vVarA.a(new Y0(dVarA, c0033q0, g0, tVar, view));
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, g0);
                        O o2 = O.f786d;
                        Handler handler = view.getHandler();
                        int i3 = e.f883a;
                        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0240z(i2, AbstractC0077y.o(o2, new G1.d(handler, "windowRecomposer cleanup", false).f882i, 0, new R0(g0, view, null), 2)));
                        B2 = g0;
                    } else {
                        if (!(abstractC0039uB2 instanceof G0)) {
                            throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
                        }
                        B2 = (G0) abstractC0039uB2;
                    }
                    ?? r2 = ((EnumC0048y0) B2.f323r.getValue()).compareTo(EnumC0048y0.f585e) > 0 ? B2 : 0;
                    if (r2 != 0) {
                        this.f3474d = new WeakReference(r2);
                    }
                }
            }
        }
        return B2;
    }

    public final boolean getHasComposition() {
        return this.f != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.f3478i;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.f3480k || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            c();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        d(z2, i2, i3, i4, i5);
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        c();
        e(i2, i3);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        childAt.setLayoutDirection(i2);
    }

    public final void setParentCompositionContext(AbstractC0039u abstractC0039u) {
        setParentContext(abstractC0039u);
    }

    public final void setShowLayoutBounds(boolean z2) {
        this.f3478i = z2;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((C0234w) ((d0) childAt)).setShowLayoutBounds(z2);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z2) {
        super.setTransitionGroup(z2);
        this.f3480k = true;
    }

    public final void setViewCompositionStrategy(H0 h2) {
        D d2 = this.f3477h;
        if (d2 != null) {
            d2.d();
        }
        ((P) h2).getClass();
        ViewOnAttachStateChangeListenerC0240z viewOnAttachStateChangeListenerC0240z = new ViewOnAttachStateChangeListenerC0240z(1, this);
        addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0240z);
        d dVar = new d(3);
        c.D(this).f1695a.add(dVar);
        this.f3477h = new D(this, viewOnAttachStateChangeListenerC0240z, dVar, 2);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2) {
        b();
        super.addView(view, i2);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i2, ViewGroup.LayoutParams layoutParams, boolean z2) {
        b();
        return super.addViewInLayout(view, i2, layoutParams, z2);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, int i3) {
        b();
        super.addView(view, i2, i3);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, i2, layoutParams);
    }
}
