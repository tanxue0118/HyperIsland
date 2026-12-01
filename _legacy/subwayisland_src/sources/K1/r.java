package K1;

import F1.AbstractC0054a;
import F1.AbstractC0077y;
import p033n.AbstractC0278w;

/* JADX INFO: loaded from: classes.dex */
public class r extends AbstractC0054a implements p1.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p035n1.d f1333g;

    public r(p035n1.d dVar, p035n1.i iVar) {
        super(iVar, true);
        this.f1333g = dVar;
    }

    @Override // F1.e0
    public void C(Object obj) {
        a.h(AbstractC0278w.k(this.f1333g), AbstractC0077y.p(obj), null);
    }

    @Override // F1.e0
    public void D(Object obj) {
        this.f1333g.e(AbstractC0077y.p(obj));
    }

    @Override // F1.e0
    public final boolean U() {
        return true;
    }

    @Override // p1.d
    public final p1.d q() {
        p035n1.d dVar = this.f1333g;
        if (dVar instanceof p1.d) {
            return (p1.d) dVar;
        }
        return null;
    }
}
