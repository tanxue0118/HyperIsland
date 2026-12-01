package H0;

import C.AbstractC0039u;
import C.C0012g;
import C.G;
import C.InterfaceC0020k;
import F1.AbstractC0077y;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import androidx.lifecycle.H;
import com.subwayisland.R;
import java.util.LinkedHashMap;
import p010d0.v;
import p010d0.x;
import p023j.y;
import p024j0.C0190z;
import p024j0.d0;
import p024j0.e0;
import p024j0.f0;
import p027k0.C0234w;
import p027k0.b1;
import p028k1.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends ViewGroup implements InterfaceC0020k, e0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p007c0.d f938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f939e;
    public final d0 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public v1.a f940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public v1.a f942i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public v1.a f943j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public O.o f944k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public v1.c f945l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public E0.b f946m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public v1.c f947n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public androidx.lifecycle.t f948o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public p005b1.f f949p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final j f950q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final j f951r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public v1.c f952s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int[] f953t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f954u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f955v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final A0.n f956w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f957x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final C0190z f958y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, AbstractC0039u abstractC0039u, int i2, p007c0.d dVar, View view, d0 d0Var) {
        super(context);
        int i3 = 2;
        int i4 = 1;
        int i5 = 0;
        this.f938d = dVar;
        this.f939e = view;
        this.f = d0Var;
        if (abstractC0039u != null) {
            LinkedHashMap linkedHashMap = b1.f3486a;
            setTag(R.id.androidx_compose_ui_view_composition_context, abstractC0039u);
        }
        setSaveFromParentEnabled(false);
        addView(view);
        this.f940g = i.f935h;
        this.f942i = i.f934g;
        this.f943j = i.f;
        this.f944k = O.l.f1545a;
        this.f946m = w.a();
        t tVar = (t) this;
        this.f950q = new j(tVar, i4);
        this.f951r = new j(tVar, i5);
        this.f953t = new int[2];
        this.f954u = Integer.MIN_VALUE;
        this.f955v = Integer.MIN_VALUE;
        this.f956w = new A0.n(6, false);
        C0190z c0190z = new C0190z(3, 0, false);
        c0190z.f3258m = tVar;
        O.o oVarD = androidx.compose.ui.input.nestedscroll.a.a(dVar).d(new AppendedSemanticsElement(b.f916h, true));
        v vVar = new v();
        vVar.f2485a = new d(tVar, i4);
        x xVar = new x();
        x xVar2 = vVar.f2486b;
        if (xVar2 != null) {
            xVar2.f2490d = null;
        }
        vVar.f2486b = xVar;
        xVar.f2490d = vVar;
        setOnRequestDisallowInterceptTouchEvent$ui_release(xVar);
        O.o oVarA = androidx.compose.ui.layout.a.a(androidx.compose.ui.draw.a.a(oVarD.d(vVar), new f(tVar, c0190z, tVar)), new c(tVar, c0190z, i3));
        c0190z.P(this.f944k.d(oVarA));
        this.f945l = new C0012g(c0190z, 5, oVarA);
        c0190z.M(this.f946m);
        this.f947n = new G(4, c0190z);
        c0190z.f3244F = new c(tVar, c0190z, i5);
        c0190z.f3245G = new d(tVar, i5);
        c0190z.O(new e(tVar, c0190z));
        this.f958y = c0190z;
    }

    public static final int d(t tVar, int i2, int i3, int i4) {
        if (i4 >= 0 || i2 == i3) {
            return View.MeasureSpec.makeMeasureSpec(p004b0.c.s(i4, i2, i3), 1073741824);
        }
        if (i4 != -2 || i3 == Integer.MAX_VALUE) {
            return (i4 != -1 || i3 == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        return View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f0 getSnapshotObserver() {
        if (isAttachedToWindow()) {
            return ((C0234w) this.f).getSnapshotObserver();
        }
        p000a.a.T("Expected AndroidViewHolder to be attached when observing reads.");
        throw null;
    }

    @Override // C.InterfaceC0020k
    public final void a() {
        this.f942i.d();
        removeAllViewsInLayout();
    }

    @Override // C.InterfaceC0020k
    public final void b() {
        this.f943j.d();
    }

    @Override // p024j0.e0
    public final boolean e() {
        return isAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        int[] iArr = this.f953t;
        getLocationInWindow(iArr);
        int i2 = iArr[0];
        region.op(i2, iArr[1], getWidth() + i2, getHeight() + iArr[1], Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    public final E0.b getDensity() {
        return this.f946m;
    }

    public final View getInteropView() {
        return this.f939e;
    }

    public final C0190z getLayoutNode() {
        return this.f958y;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.f939e.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final androidx.lifecycle.t getLifecycleOwner() {
        return this.f948o;
    }

    public final O.o getModifier() {
        return this.f944k;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        this.f956w.getClass();
        return 0;
    }

    public final v1.c getOnDensityChanged$ui_release() {
        return this.f947n;
    }

    public final v1.c getOnModifierChanged$ui_release() {
        return this.f945l;
    }

    public final v1.c getOnRequestDisallowInterceptTouchEvent$ui_release() {
        return this.f952s;
    }

    public final v1.a getRelease() {
        return this.f943j;
    }

    public final v1.a getReset() {
        return this.f942i;
    }

    public final p005b1.f getSavedStateRegistryOwner() {
        return this.f949p;
    }

    public final v1.a getUpdate() {
        return this.f940g;
    }

    public final View getView() {
        return this.f939e;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        if (!this.f957x) {
            this.f958y.v();
            return null;
        }
        this.f939e.postOnAnimation(new a(0, this.f951r));
        return null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f939e.isNestedScrollingEnabled();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f950q.d();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (!this.f957x) {
            this.f958y.v();
            return;
        }
        this.f939e.postOnAnimation(new a(0, this.f951r));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0075 A[Catch: all -> 0x0093, LOOP:1: B:12:0x0035->B:22:0x0075, LOOP_END, TryCatch #0 {all -> 0x0093, blocks: (B:4:0x000e, B:6:0x0016, B:23:0x007a, B:28:0x0085, B:33:0x0095, B:30:0x008a, B:9:0x0029, B:12:0x0035, B:14:0x004a, B:16:0x0056, B:18:0x0060, B:19:0x006d, B:22:0x0075, B:34:0x0099), top: B:39:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:46:0x007a A[EDGE_INSN: B:46:0x007a->B:23:0x007a BREAK  A[LOOP:1: B:12:0x0035->B:22:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0026  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        int i2;
        super.onDetachedFromWindow();
        M.w wVar = getSnapshotObserver().f3197a;
        synchronized (wVar.f) {
            try {
                E.d dVar = wVar.f;
                int i3 = dVar.f;
                int i4 = 0;
                int i5 = 0;
                while (i4 < i3) {
                    M.v vVar = (M.v) dVar.f706d[i4];
                    y yVar = (y) vVar.f.g(this);
                    if (yVar == null) {
                        i2 = i4;
                    } else {
                        Object[] objArr = yVar.f3016b;
                        int[] iArr = yVar.f3017c;
                        long[] jArr = yVar.f3015a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i6 = 0;
                            while (true) {
                                long j2 = jArr[i6];
                                i2 = i4;
                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i7 = 8;
                                    int i8 = 8 - ((~(i6 - length)) >>> 31);
                                    for (int i9 = 0; i9 < i8; i9++) {
                                        if ((j2 & 255) < 128) {
                                            int i10 = (i6 << 3) + i9;
                                            Object obj = objArr[i10];
                                            int i11 = iArr[i10];
                                            vVar.d(this, obj);
                                            i7 = 8;
                                        }
                                        j2 >>= i7;
                                    }
                                    if (i8 != i7) {
                                        break;
                                    }
                                    if (i6 != length) {
                                        break;
                                    }
                                    i6++;
                                    i4 = i2;
                                } else if (i6 != length) {
                                    break;
                                    break;
                                } else {
                                    i6++;
                                    i4 = i2;
                                }
                            }
                        } else {
                            i2 = i4;
                        }
                    }
                    if (!(vVar.f.f2924e != 0)) {
                        i5++;
                    } else if (i5 > 0) {
                        Object[] objArr2 = dVar.f706d;
                        objArr2[i2 - i5] = objArr2[i2];
                    }
                    i4 = i2 + 1;
                }
                int i12 = i3 - i5;
                p028k1.k.f0(dVar.f706d, i12, i3);
                dVar.f = i12;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        this.f939e.layout(0, 0, i4 - i2, i5 - i3);
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        View view = this.f939e;
        if (view.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(i2), View.MeasureSpec.getSize(i3));
            return;
        }
        if (view.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        view.measure(i2, i3);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        this.f954u = i2;
        this.f955v = i3;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z2) {
        if (!this.f939e.isNestedScrollingEnabled()) {
            return false;
        }
        AbstractC0077y.o(this.f938d.c(), null, 0, new g(z2, this, p004b0.c.f(f * (-1.0f), f2 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        if (!this.f939e.isNestedScrollingEnabled()) {
            return false;
        }
        AbstractC0077y.o(this.f938d.c(), null, 0, new h(this, p004b0.c.f(f * (-1.0f), f2 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z2) {
        v1.c cVar = this.f952s;
        if (cVar != null) {
            cVar.j(Boolean.valueOf(z2));
        }
        super.requestDisallowInterceptTouchEvent(z2);
    }

    public final void setDensity(E0.b bVar) {
        if (bVar != this.f946m) {
            this.f946m = bVar;
            v1.c cVar = this.f947n;
            if (cVar != null) {
                cVar.j(bVar);
            }
        }
    }

    public final void setLifecycleOwner(androidx.lifecycle.t tVar) {
        if (tVar != this.f948o) {
            this.f948o = tVar;
            H.c(this, tVar);
        }
    }

    public final void setModifier(O.o oVar) {
        if (oVar != this.f944k) {
            this.f944k = oVar;
            v1.c cVar = this.f945l;
            if (cVar != null) {
                cVar.j(oVar);
            }
        }
    }

    public final void setOnDensityChanged$ui_release(v1.c cVar) {
        this.f947n = cVar;
    }

    public final void setOnModifierChanged$ui_release(v1.c cVar) {
        this.f945l = cVar;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui_release(v1.c cVar) {
        this.f952s = cVar;
    }

    public final void setRelease(v1.a aVar) {
        this.f943j = aVar;
    }

    public final void setReset(v1.a aVar) {
        this.f942i = aVar;
    }

    public final void setSavedStateRegistryOwner(p005b1.f fVar) {
        if (fVar != this.f949p) {
            this.f949p = fVar;
            setTag(R.id.view_tree_saved_state_registry_owner, fVar);
        }
    }

    public final void setUpdate(v1.a aVar) {
        this.f940g = aVar;
        this.f941h = true;
        this.f950q.d();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }
}
