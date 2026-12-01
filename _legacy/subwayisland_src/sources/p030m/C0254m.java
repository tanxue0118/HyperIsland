package p030m;

/* JADX INFO: renamed from: m.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0254m extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f3833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f3834b;

    public C0254m(float f, float f2) {
        this.f3833a = f;
        this.f3834b = f2;
    }

    @Override // p030m.p
    public final float a(int i2) {
        if (i2 == 0) {
            return this.f3833a;
        }
        if (i2 != 1) {
            return 0.0f;
        }
        return this.f3834b;
    }

    @Override // p030m.p
    public final int b() {
        return 2;
    }

    @Override // p030m.p
    public final p c() {
        return new C0254m(0.0f, 0.0f);
    }

    @Override // p030m.p
    public final void d() {
        this.f3833a = 0.0f;
        this.f3834b = 0.0f;
    }

    @Override // p030m.p
    public final void e(float f, int i2) {
        if (i2 == 0) {
            this.f3833a = f;
        } else {
            if (i2 != 1) {
                return;
            }
            this.f3834b = f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0254m) {
            C0254m c0254m = (C0254m) obj;
            if (c0254m.f3833a == this.f3833a && c0254m.f3834b == this.f3834b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3834b) + (Float.hashCode(this.f3833a) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.f3833a + ", v2 = " + this.f3834b;
    }
}
