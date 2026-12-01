package V;

import C.AbstractC0026n;
import android.graphics.BlendModeColorFilter;

/* JADX INFO: renamed from: V.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0103j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BlendModeColorFilter f1762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f1763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1764c;

    public C0103j(long j2, int i2, BlendModeColorFilter blendModeColorFilter) {
        this.f1762a = blendModeColorFilter;
        this.f1763b = j2;
        this.f1764c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0103j)) {
            return false;
        }
        C0103j c0103j = (C0103j) obj;
        return q.c(this.f1763b, c0103j.f1763b) && AbstractC0106m.l(this.f1764c, c0103j.f1764c);
    }

    public final int hashCode() {
        int i2 = q.f1775h;
        return Integer.hashCode(this.f1764c) + (Long.hashCode(this.f1763b) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BlendModeColorFilter(color=");
        AbstractC0026n.l(this.f1763b, sb, ", blendMode=");
        int i2 = this.f1764c;
        if (AbstractC0106m.l(i2, 0)) {
            str = "Clear";
        } else if (AbstractC0106m.l(i2, 1)) {
            str = "Src";
        } else if (AbstractC0106m.l(i2, 2)) {
            str = "Dst";
        } else if (AbstractC0106m.l(i2, 3)) {
            str = "SrcOver";
        } else if (AbstractC0106m.l(i2, 4)) {
            str = "DstOver";
        } else if (AbstractC0106m.l(i2, 5)) {
            str = "SrcIn";
        } else if (AbstractC0106m.l(i2, 6)) {
            str = "DstIn";
        } else if (AbstractC0106m.l(i2, 7)) {
            str = "SrcOut";
        } else if (AbstractC0106m.l(i2, 8)) {
            str = "DstOut";
        } else if (AbstractC0106m.l(i2, 9)) {
            str = "SrcAtop";
        } else if (AbstractC0106m.l(i2, 10)) {
            str = "DstAtop";
        } else if (AbstractC0106m.l(i2, 11)) {
            str = "Xor";
        } else if (AbstractC0106m.l(i2, 12)) {
            str = "Plus";
        } else if (AbstractC0106m.l(i2, 13)) {
            str = "Modulate";
        } else if (AbstractC0106m.l(i2, 14)) {
            str = "Screen";
        } else if (AbstractC0106m.l(i2, 15)) {
            str = "Overlay";
        } else if (AbstractC0106m.l(i2, 16)) {
            str = "Darken";
        } else if (AbstractC0106m.l(i2, 17)) {
            str = "Lighten";
        } else if (AbstractC0106m.l(i2, 18)) {
            str = "ColorDodge";
        } else if (AbstractC0106m.l(i2, 19)) {
            str = "ColorBurn";
        } else if (AbstractC0106m.l(i2, 20)) {
            str = "HardLight";
        } else if (AbstractC0106m.l(i2, 21)) {
            str = "Softlight";
        } else if (AbstractC0106m.l(i2, 22)) {
            str = "Difference";
        } else if (AbstractC0106m.l(i2, 23)) {
            str = "Exclusion";
        } else if (AbstractC0106m.l(i2, 24)) {
            str = "Multiply";
        } else if (AbstractC0106m.l(i2, 25)) {
            str = "Hue";
        } else if (AbstractC0106m.l(i2, 26)) {
            str = "Saturation";
        } else if (AbstractC0106m.l(i2, 27)) {
            str = "Color";
        } else {
            str = AbstractC0106m.l(i2, 28) ? "Luminosity" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }
}
