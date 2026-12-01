package V;

import C.AbstractC0026n;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.os.Build;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class y extends G {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f1784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f1785e;
    public final long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1786g;

    public y(List list, long j2, long j3, int i2) {
        this.f1784d = list;
        this.f1785e = j2;
        this.f = j3;
        this.f1786g = i2;
    }

    @Override // V.G
    public final Shader D(long j2) {
        Shader.TileMode tileModeB;
        long j3 = this.f1785e;
        float fD = U.c.d(j3) == Float.POSITIVE_INFINITY ? U.f.d(j2) : U.c.d(j3);
        float fB = U.c.e(j3) == Float.POSITIVE_INFINITY ? U.f.b(j2) : U.c.e(j3);
        long j4 = this.f;
        float fD2 = U.c.d(j4) == Float.POSITIVE_INFINITY ? U.f.d(j2) : U.c.d(j4);
        float fB2 = U.c.e(j4) == Float.POSITIVE_INFINITY ? U.f.b(j2) : U.c.e(j4);
        long jB = p000a.a.b(fD, fB);
        long jB2 = p000a.a.b(fD2, fB2);
        List list = this.f1784d;
        if (list.size() < 2) {
            throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
        }
        float fD3 = U.c.d(jB);
        float fE = U.c.e(jB);
        float fD4 = U.c.d(jB2);
        float fE2 = U.c.e(jB2);
        int size = list.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = AbstractC0106m.z(((q) list.get(i2)).f1776a);
        }
        int i3 = this.f1786g;
        if (AbstractC0106m.p(i3, 0)) {
            tileModeB = Shader.TileMode.CLAMP;
        } else if (AbstractC0106m.p(i3, 1)) {
            tileModeB = Shader.TileMode.REPEAT;
        } else if (AbstractC0106m.p(i3, 2)) {
            tileModeB = Shader.TileMode.MIRROR;
        } else {
            tileModeB = (!AbstractC0106m.p(i3, 3) || Build.VERSION.SDK_INT < 31) ? Shader.TileMode.CLAMP : L.f1743a.b();
        }
        return new LinearGradient(fD3, fE, fD4, fE2, iArr, (float[]) null, tileModeB);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f1784d.equals(yVar.f1784d) && w1.i.a(null, null) && U.c.b(this.f1785e, yVar.f1785e) && U.c.b(this.f, yVar.f) && AbstractC0106m.p(this.f1786g, yVar.f1786g);
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1786g) + AbstractC0026n.d(this.f, AbstractC0026n.d(this.f1785e, this.f1784d.hashCode() * 961, 31), 31);
    }

    public final String toString() {
        String str;
        String str2;
        long j2 = this.f1785e;
        String str3 = "";
        if (p000a.a.z(j2)) {
            str = "start=" + ((Object) U.c.j(j2)) + ", ";
        } else {
            str = "";
        }
        long j3 = this.f;
        if (p000a.a.z(j3)) {
            str3 = "end=" + ((Object) U.c.j(j3)) + ", ";
        }
        StringBuilder sb = new StringBuilder("LinearGradient(colors=");
        sb.append(this.f1784d);
        sb.append(", stops=null, ");
        sb.append(str);
        sb.append(str3);
        sb.append("tileMode=");
        int i2 = this.f1786g;
        if (AbstractC0106m.p(i2, 0)) {
            str2 = "Clamp";
        } else if (AbstractC0106m.p(i2, 1)) {
            str2 = "Repeated";
        } else if (AbstractC0106m.p(i2, 2)) {
            str2 = "Mirror";
        } else {
            str2 = AbstractC0106m.p(i2, 3) ? "Decal" : "Unknown";
        }
        sb.append((Object) str2);
        sb.append(')');
        return sb.toString();
    }
}
