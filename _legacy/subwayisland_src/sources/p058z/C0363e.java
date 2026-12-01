package p058z;

import C.AbstractC0026n;
import E0.e;

/* JADX INFO: renamed from: z.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0363e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f5600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f5601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f5602e;

    public C0363e(float f, float f2, float f3, float f4, float f5) {
        this.f5598a = f;
        this.f5599b = f2;
        this.f5600c = f3;
        this.f5601d = f4;
        this.f5602e = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0363e)) {
            return false;
        }
        C0363e c0363e = (C0363e) obj;
        return e.a(this.f5598a, c0363e.f5598a) && e.a(this.f5599b, c0363e.f5599b) && e.a(this.f5600c, c0363e.f5600c) && e.a(this.f5601d, c0363e.f5601d) && e.a(this.f5602e, c0363e.f5602e);
    }

    public final int hashCode() {
        return Float.hashCode(this.f5602e) + AbstractC0026n.a(this.f5601d, AbstractC0026n.a(this.f5600c, AbstractC0026n.a(this.f5599b, Float.hashCode(this.f5598a) * 31, 31), 31), 31);
    }
}
