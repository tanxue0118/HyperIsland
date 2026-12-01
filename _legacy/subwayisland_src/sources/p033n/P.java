package p033n;

import android.content.Context;
import android.widget.EdgeEffect;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class P extends EdgeEffect {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f3917b;

    public P(Context context) {
        super(context);
        this.f3916a = a.a(context).f721d * 1;
    }

    @Override // android.widget.EdgeEffect
    public final void onAbsorb(int i2) {
        this.f3917b = 0.0f;
        super.onAbsorb(i2);
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f, float f2) {
        this.f3917b = 0.0f;
        super.onPull(f, f2);
    }

    @Override // android.widget.EdgeEffect
    public final void onRelease() {
        this.f3917b = 0.0f;
        super.onRelease();
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f) {
        this.f3917b = 0.0f;
        super.onPull(f);
    }
}
