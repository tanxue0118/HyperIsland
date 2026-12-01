package p1;

import p035n1.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends a {
    public g(p035n1.d dVar) {
        super(dVar);
        if (dVar != null && dVar.w() != j.f4096d) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // p035n1.d
    public final p035n1.i w() {
        return j.f4096d;
    }
}
