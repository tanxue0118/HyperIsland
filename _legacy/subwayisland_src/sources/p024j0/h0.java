package p024j0;

import p018h0.o;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements e0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f3204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final K f3205e;

    public h0(o oVar, K k2) {
        this.f3204d = oVar;
        this.f3205e = k2;
    }

    @Override // p024j0.e0
    public final boolean e() {
        return this.f3205e.h0().F();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return i.a(this.f3204d, h0Var.f3204d) && i.a(this.f3205e, h0Var.f3205e);
    }

    public final int hashCode() {
        return this.f3205e.hashCode() + (this.f3204d.hashCode() * 31);
    }

    public final String toString() {
        return "PlaceableResult(result=" + this.f3204d + ", placeable=" + this.f3205e + ')';
    }
}
