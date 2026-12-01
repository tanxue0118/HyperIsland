package androidx.compose.foundation.layout;

import C.AbstractC0026n;
import E0.e;
import O.n;
import p024j0.O;
import p042r.F;

/* JADX INFO: loaded from: classes.dex */
final class SizeElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f2102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f2103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2104e;

    public SizeElement(float f, float f2, float f3, float f4, boolean z2) {
        this.f2100a = f;
        this.f2101b = f2;
        this.f2102c = f3;
        this.f2103d = f4;
        this.f2104e = z2;
    }

    @Override // p024j0.O
    public final n e() {
        F f = new F();
        f.f4607q = this.f2100a;
        f.f4608r = this.f2101b;
        f.f4609s = this.f2102c;
        f.f4610t = this.f2103d;
        f.f4611u = this.f2104e;
        return f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeElement)) {
            return false;
        }
        SizeElement sizeElement = (SizeElement) obj;
        return e.a(this.f2100a, sizeElement.f2100a) && e.a(this.f2101b, sizeElement.f2101b) && e.a(this.f2102c, sizeElement.f2102c) && e.a(this.f2103d, sizeElement.f2103d) && this.f2104e == sizeElement.f2104e;
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        F f = (F) nVar;
        f.f4607q = this.f2100a;
        f.f4608r = this.f2101b;
        f.f4609s = this.f2102c;
        f.f4610t = this.f2103d;
        f.f4611u = this.f2104e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2104e) + AbstractC0026n.a(this.f2103d, AbstractC0026n.a(this.f2102c, AbstractC0026n.a(this.f2101b, Float.hashCode(this.f2100a) * 31, 31), 31), 31);
    }

    public /* synthetic */ SizeElement(float f, float f2, float f3, float f4, int i2) {
        this((i2 & 1) != 0 ? Float.NaN : f, (i2 & 2) != 0 ? Float.NaN : f2, (i2 & 4) != 0 ? Float.NaN : f3, (i2 & 8) != 0 ? Float.NaN : f4, true);
    }
}
