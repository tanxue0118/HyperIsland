package p030m;

import C.AbstractC0026n;

/* JADX INFO: renamed from: m.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0256o extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f3838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f3839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f3840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f3841d;

    public C0256o(float f, float f2, float f3, float f4) {
        this.f3838a = f;
        this.f3839b = f2;
        this.f3840c = f3;
        this.f3841d = f4;
    }

    @Override // p030m.p
    public final float a(int i2) {
        if (i2 == 0) {
            return this.f3838a;
        }
        if (i2 == 1) {
            return this.f3839b;
        }
        if (i2 == 2) {
            return this.f3840c;
        }
        if (i2 != 3) {
            return 0.0f;
        }
        return this.f3841d;
    }

    @Override // p030m.p
    public final int b() {
        return 4;
    }

    @Override // p030m.p
    public final p c() {
        return new C0256o(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // p030m.p
    public final void d() {
        this.f3838a = 0.0f;
        this.f3839b = 0.0f;
        this.f3840c = 0.0f;
        this.f3841d = 0.0f;
    }

    @Override // p030m.p
    public final void e(float f, int i2) {
        if (i2 == 0) {
            this.f3838a = f;
            return;
        }
        if (i2 == 1) {
            this.f3839b = f;
        } else if (i2 == 2) {
            this.f3840c = f;
        } else {
            if (i2 != 3) {
                return;
            }
            this.f3841d = f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0256o) {
            C0256o c0256o = (C0256o) obj;
            if (c0256o.f3838a == this.f3838a && c0256o.f3839b == this.f3839b && c0256o.f3840c == this.f3840c && c0256o.f3841d == this.f3841d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3841d) + AbstractC0026n.a(this.f3840c, AbstractC0026n.a(this.f3839b, Float.hashCode(this.f3838a) * 31, 31), 31);
    }

    public final String toString() {
        return "AnimationVector4D: v1 = " + this.f3838a + ", v2 = " + this.f3839b + ", v3 = " + this.f3840c + ", v4 = " + this.f3841d;
    }
}
