package F1;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class Y extends e0 {
    public final boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(V v2) {
        super(true);
        boolean z2 = true;
        T(v2);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e0.f812e;
        InterfaceC0062i interfaceC0062i = (InterfaceC0062i) atomicReferenceFieldUpdater.get(this);
        C0063j c0063j = interfaceC0062i instanceof C0063j ? (C0063j) interfaceC0062i : null;
        if (c0063j == null) {
            z2 = false;
            break;
        }
        e0 e0VarO = c0063j.o();
        while (!e0VarO.N()) {
            InterfaceC0062i interfaceC0062i2 = (InterfaceC0062i) atomicReferenceFieldUpdater.get(e0VarO);
            C0063j c0063j2 = interfaceC0062i2 instanceof C0063j ? (C0063j) interfaceC0062i2 : null;
            if (c0063j2 == null) {
                z2 = false;
                break;
            }
            e0VarO = c0063j2.o();
        }
        this.f = z2;
    }

    @Override // F1.e0
    public final boolean N() {
        return this.f;
    }

    @Override // F1.e0
    public final boolean O() {
        return true;
    }
}
