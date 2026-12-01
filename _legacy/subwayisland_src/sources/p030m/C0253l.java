package p030m;

/* JADX INFO: renamed from: m.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0253l extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f3832a;

    public C0253l(float f) {
        this.f3832a = f;
    }

    @Override // p030m.p
    public final float a(int i2) {
        if (i2 == 0) {
            return this.f3832a;
        }
        return 0.0f;
    }

    @Override // p030m.p
    public final int b() {
        return 1;
    }

    @Override // p030m.p
    public final p c() {
        return new C0253l(0.0f);
    }

    @Override // p030m.p
    public final void d() {
        this.f3832a = 0.0f;
    }

    @Override // p030m.p
    public final void e(float f, int i2) {
        if (i2 == 0) {
            this.f3832a = f;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0253l) && ((C0253l) obj).f3832a == this.f3832a;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3832a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.f3832a;
    }
}
