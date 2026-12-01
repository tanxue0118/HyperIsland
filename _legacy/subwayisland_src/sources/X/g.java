package X;

import C.AbstractC0026n;
import V.AbstractC0106m;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class g extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1936c = 4.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1937d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1938e = 0;

    public g(float f) {
        this.f1935b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f1935b == gVar.f1935b && this.f1936c == gVar.f1936c && AbstractC0106m.n(this.f1937d, gVar.f1937d) && AbstractC0106m.o(this.f1938e, gVar.f1938e) && i.a(null, null);
    }

    public final int hashCode() {
        return AbstractC0026n.b(this.f1938e, AbstractC0026n.b(this.f1937d, AbstractC0026n.a(this.f1936c, Float.hashCode(this.f1935b) * 31, 31), 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Stroke(width=");
        sb.append(this.f1935b);
        sb.append(", miter=");
        sb.append(this.f1936c);
        sb.append(", cap=");
        int i2 = this.f1937d;
        String str2 = "Unknown";
        if (AbstractC0106m.n(i2, 0)) {
            str = "Butt";
        } else if (AbstractC0106m.n(i2, 1)) {
            str = "Round";
        } else {
            str = AbstractC0106m.n(i2, 2) ? "Square" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(", join=");
        int i3 = this.f1938e;
        if (AbstractC0106m.o(i3, 0)) {
            str2 = "Miter";
        } else if (AbstractC0106m.o(i3, 1)) {
            str2 = "Round";
        } else if (AbstractC0106m.o(i3, 2)) {
            str2 = "Bevel";
        }
        sb.append((Object) str2);
        sb.append(", pathEffect=null)");
        return sb.toString();
    }
}
