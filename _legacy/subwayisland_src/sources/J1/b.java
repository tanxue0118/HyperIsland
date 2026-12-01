package J1;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d[] f1230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1231e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public y f1232g;

    public final d b() {
        d dVarC;
        y yVar;
        synchronized (this) {
            try {
                d[] dVarArrD = this.f1230d;
                if (dVarArrD == null) {
                    dVarArrD = d();
                    this.f1230d = dVarArrD;
                } else if (this.f1231e >= dVarArrD.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(dVarArrD, dVarArrD.length * 2);
                    w1.i.d(objArrCopyOf, "copyOf(this, newSize)");
                    this.f1230d = (d[]) objArrCopyOf;
                    dVarArrD = (d[]) objArrCopyOf;
                }
                int i2 = this.f;
                do {
                    dVarC = dVarArrD[i2];
                    if (dVarC == null) {
                        dVarC = c();
                        dVarArrD[i2] = dVarC;
                    }
                    i2++;
                    if (i2 >= dVarArrD.length) {
                        i2 = 0;
                    }
                } while (!dVarC.a(this));
                this.f = i2;
                this.f1231e++;
                yVar = this.f1232g;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (yVar != null) {
            yVar.w(1);
        }
        return dVarC;
    }

    public abstract d c();

    public abstract d[] d();

    public final void e(d dVar) {
        y yVar;
        int i2;
        p035n1.d[] dVarArrB;
        synchronized (this) {
            try {
                int i3 = this.f1231e - 1;
                this.f1231e = i3;
                yVar = this.f1232g;
                if (i3 == 0) {
                    this.f = 0;
                }
                w1.i.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                dVarArrB = dVar.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (p035n1.d dVar2 : dVarArrB) {
            if (dVar2 != null) {
                dVar2.e(p025j1.l.f3281a);
            }
        }
        if (yVar != null) {
            yVar.w(-1);
        }
    }

    public final y g() {
        y yVar;
        synchronized (this) {
            yVar = this.f1232g;
            if (yVar == null) {
                int i2 = this.f1231e;
                yVar = new y(1, Integer.MAX_VALUE, 2);
                yVar.q(Integer.valueOf(i2));
                this.f1232g = yVar;
            }
        }
        return yVar;
    }
}
