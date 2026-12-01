package V;

import android.graphics.ColorSpace;
import java.util.function.DoubleUnaryOperator;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {
    public static final ColorSpace a(W.c cVar) {
        ColorSpace.Rgb.TransferParameters transferParameters;
        ColorSpace.Rgb rgb;
        if (w1.i.a(cVar, W.e.f1859c)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        if (w1.i.a(cVar, W.e.f1870o)) {
            return ColorSpace.get(ColorSpace.Named.ACES);
        }
        if (w1.i.a(cVar, W.e.f1871p)) {
            return ColorSpace.get(ColorSpace.Named.ACESCG);
        }
        if (w1.i.a(cVar, W.e.f1868m)) {
            return ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        }
        if (w1.i.a(cVar, W.e.f1863h)) {
            return ColorSpace.get(ColorSpace.Named.BT2020);
        }
        if (w1.i.a(cVar, W.e.f1862g)) {
            return ColorSpace.get(ColorSpace.Named.BT709);
        }
        if (w1.i.a(cVar, W.e.f1873r)) {
            return ColorSpace.get(ColorSpace.Named.CIE_LAB);
        }
        if (w1.i.a(cVar, W.e.f1872q)) {
            return ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        }
        if (w1.i.a(cVar, W.e.f1864i)) {
            return ColorSpace.get(ColorSpace.Named.DCI_P3);
        }
        if (w1.i.a(cVar, W.e.f1865j)) {
            return ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        }
        if (w1.i.a(cVar, W.e.f1861e)) {
            return ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        }
        if (w1.i.a(cVar, W.e.f)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        }
        if (w1.i.a(cVar, W.e.f1860d)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        }
        if (w1.i.a(cVar, W.e.f1866k)) {
            return ColorSpace.get(ColorSpace.Named.NTSC_1953);
        }
        if (w1.i.a(cVar, W.e.f1869n)) {
            return ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        }
        if (w1.i.a(cVar, W.e.f1867l)) {
            return ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        if (!(cVar instanceof W.r)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        W.r rVar = (W.r) cVar;
        float[] fArrA = rVar.f1901d.a();
        W.s sVar = rVar.f1903g;
        if (sVar != null) {
            transferParameters = new ColorSpace.Rgb.TransferParameters(sVar.f1915b, sVar.f1916c, sVar.f1917d, sVar.f1918e, sVar.f, sVar.f1919g, sVar.f1914a);
        } else {
            transferParameters = null;
        }
        if (transferParameters != null) {
            rgb = new ColorSpace.Rgb(cVar.f1853a, rVar.f1904h, fArrA, transferParameters);
        } else {
            String str = cVar.f1853a;
            final W.q qVar = rVar.f1908l;
            final int i2 = 0;
            DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: V.r
                @Override // java.util.function.DoubleUnaryOperator
                public final double applyAsDouble(double d2) {
                    switch (i2) {
                        case 0:
                            return ((Number) ((W.q) qVar).j(Double.valueOf(d2))).doubleValue();
                        default:
                            return ((Number) ((W.q) qVar).j(Double.valueOf(d2))).doubleValue();
                    }
                }
            };
            final W.q qVar2 = rVar.f1911o;
            final int i3 = 1;
            W.r rVar2 = (W.r) cVar;
            rgb = new ColorSpace.Rgb(str, rVar.f1904h, fArrA, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: V.r
                @Override // java.util.function.DoubleUnaryOperator
                public final double applyAsDouble(double d2) {
                    switch (i3) {
                        case 0:
                            return ((Number) ((W.q) qVar2).j(Double.valueOf(d2))).doubleValue();
                        default:
                            return ((Number) ((W.q) qVar2).j(Double.valueOf(d2))).doubleValue();
                    }
                }
            }, rVar2.f1902e, rVar2.f);
        }
        return rgb;
    }

    public static final W.c b(final ColorSpace colorSpace) {
        W.t tVar;
        int id = colorSpace.getId();
        if (id == ColorSpace.Named.SRGB.ordinal()) {
            return W.e.f1859c;
        }
        if (id == ColorSpace.Named.ACES.ordinal()) {
            return W.e.f1870o;
        }
        if (id == ColorSpace.Named.ACESCG.ordinal()) {
            return W.e.f1871p;
        }
        if (id == ColorSpace.Named.ADOBE_RGB.ordinal()) {
            return W.e.f1868m;
        }
        if (id == ColorSpace.Named.BT2020.ordinal()) {
            return W.e.f1863h;
        }
        if (id == ColorSpace.Named.BT709.ordinal()) {
            return W.e.f1862g;
        }
        if (id == ColorSpace.Named.CIE_LAB.ordinal()) {
            return W.e.f1873r;
        }
        if (id == ColorSpace.Named.CIE_XYZ.ordinal()) {
            return W.e.f1872q;
        }
        if (id == ColorSpace.Named.DCI_P3.ordinal()) {
            return W.e.f1864i;
        }
        if (id == ColorSpace.Named.DISPLAY_P3.ordinal()) {
            return W.e.f1865j;
        }
        if (id == ColorSpace.Named.EXTENDED_SRGB.ordinal()) {
            return W.e.f1861e;
        }
        if (id == ColorSpace.Named.LINEAR_EXTENDED_SRGB.ordinal()) {
            return W.e.f;
        }
        if (id == ColorSpace.Named.LINEAR_SRGB.ordinal()) {
            return W.e.f1860d;
        }
        if (id == ColorSpace.Named.NTSC_1953.ordinal()) {
            return W.e.f1866k;
        }
        if (id == ColorSpace.Named.PRO_PHOTO_RGB.ordinal()) {
            return W.e.f1869n;
        }
        if (id == ColorSpace.Named.SMPTE_C.ordinal()) {
            return W.e.f1867l;
        }
        if (!(colorSpace instanceof ColorSpace.Rgb)) {
            return W.e.f1859c;
        }
        ColorSpace.Rgb rgb = (ColorSpace.Rgb) colorSpace;
        ColorSpace.Rgb.TransferParameters transferParameters = rgb.getTransferParameters();
        if (rgb.getWhitePoint().length == 3) {
            float f = rgb.getWhitePoint()[0];
            float f2 = rgb.getWhitePoint()[1];
            float f3 = f + f2 + rgb.getWhitePoint()[2];
            tVar = new W.t(f / f3, f2 / f3);
        } else {
            tVar = new W.t(rgb.getWhitePoint()[0], rgb.getWhitePoint()[1]);
        }
        W.t tVar2 = tVar;
        W.s sVar = transferParameters != null ? new W.s(transferParameters.g, transferParameters.a, transferParameters.b, transferParameters.c, transferParameters.d, transferParameters.e, transferParameters.f) : null;
        String name = rgb.getName();
        float[] primaries = rgb.getPrimaries();
        float[] transform = rgb.getTransform();
        final int i2 = 0;
        W.j jVar = new W.j() { // from class: V.s
            @Override // W.j
            public final double a(double d2) {
                switch (i2) {
                    case 0:
                        return ((ColorSpace.Rgb) colorSpace).getOetf().applyAsDouble(d2);
                    default:
                        return ((ColorSpace.Rgb) colorSpace).getEotf().applyAsDouble(d2);
                }
            }
        };
        final int i3 = 1;
        return new W.r(name, primaries, tVar2, transform, jVar, new W.j() { // from class: V.s
            @Override // W.j
            public final double a(double d2) {
                switch (i3) {
                    case 0:
                        return ((ColorSpace.Rgb) colorSpace).getOetf().applyAsDouble(d2);
                    default:
                        return ((ColorSpace.Rgb) colorSpace).getEotf().applyAsDouble(d2);
                }
            }
        }, colorSpace.getMinValue(0), colorSpace.getMaxValue(0), sVar, rgb.getId());
    }
}
