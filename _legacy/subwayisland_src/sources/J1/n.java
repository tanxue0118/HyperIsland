package J1;

import F1.AbstractC0077y;
import I1.InterfaceC0084e;
import I1.InterfaceC0085f;

/* JADX INFO: loaded from: classes.dex */
public final class n extends h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p1.i f1265h;

    /* JADX WARN: Multi-variable type inference failed */
    public n(v1.f fVar, InterfaceC0084e interfaceC0084e, p035n1.i iVar, int i2, int i3) {
        super(interfaceC0084e, iVar, i2, i3);
        this.f1265h = (p1.i) fVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [p1.i, v1.f] */
    @Override // J1.h
    public final h a(p035n1.i iVar, int i2, int i3) {
        return new n(this.f1265h, this.f1247g, iVar, i2, i3);
    }

    @Override // J1.h
    public final Object c(InterfaceC0085f interfaceC0085f, p1.c cVar) {
        Object objC = AbstractC0077y.c(new m(this, interfaceC0085f, null), cVar);
        return objC == o1.a.f4158d ? objC : p025j1.l.f3281a;
    }
}
