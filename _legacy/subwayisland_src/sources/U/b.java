package U;

import p028k1.w;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f1677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f1678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f1680d;

    public final void a(float f, float f2, float f3, float f4) {
        this.f1677a = Math.max(f, this.f1677a);
        this.f1678b = Math.max(f2, this.f1678b);
        this.f1679c = Math.min(f3, this.f1679c);
        this.f1680d = Math.min(f4, this.f1680d);
    }

    public final boolean b() {
        return this.f1677a >= this.f1679c || this.f1678b >= this.f1680d;
    }

    public final String toString() {
        return "MutableRect(" + w.R(this.f1677a) + ", " + w.R(this.f1678b) + ", " + w.R(this.f1679c) + ", " + w.R(this.f1680d) + ')';
    }
}
