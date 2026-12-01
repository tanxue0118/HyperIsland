package p038p;

import p030m.AbstractC0246e;
import p030m.InterfaceC0251j;
import p030m.K;
import p030m.s;

/* JADX INFO: renamed from: p.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0292f implements InterfaceC0288d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f4284b = AbstractC0246e.h(125, new s(0.25f, 0.1f, 0.25f));

    @Override // p038p.InterfaceC0288d
    public final float a(float f, float f2, float f3) {
        float fAbs = Math.abs((f2 + f) - f);
        float f4 = (0.3f * f3) - (0.0f * fAbs);
        float f5 = f3 - f4;
        if ((fAbs <= f3) && f5 < fAbs) {
            f4 = f3 - fAbs;
        }
        return f - f4;
    }

    @Override // p038p.InterfaceC0288d
    public final InterfaceC0251j b() {
        return this.f4284b;
    }
}
