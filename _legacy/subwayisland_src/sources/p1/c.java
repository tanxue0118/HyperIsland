package p1;

import F1.C0059f;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p035n1.i f4494e;
    public transient p035n1.d f;

    public c(p035n1.d dVar, p035n1.i iVar) {
        super(dVar);
        this.f4494e = iVar;
    }

    @Override // p1.a
    public void l() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        p035n1.d dVar = this.f;
        if (dVar != null && dVar != this) {
            p035n1.g gVarK = w().k(p035n1.e.f4095d);
            w1.i.b(gVarK);
            K1.g gVar = (K1.g) dVar;
            do {
                atomicReferenceFieldUpdater = K1.g.f1311k;
            } while (atomicReferenceFieldUpdater.get(gVar) == K1.a.f1303d);
            Object obj = atomicReferenceFieldUpdater.get(gVar);
            C0059f c0059f = obj instanceof C0059f ? (C0059f) obj : null;
            if (c0059f != null) {
                c0059f.m();
            }
        }
        this.f = b.f4493d;
    }

    @Override // p035n1.d
    public p035n1.i w() {
        p035n1.i iVar = this.f4494e;
        w1.i.b(iVar);
        return iVar;
    }

    public c(p035n1.d dVar) {
        this(dVar, dVar != null ? dVar.w() : null);
    }
}
