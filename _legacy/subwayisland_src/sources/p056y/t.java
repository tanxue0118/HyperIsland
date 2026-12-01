package p056y;

import H0.a;
import U.c;
import U.f;
import V.AbstractC0106m;
import V.q;
import android.R;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AnimationUtils;
import p028k1.w;
import p040q.k;
import w1.i;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class t extends View {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f5462i = {R.attr.state_pressed, R.attr.state_enabled};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f5463j = new int[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public E f5464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f5465e;
    public Long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f5466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f5467h;

    private final void setRippleState(boolean z2) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.f5466g;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l2 = this.f;
        long jLongValue = jCurrentAnimationTimeMillis - (l2 != null ? l2.longValue() : 0L);
        if (z2 || jLongValue >= 5) {
            int[] iArr = z2 ? f5462i : f5463j;
            E e2 = this.f5464d;
            if (e2 != null) {
                e2.setState(iArr);
            }
        } else {
            a aVar = new a(9, this);
            this.f5466g = aVar;
            postDelayed(aVar, 50L);
        }
        this.f = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$2(t tVar) {
        E e2 = tVar.f5464d;
        if (e2 != null) {
            e2.setState(f5463j);
        }
        tVar.f5466g = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(k kVar, boolean z2, long j2, int i2, long j3, float f, v1.a aVar) {
        if (this.f5464d == null || !Boolean.valueOf(z2).equals(this.f5465e)) {
            E e2 = new E(z2);
            setBackground(e2);
            this.f5464d = e2;
            this.f5465e = Boolean.valueOf(z2);
        }
        E e3 = this.f5464d;
        i.b(e3);
        this.f5467h = (j) aVar;
        Integer num = e3.f;
        if (num == null || num.intValue() != i2) {
            e3.f = Integer.valueOf(i2);
            D.f5396a.a(e3, i2);
        }
        e(j2, j3, f);
        if (z2) {
            e3.setHotspot(c.d(kVar.f4505a), c.e(kVar.f4505a));
        } else {
            e3.setHotspot(e3.getBounds().centerX(), e3.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void c() {
        this.f5467h = null;
        a aVar = this.f5466g;
        if (aVar != null) {
            removeCallbacks(aVar);
            a aVar2 = this.f5466g;
            i.b(aVar2);
            aVar2.run();
        } else {
            E e2 = this.f5464d;
            if (e2 != null) {
                e2.setState(f5463j);
            }
        }
        E e3 = this.f5464d;
        if (e3 == null) {
            return;
        }
        e3.setVisible(false, false);
        unscheduleDrawable(e3);
    }

    public final void d() {
        setRippleState(false);
    }

    public final void e(long j2, long j3, float f) {
        E e2 = this.f5464d;
        if (e2 == null) {
            return;
        }
        long jB = q.b(p004b0.c.p(f, 1.0f), j3);
        q qVar = e2.f5398e;
        if (!(qVar == null ? false : q.c(qVar.f1776a, jB))) {
            e2.f5398e = new q(jB);
            e2.setColor(ColorStateList.valueOf(AbstractC0106m.z(jB)));
        }
        Rect rect = new Rect(0, 0, w.N(f.d(j2)), w.N(f.b(j2)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        e2.setBounds(rect);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [v1.a, w1.j] */
    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        ?? r2 = this.f5467h;
        if (r2 != 0) {
            r2.d();
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }
}
