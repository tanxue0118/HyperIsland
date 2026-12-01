package p010d0;

import C.AbstractC0026n;
import U.c;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2479e;
    public final float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2480g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f2481h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f2482i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f2483j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f2484k;

    public u(long j2, long j3, long j4, long j5, boolean z2, float f, int i2, boolean z3, ArrayList arrayList, long j6, long j7) {
        this.f2475a = j2;
        this.f2476b = j3;
        this.f2477c = j4;
        this.f2478d = j5;
        this.f2479e = z2;
        this.f = f;
        this.f2480g = i2;
        this.f2481h = z3;
        this.f2482i = arrayList;
        this.f2483j = j6;
        this.f2484k = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return r.a(this.f2475a, uVar.f2475a) && this.f2476b == uVar.f2476b && c.b(this.f2477c, uVar.f2477c) && c.b(this.f2478d, uVar.f2478d) && this.f2479e == uVar.f2479e && Float.compare(this.f, uVar.f) == 0 && q.e(this.f2480g, uVar.f2480g) && this.f2481h == uVar.f2481h && this.f2482i.equals(uVar.f2482i) && c.b(this.f2483j, uVar.f2483j) && c.b(this.f2484k, uVar.f2484k);
    }

    public final int hashCode() {
        return Long.hashCode(this.f2484k) + AbstractC0026n.d(this.f2483j, (this.f2482i.hashCode() + AbstractC0026n.c(AbstractC0026n.b(this.f2480g, AbstractC0026n.a(this.f, AbstractC0026n.c(AbstractC0026n.d(this.f2478d, AbstractC0026n.d(this.f2477c, AbstractC0026n.d(this.f2476b, Long.hashCode(this.f2475a) * 31, 31), 31), 31), 31, this.f2479e), 31), 31), 31, this.f2481h)) * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PointerInputEventData(id=");
        sb.append((Object) r.b(this.f2475a));
        sb.append(", uptime=");
        sb.append(this.f2476b);
        sb.append(", positionOnScreen=");
        sb.append((Object) c.j(this.f2477c));
        sb.append(", position=");
        sb.append((Object) c.j(this.f2478d));
        sb.append(", down=");
        sb.append(this.f2479e);
        sb.append(", pressure=");
        sb.append(this.f);
        sb.append(", type=");
        int i2 = this.f2480g;
        if (i2 == 1) {
            str = "Touch";
        } else if (i2 == 2) {
            str = "Mouse";
        } else if (i2 != 3) {
            str = i2 != 4 ? "Unknown" : "Eraser";
        } else {
            str = "Stylus";
        }
        sb.append((Object) str);
        sb.append(", activeHover=");
        sb.append(this.f2481h);
        sb.append(", historical=");
        sb.append(this.f2482i);
        sb.append(", scrollDelta=");
        sb.append((Object) c.j(this.f2483j));
        sb.append(", originalEventPosition=");
        sb.append((Object) c.j(this.f2484k));
        sb.append(')');
        return sb.toString();
    }
}
