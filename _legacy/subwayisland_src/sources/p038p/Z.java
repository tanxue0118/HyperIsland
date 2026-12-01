package p038p;

import E0.n;
import p007c0.a;
import p035n1.d;
import p1.c;

/* JADX INFO: loaded from: classes.dex */
public final class Z implements a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q0 f4261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4262e;

    public Z(q0 q0Var, boolean z2) {
        this.f4261d = q0Var;
        this.f4262e = z2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p007c0.a
    public final Object a0(long j2, long j3, d dVar) throws Throwable {
        Y y2;
        long jD;
        if (dVar instanceof Y) {
            y2 = (Y) dVar;
            int i2 = y2.f4260j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                y2.f4260j = i2 - Integer.MIN_VALUE;
            } else {
                y2 = new Y(this, (c) dVar);
            }
        } else {
            y2 = new Y(this, (c) dVar);
        }
        Object objB = y2.f4258h;
        o1.a aVar = o1.a.f4158d;
        int i3 = y2.f4260j;
        if (i3 == 0) {
            p000a.a.V(objB);
            if (this.f4262e) {
                y2.f4257g = j3;
                y2.f4260j = 1;
                objB = this.f4261d.b(j3, y2);
                if (objB == aVar) {
                    return aVar;
                }
            } else {
                jD = 0;
            }
            return new n(jD);
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j3 = y2.f4257g;
        p000a.a.V(objB);
        jD = n.d(j3, ((n) objB).f739a);
        return new n(jD);
    }

    @Override // p007c0.a
    public final long e0(long j2, long j3, int i2) {
        if (!this.f4262e) {
            return 0L;
        }
        q0 q0Var = this.f4261d;
        if (q0Var.f4379a.b()) {
            return 0L;
        }
        return q0Var.g(q0Var.c(q0Var.f4379a.c(q0Var.c(q0Var.f(j3)))));
    }
}
