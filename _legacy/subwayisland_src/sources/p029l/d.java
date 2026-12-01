package p029l;

import E0.b;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3722b;

    public d(float f, b bVar) {
        this.f3721a = f;
        float fC = bVar.c();
        float f2 = e.f3723a;
        this.f3722b = fC * 386.0878f * 160.0f * 0.84f;
    }

    public final c a(float f) {
        double dB = b(f);
        double d2 = e.f3723a;
        double d3 = d2 - 1.0d;
        return new c(f, (float) (Math.exp((d2 / d3) * dB) * ((double) (this.f3721a * this.f3722b))), (long) (Math.exp(dB / d3) * 1000.0d));
    }

    public final double b(float f) {
        float[] fArr = b.f3717a;
        return Math.log(((double) (Math.abs(f) * 0.35f)) / ((double) (this.f3721a * this.f3722b)));
    }
}
