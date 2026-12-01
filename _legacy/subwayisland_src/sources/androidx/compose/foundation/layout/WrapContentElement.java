package androidx.compose.foundation.layout;

import C.AbstractC0026n;
import O.n;
import p024j0.O;
import p030m.AbstractC0248g;
import p042r.I;
import v1.e;
import w1.i;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
final class WrapContentElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f2109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f2110d;

    /* JADX WARN: Multi-variable type inference failed */
    public WrapContentElement(int i2, boolean z2, e eVar, Object obj) {
        this.f2107a = i2;
        this.f2108b = z2;
        this.f2109c = (j) eVar;
        this.f2110d = obj;
    }

    @Override // p024j0.O
    public final n e() {
        I i2 = new I();
        i2.f4618q = this.f2107a;
        i2.f4619r = this.f2108b;
        i2.f4620s = this.f2109c;
        return i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WrapContentElement.class != obj.getClass()) {
            return false;
        }
        WrapContentElement wrapContentElement = (WrapContentElement) obj;
        return this.f2107a == wrapContentElement.f2107a && this.f2108b == wrapContentElement.f2108b && i.a(this.f2110d, wrapContentElement.f2110d);
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        I i2 = (I) nVar;
        i2.f4618q = this.f2107a;
        i2.f4619r = this.f2108b;
        i2.f4620s = this.f2109c;
    }

    public final int hashCode() {
        return this.f2110d.hashCode() + AbstractC0026n.c(AbstractC0248g.b(this.f2107a) * 31, 31, this.f2108b);
    }
}
