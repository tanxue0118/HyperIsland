package androidx.compose.foundation.layout;

import C.AbstractC0026n;
import E0.e;
import O.n;
import p024j0.O;
import p042r.x;

/* JADX INFO: loaded from: classes.dex */
final class PaddingElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f2097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f2098d;

    public PaddingElement(float f, float f2, float f3, float f4) {
        this.f2095a = f;
        this.f2096b = f2;
        this.f2097c = f3;
        this.f2098d = f4;
        if ((f < 0.0f && !e.a(f, Float.NaN)) || ((f2 < 0.0f && !e.a(f2, Float.NaN)) || ((f3 < 0.0f && !e.a(f3, Float.NaN)) || (f4 < 0.0f && !e.a(f4, Float.NaN))))) {
            throw new IllegalArgumentException("Padding must be non-negative");
        }
    }

    @Override // p024j0.O
    public final n e() {
        x xVar = new x();
        xVar.f4667q = this.f2095a;
        xVar.f4668r = this.f2096b;
        xVar.f4669s = this.f2097c;
        xVar.f4670t = this.f2098d;
        xVar.f4671u = true;
        return xVar;
    }

    public final boolean equals(Object obj) {
        PaddingElement paddingElement = obj instanceof PaddingElement ? (PaddingElement) obj : null;
        return paddingElement != null && e.a(this.f2095a, paddingElement.f2095a) && e.a(this.f2096b, paddingElement.f2096b) && e.a(this.f2097c, paddingElement.f2097c) && e.a(this.f2098d, paddingElement.f2098d);
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        x xVar = (x) nVar;
        xVar.f4667q = this.f2095a;
        xVar.f4668r = this.f2096b;
        xVar.f4669s = this.f2097c;
        xVar.f4670t = this.f2098d;
        xVar.f4671u = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + AbstractC0026n.a(this.f2098d, AbstractC0026n.a(this.f2097c, AbstractC0026n.a(this.f2096b, Float.hashCode(this.f2095a) * 31, 31), 31), 31);
    }
}
