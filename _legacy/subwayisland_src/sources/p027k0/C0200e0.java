package p027k0;

import android.view.ViewConfiguration;

/* JADX INFO: renamed from: k0.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0200e0 implements I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewConfiguration f3510a;

    public C0200e0(ViewConfiguration viewConfiguration) {
        this.f3510a = viewConfiguration;
    }

    @Override // p027k0.I0
    public final long a() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // p027k0.I0
    public final float b() {
        return this.f3510a.getScaledTouchSlop();
    }

    @Override // p027k0.I0
    public final float d() {
        return this.f3510a.getScaledMaximumFlingVelocity();
    }

    @Override // p027k0.I0
    public final long e() {
        return ViewConfiguration.getDoubleTapTimeout();
    }
}
