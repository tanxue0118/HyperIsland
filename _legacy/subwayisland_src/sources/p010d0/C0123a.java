package p010d0;

import w1.i;

/* JADX INFO: renamed from: d0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0123a implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2424b;

    public C0123a(int i2) {
        this.f2424b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C0123a.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        i.c(obj, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType");
        return this.f2424b == ((C0123a) obj).f2424b;
    }

    public final int hashCode() {
        return this.f2424b;
    }

    public final String toString() {
        return "AndroidPointerIcon(type=" + this.f2424b + ')';
    }
}
