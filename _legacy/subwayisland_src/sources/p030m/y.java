package p030m;

import I1.i;
import p004b0.c;

/* JADX INFO: loaded from: classes.dex */
public final class y implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f3862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f3864e;

    public y(int i2, int i3, u uVar) {
        this.f3860a = i2;
        this.f3861b = i3;
        this.f3862c = uVar;
        this.f3863d = ((long) i2) * 1000000;
        this.f3864e = ((long) i3) * 1000000;
    }

    @Override // p030m.w
    public final float b(long j2, float f, float f2, float f3) {
        float fT = this.f3860a == 0 ? 1.0f : c.t(j2 - this.f3864e, 0L, this.f3863d) / this.f3863d;
        if (fT < 0.0f) {
            fT = 0.0f;
        }
        float fB = this.f3862c.b(fT <= 1.0f ? fT : 1.0f);
        i iVar = M.f3784a;
        return (f2 * fB) + ((1 - fB) * f);
    }

    @Override // p030m.w
    public final float c(long j2, float f, float f2, float f3) {
        long jT = c.t(j2 - this.f3864e, 0L, this.f3863d);
        if (jT < 0) {
            return 0.0f;
        }
        if (jT == 0) {
            return f3;
        }
        return (b(jT, f, f2, f3) - b(jT - 1000000, f, f2, f3)) * 1000.0f;
    }

    @Override // p030m.w
    public final long e(float f, float f2, float f3) {
        return ((long) (this.f3861b + this.f3860a)) * 1000000;
    }
}
