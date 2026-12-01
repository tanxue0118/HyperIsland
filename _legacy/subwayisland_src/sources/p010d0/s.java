package p010d0;

import U.c;
import java.util.ArrayList;
import p028k1.t;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f2464e;
    public final long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f2465g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f2466h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2467i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f2468j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f2469k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f2470l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0125c f2471m;

    public s(long j2, long j3, long j4, boolean z2, float f, long j5, long j6, boolean z3, boolean z4, int i2, long j7) {
        this.f2460a = j2;
        this.f2461b = j3;
        this.f2462c = j4;
        this.f2463d = z2;
        this.f2464e = f;
        this.f = j5;
        this.f2465g = j6;
        this.f2466h = z3;
        this.f2467i = i2;
        this.f2468j = j7;
        this.f2470l = 0L;
        C0125c c0125c = new C0125c();
        c0125c.f2426a = z4;
        c0125c.f2427b = z4;
        this.f2471m = c0125c;
    }

    public final void a() {
        C0125c c0125c = this.f2471m;
        c0125c.f2427b = true;
        c0125c.f2426a = true;
    }

    public final boolean b() {
        C0125c c0125c = this.f2471m;
        return c0125c.f2427b || c0125c.f2426a;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PointerInputChange(id=");
        sb.append((Object) r.b(this.f2460a));
        sb.append(", uptimeMillis=");
        sb.append(this.f2461b);
        sb.append(", position=");
        sb.append((Object) c.j(this.f2462c));
        sb.append(", pressed=");
        sb.append(this.f2463d);
        sb.append(", pressure=");
        sb.append(this.f2464e);
        sb.append(", previousUptimeMillis=");
        sb.append(this.f);
        sb.append(", previousPosition=");
        sb.append((Object) c.j(this.f2465g));
        sb.append(", previousPressed=");
        sb.append(this.f2466h);
        sb.append(", isConsumed=");
        sb.append(b());
        sb.append(", type=");
        int i2 = this.f2467i;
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
        sb.append(", historical=");
        Object obj = this.f2469k;
        if (obj == null) {
            obj = t.f3712d;
        }
        sb.append(obj);
        sb.append(",scrollDelta=");
        sb.append((Object) c.j(this.f2468j));
        sb.append(')');
        return sb.toString();
    }

    public s(long j2, long j3, long j4, boolean z2, float f, long j5, long j6, boolean z3, int i2, ArrayList arrayList, long j7, long j8) {
        this(j2, j3, j4, z2, f, j5, j6, z3, false, i2, j7);
        this.f2469k = arrayList;
        this.f2470l = j8;
    }
}
