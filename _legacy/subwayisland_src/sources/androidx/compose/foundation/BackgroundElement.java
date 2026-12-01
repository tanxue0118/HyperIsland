package androidx.compose.foundation;

import C.AbstractC0026n;
import O.n;
import V.AbstractC0106m;
import V.I;
import V.q;
import V.y;
import p024j0.O;
import p033n.C0271o;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
final class BackgroundElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0106m f2045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f2046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I f2047d;

    public BackgroundElement(long j2, y yVar, float f, I i2, int i3) {
        j2 = (i3 & 1) != 0 ? q.f1774g : j2;
        yVar = (i3 & 2) != 0 ? null : yVar;
        this.f2044a = j2;
        this.f2045b = yVar;
        this.f2046c = f;
        this.f2047d = i2;
    }

    @Override // p024j0.O
    public final n e() {
        C0271o c0271o = new C0271o();
        c0271o.f4026q = this.f2044a;
        c0271o.f4027r = this.f2045b;
        c0271o.f4028s = this.f2046c;
        c0271o.f4029t = this.f2047d;
        c0271o.f4030u = 9205357640488583168L;
        return c0271o;
    }

    public final boolean equals(Object obj) {
        BackgroundElement backgroundElement = obj instanceof BackgroundElement ? (BackgroundElement) obj : null;
        return backgroundElement != null && q.c(this.f2044a, backgroundElement.f2044a) && i.a(this.f2045b, backgroundElement.f2045b) && this.f2046c == backgroundElement.f2046c && i.a(this.f2047d, backgroundElement.f2047d);
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        C0271o c0271o = (C0271o) nVar;
        c0271o.f4026q = this.f2044a;
        c0271o.f4027r = this.f2045b;
        c0271o.f4028s = this.f2046c;
        c0271o.f4029t = this.f2047d;
    }

    public final int hashCode() {
        int i2 = q.f1775h;
        int iHashCode = Long.hashCode(this.f2044a) * 31;
        AbstractC0106m abstractC0106m = this.f2045b;
        return this.f2047d.hashCode() + AbstractC0026n.a(this.f2046c, (iHashCode + (abstractC0106m != null ? abstractC0106m.hashCode() : 0)) * 31, 31);
    }
}
