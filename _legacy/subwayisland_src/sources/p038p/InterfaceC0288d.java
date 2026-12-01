package p038p;

import p030m.InterfaceC0251j;

/* JADX INFO: renamed from: p.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0288d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0286c f4276a = C0286c.f4271a;

    default float a(float f, float f2, float f3) {
        f4276a.getClass();
        float f4 = f2 + f;
        if ((f >= 0.0f && f4 <= f3) || (f < 0.0f && f4 > f3)) {
            return 0.0f;
        }
        float f5 = f4 - f3;
        return Math.abs(f) < Math.abs(f5) ? f : f5;
    }

    default InterfaceC0251j b() {
        f4276a.getClass();
        return C0286c.f4272b;
    }
}
