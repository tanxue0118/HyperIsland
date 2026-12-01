package F1;

import p033n.AbstractC0278w;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends l0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p035n1.d f818g;

    public f0(p035n1.i iVar, v1.e eVar) {
        super(iVar, false);
        this.f818g = AbstractC0278w.d(this, this, eVar);
    }

    @Override // F1.e0
    public final void Z() {
        try {
            K1.a.h(AbstractC0278w.k(this.f818g), p025j1.l.f3281a, null);
        } catch (Throwable th) {
            e(p000a.a.k(th));
            throw th;
        }
    }
}
