package p035n1;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import o1.a;
import p1.d;

/* JADX INFO: loaded from: classes.dex */
public final class k implements d, d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f4097e = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "result");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f4098d;
    private volatile Object result;

    public k(d dVar) {
        a aVar = a.f4158d;
        this.f4098d = dVar;
        this.result = aVar;
    }

    @Override // p035n1.d
    public final void e(Object obj) {
        while (true) {
            Object obj2 = this.result;
            a aVar = a.f4159e;
            if (obj2 == aVar) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4097e;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, aVar, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != aVar) {
                    }
                }
                return;
            }
            a aVar2 = a.f4158d;
            if (obj2 != aVar2) {
                throw new IllegalStateException("Already resumed");
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f4097e;
            a aVar3 = a.f;
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(this, aVar2, aVar3)) {
                    this.f4098d.e(obj);
                    return;
                }
            } while (atomicReferenceFieldUpdater2.get(this) == aVar2);
        }
    }

    @Override // p1.d
    public final d q() {
        d dVar = this.f4098d;
        if (dVar instanceof d) {
            return (d) dVar;
        }
        return null;
    }

    public final String toString() {
        return "SafeContinuation for " + this.f4098d;
    }

    @Override // p035n1.d
    public final i w() {
        return this.f4098d.w();
    }
}
