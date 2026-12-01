package I1;

/* JADX INFO: loaded from: classes.dex */
public final class s implements E, InterfaceC0084e, J1.p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ G f1179d;

    public s(G g2) {
        this.f1179d = g2;
    }

    @Override // I1.InterfaceC0084e
    public final Object f(InterfaceC0085f interfaceC0085f, p035n1.d dVar) throws Throwable {
        this.f1179d.f(interfaceC0085f, dVar);
        return o1.a.f4158d;
    }

    @Override // I1.E
    public final Object getValue() {
        return this.f1179d.getValue();
    }

    @Override // J1.p
    public final InterfaceC0084e k(p035n1.i iVar, int i2, int i3) {
        if (((i2 < 0 || i2 >= 2) && i2 != -2) || i3 != 2) {
            return ((i2 == 0 || i2 == -3) && i3 == 1) ? this : new J1.i(this, iVar, i2, i3);
        }
        return this;
    }
}
