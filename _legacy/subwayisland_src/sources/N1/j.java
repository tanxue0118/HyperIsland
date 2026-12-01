package N1;

import K1.s;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final class j extends s {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicReferenceArray f1518h;

    public j(long j2, j jVar, int i2) {
        super(j2, jVar, i2);
        this.f1518h = new AtomicReferenceArray(i.f);
    }

    @Override // K1.s
    public final int f() {
        return i.f;
    }

    @Override // K1.s
    public final void g(int i2, p035n1.i iVar) {
        this.f1518h.set(i2, i.f1517e);
        h();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f + ", hashCode=" + hashCode() + ']';
    }
}
