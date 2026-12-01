package H1;

import F1.AbstractC0077y;
import F1.C0068o;
import F1.t0;
import K1.s;
import K1.u;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final class j extends s {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f1026h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicReferenceArray f1027i;

    public j(long j2, j jVar, b bVar, int i2) {
        super(j2, jVar, i2);
        this.f1026h = bVar;
        this.f1027i = new AtomicReferenceArray(d.f1004b * 2);
    }

    @Override // K1.s
    public final int f() {
        return d.f1004b;
    }

    @Override // K1.s
    public final void g(int i2, p035n1.i iVar) throws IllegalAccessException, InvocationTargetException {
        b bVar;
        C0068o c0068oA;
        C0068o c0068oA2;
        int i3 = d.f1004b;
        boolean z2 = i2 >= i3;
        if (z2) {
            i2 -= i3;
        }
        Object obj = this.f1027i.get(i2 * 2);
        while (true) {
            Object objK = k(i2);
            boolean z3 = objK instanceof t0;
            bVar = this.f1026h;
            if (z3 || (objK instanceof r)) {
                if (j(objK, i2, z2 ? d.f1011j : d.f1012k)) {
                    m(i2, null);
                    l(i2, !z2);
                    if (z2) {
                        w1.i.b(bVar);
                        v1.c cVar = bVar.f1001e;
                        if (cVar == null || (c0068oA = K1.a.a(cVar, obj, null)) == null) {
                            return;
                        }
                        AbstractC0077y.j(c0068oA, iVar);
                        return;
                    }
                    return;
                }
            } else {
                if (objK == d.f1011j || objK == d.f1012k) {
                    break;
                }
                if (objK != d.f1008g && objK != d.f) {
                    if (objK == d.f1010i || objK == d.f1006d || objK == d.f1013l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objK).toString());
                }
            }
        }
        m(i2, null);
        if (z2) {
            w1.i.b(bVar);
            v1.c cVar2 = bVar.f1001e;
            if (cVar2 == null || (c0068oA2 = K1.a.a(cVar2, obj, null)) == null) {
                return;
            }
            AbstractC0077y.j(c0068oA2, iVar);
        }
    }

    public final boolean j(Object obj, int i2, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f1027i;
        int i3 = (i2 * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i3, obj, obj2)) {
            if (atomicReferenceArray.get(i3) != obj) {
                return false;
            }
        }
        return true;
    }

    public final Object k(int i2) {
        return this.f1027i.get((i2 * 2) + 1);
    }

    public final void l(int i2, boolean z2) {
        if (z2) {
            b bVar = this.f1026h;
            w1.i.b(bVar);
            bVar.E((this.f * ((long) d.f1004b)) + ((long) i2));
        }
        h();
    }

    public final void m(int i2, Object obj) {
        this.f1027i.lazySet(i2 * 2, obj);
    }

    public final void n(int i2, u uVar) {
        this.f1027i.set((i2 * 2) + 1, uVar);
    }
}
