package p027k0;

import C.AbstractC0002b;
import C.C0023l0;
import C.P0;
import O.p;
import p033n.AbstractC0274s;
import p035n1.g;
import p035n1.h;
import p035n1.i;
import v1.e;

/* JADX INFO: renamed from: k0.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0233v0 implements p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0023l0 f3610d;

    public C0233v0() {
        int i2 = AbstractC0002b.f442b;
        this.f3610d = new C0023l0(1.0f);
    }

    @Override // O.p
    public final float d() {
        C0023l0 c0023l0 = this.f3610d;
        return ((P0) M.p.t(c0023l0.f474e, c0023l0)).f396c;
    }

    @Override // p035n1.i
    public final g k(h hVar) {
        return AbstractC0274s.f(this, hVar);
    }

    @Override // p035n1.i
    public final i o(h hVar) {
        return AbstractC0274s.j(this, hVar);
    }

    @Override // p035n1.i
    public final Object s(Object obj, e eVar) {
        return eVar.g(obj, this);
    }

    @Override // p035n1.i
    public final i t(i iVar) {
        return AbstractC0274s.k(this, iVar);
    }
}
