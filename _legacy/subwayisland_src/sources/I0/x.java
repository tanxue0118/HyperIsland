package I0;

import C.C0005c0;
import C.C0006d;
import C.C0029o0;
import C.C0030p;
import C.C0034r0;
import C.C0046x0;
import C.L;
import F1.C0068o;
import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.lifecycle.H;
import androidx.lifecycle.N;
import androidx.lifecycle.O;
import com.subwayisland.R;
import java.util.UUID;
import p027k0.AbstractC0191a;

/* JADX INFO: loaded from: classes.dex */
public final class x extends AbstractC0191a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Object f1088A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final C0029o0 f1089B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f1090C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final int[] f1091D;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public v1.a f1092l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public A f1093m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f1094n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final View f1095o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final y f1096p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final WindowManager f1097q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final WindowManager.LayoutParams f1098r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public z f1099s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public E0.j f1100t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C0029o0 f1101u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final C0029o0 f1102v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public E0.h f1103w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final L f1104x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Rect f1105y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final M.w f1106z;

    public x(v1.a aVar, A a2, String str, View view, E0.b bVar, z zVar, UUID uuid) {
        y yVar = new y();
        super(view.getContext(), null, 0);
        this.f1092l = aVar;
        this.f1093m = a2;
        this.f1094n = str;
        this.f1095o = view;
        this.f1096p = yVar;
        Object systemService = view.getContext().getSystemService("window");
        w1.i.c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f1097q = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        A a3 = this.f1093m;
        boolean zB = o.b(view);
        boolean z2 = a3.f1037b;
        int i2 = a3.f1036a;
        if (z2 && zB) {
            i2 |= 8192;
        } else if (z2 && !zB) {
            i2 &= -8193;
        }
        layoutParams.flags = i2;
        layoutParams.type = 1002;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.default_popup_window_title));
        this.f1098r = layoutParams;
        this.f1099s = zVar;
        this.f1100t = E0.j.f732d;
        C0005c0 c0005c0 = C0005c0.f448i;
        this.f1101u = C0006d.E(null, c0005c0);
        this.f1102v = C0006d.E(null, c0005c0);
        this.f1104x = C0006d.y(new C0034r0(4, this));
        this.f1105y = new Rect();
        this.f1106z = new M.w(new h(this, 2));
        setId(android.R.id.content);
        H.c(this, H.b(view));
        setTag(R.id.view_tree_view_model_store_owner, (N) D1.i.X(D1.i.Z(D1.i.Y(view, O.f2240h), O.f2241i)));
        setTag(R.id.view_tree_saved_state_registry_owner, p000a.a.s(view));
        setTag(R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(bVar.j0((float) 8));
        setOutlineProvider(new t(0));
        this.f1089B = C0006d.E(s.f1078a, c0005c0);
        this.f1091D = new int[2];
    }

    private final v1.e getContent() {
        return (v1.e) this.f1089B.getValue();
    }

    private final int getDisplayHeight() {
        return Math.round(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density);
    }

    private final int getDisplayWidth() {
        return Math.round(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density);
    }

    public static /* synthetic */ void getParams$ui_release$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p018h0.j getParentLayoutCoordinates() {
        return (p018h0.j) this.f1102v.getValue();
    }

    private final void setContent(v1.e eVar) {
        this.f1089B.setValue(eVar);
    }

    private final void setParentLayoutCoordinates(p018h0.j jVar) {
        this.f1102v.setValue(jVar);
    }

    @Override // p027k0.AbstractC0191a
    public final void a(int i2, C.r rVar) {
        int i3;
        rVar.R(-857613600);
        if ((i2 & 6) == 0) {
            i3 = (rVar.h(this) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && rVar.y()) {
            rVar.L();
        } else {
            getContent().g(rVar, 0);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new u(i2, 0, this);
        }
    }

    @Override // p027k0.AbstractC0191a
    public final void d(boolean z2, int i2, int i3, int i4, int i5) {
        super.d(z2, i2, i3, i4, i5);
        this.f1093m.getClass();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = this.f1098r;
        layoutParams.width = childAt.getMeasuredWidth();
        layoutParams.height = childAt.getMeasuredHeight();
        this.f1096p.getClass();
        this.f1097q.updateViewLayout(this, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        if (keyEvent.getKeyCode() == 4 && this.f1093m.f1038c) {
            if (getKeyDispatcherState() == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                }
                return true;
            }
            if (keyEvent.getAction() == 1 && (keyDispatcherState = getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                v1.a aVar = this.f1092l;
                if (aVar != null) {
                    aVar.d();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // p027k0.AbstractC0191a
    public final void e(int i2, int i3) {
        this.f1093m.getClass();
        super.e(View.MeasureSpec.makeMeasureSpec(getDisplayWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getDisplayHeight(), Integer.MIN_VALUE));
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.f1104x.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui_release() {
        return this.f1098r;
    }

    public final E0.j getParentLayoutDirection() {
        return this.f1100t;
    }

    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final E0.i m0getPopupContentSizebOM6tXw() {
        return (E0.i) this.f1101u.getValue();
    }

    public final z getPositionProvider() {
        return this.f1099s;
    }

    @Override // p027k0.AbstractC0191a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f1090C;
    }

    public AbstractC0191a getSubCompositionView() {
        return this;
    }

    public final String getTestTag() {
        return this.f1094n;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    public final void h(C0030p c0030p, K.a aVar) {
        setParentCompositionContext(c0030p);
        setContent(aVar);
        this.f1090C = true;
    }

    public final void i(v1.a aVar, A a2, String str, E0.j jVar) {
        int i2;
        this.f1092l = aVar;
        this.f1094n = str;
        if (!w1.i.a(this.f1093m, a2)) {
            a2.getClass();
            WindowManager.LayoutParams layoutParams = this.f1098r;
            this.f1093m = a2;
            boolean zB = o.b(this.f1095o);
            boolean z2 = a2.f1037b;
            int i3 = a2.f1036a;
            if (z2 && zB) {
                i3 |= 8192;
            } else if (z2 && !zB) {
                i3 &= -8193;
            }
            layoutParams.flags = i3;
            this.f1096p.getClass();
            this.f1097q.updateViewLayout(this, layoutParams);
        }
        int iOrdinal = jVar.ordinal();
        if (iOrdinal != 0) {
            i2 = 1;
            if (iOrdinal != 1) {
                throw new C0068o();
            }
        } else {
            i2 = 0;
        }
        super.setLayoutDirection(i2);
    }

    public final void j() {
        p018h0.j parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.F()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long jM = parentLayoutCoordinates.m();
            long jZ = parentLayoutCoordinates.z(0L);
            long jD = p004b0.c.d(Math.round(U.c.d(jZ)), Math.round(U.c.e(jZ)));
            int i2 = (int) (jD >> 32);
            int i3 = (int) (jD & 4294967295L);
            E0.h hVar = new E0.h(i2, i3, ((int) (jM >> 32)) + i2, ((int) (jM & 4294967295L)) + i3);
            if (hVar.equals(this.f1103w)) {
                return;
            }
            this.f1103w = hVar;
            l();
        }
    }

    public final void k(p018h0.j jVar) {
        setParentLayoutCoordinates(jVar);
        j();
    }

    public final void l() {
        E0.i iVarM0getPopupContentSizebOM6tXw;
        E0.h hVar = this.f1103w;
        if (hVar == null || (iVarM0getPopupContentSizebOM6tXw = m0getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        y yVar = this.f1096p;
        yVar.getClass();
        View view = this.f1095o;
        Rect rect = this.f1105y;
        view.getWindowVisibleDisplayFrame(rect);
        long jB = p028k1.w.b(rect.right - rect.left, rect.bottom - rect.top);
        w1.s sVar = new w1.s();
        sVar.f5164d = 0L;
        this.f1106z.c(this, f.f1056j, new w(sVar, this, hVar, jB, iVarM0getPopupContentSizebOM6tXw.f731a));
        WindowManager.LayoutParams layoutParams = this.f1098r;
        long j2 = sVar.f5164d;
        layoutParams.x = (int) (j2 >> 32);
        layoutParams.y = (int) (j2 & 4294967295L);
        if (this.f1093m.f1040e) {
            yVar.getClass();
            setSystemGestureExclusionRects(p028k1.m.Z(new Rect(0, 0, (int) (jB >> 32), (int) (jB & 4294967295L))));
        }
        this.f1097q.updateViewLayout(this, layoutParams);
    }

    @Override // p027k0.AbstractC0191a, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1106z.d();
        if (!this.f1093m.f1038c || Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (this.f1088A == null) {
            this.f1088A = q.a(this.f1092l);
        }
        q.b(this, this.f1088A);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        M.w wVar = this.f1106z;
        M.g gVar = wVar.f1450g;
        if (gVar != null) {
            gVar.a();
        }
        wVar.b();
        if (Build.VERSION.SDK_INT >= 33) {
            q.c(this, this.f1088A);
        }
        this.f1088A = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f1093m.f1039d) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            v1.a aVar = this.f1092l;
            if (aVar != null) {
                aVar.d();
            }
            return true;
        }
        if (motionEvent == null || motionEvent.getAction() != 4) {
            return super.onTouchEvent(motionEvent);
        }
        v1.a aVar2 = this.f1092l;
        if (aVar2 != null) {
            aVar2.d();
        }
        return true;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i2) {
    }

    public final void setParentLayoutDirection(E0.j jVar) {
        this.f1100t = jVar;
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m1setPopupContentSizefhxjrPA(E0.i iVar) {
        this.f1101u.setValue(iVar);
    }

    public final void setPositionProvider(z zVar) {
        this.f1099s = zVar;
    }

    public final void setTestTag(String str) {
        this.f1094n = str;
    }
}
