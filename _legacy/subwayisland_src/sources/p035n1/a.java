package p035n1;

import p033n.AbstractC0274s;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f4090d;

    public a(h hVar) {
        this.f4090d = hVar;
    }

    @Override // p035n1.g
    public final h getKey() {
        return this.f4090d;
    }

    @Override // p035n1.i
    public g k(h hVar) {
        return AbstractC0274s.f(this, hVar);
    }

    @Override // p035n1.i
    public i o(h hVar) {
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
