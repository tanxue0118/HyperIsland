package p056y;

import C.AbstractC0026n;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f5429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f5430d;

    public h(float f, float f2, float f3, float f4) {
        this.f5427a = f;
        this.f5428b = f2;
        this.f5429c = f3;
        this.f5430d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f5427a == hVar.f5427a && this.f5428b == hVar.f5428b && this.f5429c == hVar.f5429c && this.f5430d == hVar.f5430d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5430d) + AbstractC0026n.a(this.f5429c, AbstractC0026n.a(this.f5428b, Float.hashCode(this.f5427a) * 31, 31), 31);
    }

    public final String toString() {
        return "RippleAlpha(draggedAlpha=" + this.f5427a + ", focusedAlpha=" + this.f5428b + ", hoveredAlpha=" + this.f5429c + ", pressedAlpha=" + this.f5430d + ')';
    }
}
