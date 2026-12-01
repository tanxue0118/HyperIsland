package U;

import C.AbstractC0026n;
import p028k1.w;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f1690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f1691e;
    public final long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f1692g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f1693h;

    static {
        long j2 = a.f1675a;
        p004b0.c.c(a.b(j2), a.c(j2));
    }

    public e(float f, float f2, float f3, float f4, long j2, long j3, long j4, long j5) {
        this.f1687a = f;
        this.f1688b = f2;
        this.f1689c = f3;
        this.f1690d = f4;
        this.f1691e = j2;
        this.f = j3;
        this.f1692g = j4;
        this.f1693h = j5;
    }

    public final float a() {
        return this.f1690d - this.f1688b;
    }

    public final float b() {
        return this.f1689c - this.f1687a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f1687a, eVar.f1687a) == 0 && Float.compare(this.f1688b, eVar.f1688b) == 0 && Float.compare(this.f1689c, eVar.f1689c) == 0 && Float.compare(this.f1690d, eVar.f1690d) == 0 && a.a(this.f1691e, eVar.f1691e) && a.a(this.f, eVar.f) && a.a(this.f1692g, eVar.f1692g) && a.a(this.f1693h, eVar.f1693h);
    }

    public final int hashCode() {
        int iA = AbstractC0026n.a(this.f1690d, AbstractC0026n.a(this.f1689c, AbstractC0026n.a(this.f1688b, Float.hashCode(this.f1687a) * 31, 31), 31), 31);
        int i2 = a.f1676b;
        return Long.hashCode(this.f1693h) + AbstractC0026n.d(this.f1692g, AbstractC0026n.d(this.f, AbstractC0026n.d(this.f1691e, iA, 31), 31), 31);
    }

    public final String toString() {
        String str = w.R(this.f1687a) + ", " + w.R(this.f1688b) + ", " + w.R(this.f1689c) + ", " + w.R(this.f1690d);
        long j2 = this.f1691e;
        long j3 = this.f;
        boolean zA = a.a(j2, j3);
        long j4 = this.f1692g;
        long j5 = this.f1693h;
        if (!zA || !a.a(j3, j4) || !a.a(j4, j5)) {
            return "RoundRect(rect=" + str + ", topLeft=" + ((Object) a.d(j2)) + ", topRight=" + ((Object) a.d(j3)) + ", bottomRight=" + ((Object) a.d(j4)) + ", bottomLeft=" + ((Object) a.d(j5)) + ')';
        }
        if (a.b(j2) == a.c(j2)) {
            return "RoundRect(rect=" + str + ", radius=" + w.R(a.b(j2)) + ')';
        }
        return "RoundRect(rect=" + str + ", x=" + w.R(a.b(j2)) + ", y=" + w.R(a.c(j2)) + ')';
    }
}
