package p045s0;

import C.AbstractC0026n;
import p004b0.c;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0321a f4779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4783e;
    public final float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f4784g;

    public o(C0321a c0321a, int i2, int i3, int i4, int i5, float f, float f2) {
        this.f4779a = c0321a;
        this.f4780b = i2;
        this.f4781c = i3;
        this.f4782d = i4;
        this.f4783e = i5;
        this.f = f;
        this.f4784g = f2;
    }

    public final int a(int i2) {
        int i3 = this.f4781c;
        int i4 = this.f4780b;
        return c.s(i2, i4, i3) - i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f4779a.equals(oVar.f4779a) && this.f4780b == oVar.f4780b && this.f4781c == oVar.f4781c && this.f4782d == oVar.f4782d && this.f4783e == oVar.f4783e && Float.compare(this.f, oVar.f) == 0 && Float.compare(this.f4784g, oVar.f4784g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4784g) + AbstractC0026n.a(this.f, AbstractC0026n.b(this.f4783e, AbstractC0026n.b(this.f4782d, AbstractC0026n.b(this.f4781c, AbstractC0026n.b(this.f4780b, this.f4779a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "ParagraphInfo(paragraph=" + this.f4779a + ", startIndex=" + this.f4780b + ", endIndex=" + this.f4781c + ", startLineIndex=" + this.f4782d + ", endLineIndex=" + this.f4783e + ", top=" + this.f + ", bottom=" + this.f4784g + ')';
    }
}
