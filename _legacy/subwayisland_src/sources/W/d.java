package W;

import p030m.u;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements j, u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1856a;

    @Override // W.j
    public double a(double d2) {
        double d3;
        switch (this.f1856a) {
            case 0:
                double dPow = d2 < 0.0d ? -d2 : d2;
                if (dPow >= 0.0031308049535603718d) {
                    dPow = Math.pow(dPow, 0.4166666666666667d) - 0.05213270142180095d;
                    d3 = 0.9478672985781991d;
                } else {
                    d3 = 0.07739938080495357d;
                }
                return Math.copySign(dPow / d3, d2);
            case 1:
                double d4 = d2 < 0.0d ? -d2 : d2;
                return Math.copySign(d4 >= 0.04045d ? Math.pow((0.9478672985781991d * d4) + 0.05213270142180095d, 2.4d) : d4 * 0.07739938080495357d, d2);
            default:
                return d2;
        }
    }

    @Override // p030m.u
    public float b(float f) {
        return f;
    }
}
