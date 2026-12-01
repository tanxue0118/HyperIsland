package p030m;

import C.AbstractC0026n;

/* JADX INFO: renamed from: m.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0255n extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f3835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f3836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f3837c;

    public C0255n(float f, float f2, float f3) {
        this.f3835a = f;
        this.f3836b = f2;
        this.f3837c = f3;
    }

    @Override // p030m.p
    public final float a(int i2) {
        if (i2 == 0) {
            return this.f3835a;
        }
        if (i2 == 1) {
            return this.f3836b;
        }
        if (i2 != 2) {
            return 0.0f;
        }
        return this.f3837c;
    }

    @Override // p030m.p
    public final int b() {
        return 3;
    }

    @Override // p030m.p
    public final p c() {
        return new C0255n(0.0f, 0.0f, 0.0f);
    }

    @Override // p030m.p
    public final void d() {
        this.f3835a = 0.0f;
        this.f3836b = 0.0f;
        this.f3837c = 0.0f;
    }

    @Override // p030m.p
    public final void e(float f, int i2) {
        if (i2 == 0) {
            this.f3835a = f;
        } else if (i2 == 1) {
            this.f3836b = f;
        } else {
            if (i2 != 2) {
                return;
            }
            this.f3837c = f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0255n) {
            C0255n c0255n = (C0255n) obj;
            if (c0255n.f3835a == this.f3835a && c0255n.f3836b == this.f3836b && c0255n.f3837c == this.f3837c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3837c) + AbstractC0026n.a(this.f3836b, Float.hashCode(this.f3835a) * 31, 31);
    }

    public final String toString() {
        return "AnimationVector3D: v1 = " + this.f3835a + ", v2 = " + this.f3836b + ", v3 = " + this.f3837c;
    }
}
