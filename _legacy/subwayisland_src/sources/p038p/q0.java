package p038p;

import C.G;
import E0.n;
import I1.i;
import U.c;
import androidx.compose.foundation.gestures.a;
import p007c0.d;
import p007c0.g;
import p025j1.l;
import p033n.h0;
import v1.e;
import w1.s;

/* JADX INFO: loaded from: classes.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j0 f4379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h0 f4380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i f4381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public M f4382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4383e;
    public d f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4384g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Q f4385h = a.f2088a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n0 f4386i = new n0(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final G f4387j = new G(27, this);

    public q0(j0 j0Var, h0 h0Var, i iVar, M m2, boolean z2, d dVar) {
        this.f4379a = j0Var;
        this.f4380b = h0Var;
        this.f4381c = iVar;
        this.f4382d = m2;
        this.f4383e = z2;
        this.f = dVar;
    }

    public static final long a(q0 q0Var, Q q2, long j2, int i2) {
        g gVar = q0Var.f.f2369a;
        g gVar2 = null;
        g gVar3 = (gVar == null || !gVar.f1557p) ? null : (g) p000a.a.r(gVar);
        long jE0 = 0;
        long jZ = gVar3 != null ? gVar3.z(j2, i2) : 0L;
        long jG = c.g(j2, jZ);
        long jD = q0Var.d(q0Var.g(q2.a(q0Var.f(q0Var.d(c.a(jG, q0Var.f4382d == M.f4234e ? 1 : 2))))));
        long jG2 = c.g(jG, jD);
        g gVar4 = q0Var.f.f2369a;
        if (gVar4 != null && gVar4.f1557p) {
            gVar2 = (g) p000a.a.r(gVar4);
        }
        g gVar5 = gVar2;
        if (gVar5 != null) {
            jE0 = gVar5.e0(jD, jG2, i2);
        }
        return c.h(c.h(jZ, jD), jE0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j2, p1.c cVar) throws Throwable {
        k0 k0Var;
        s sVar;
        if (cVar instanceof k0) {
            k0Var = (k0) cVar;
            int i2 = k0Var.f4342j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                k0Var.f4342j = i2 - Integer.MIN_VALUE;
            } else {
                k0Var = new k0(this, cVar);
            }
        } else {
            k0Var = new k0(this, cVar);
        }
        Object obj = k0Var.f4340h;
        Object obj2 = o1.a.f4158d;
        int i3 = k0Var.f4342j;
        if (i3 == 0) {
            p000a.a.V(obj);
            s sVar2 = new s();
            sVar2.f5164d = j2;
            e m0Var = new m0(this, sVar2, j2, null);
            k0Var.f4339g = sVar2;
            k0Var.f4342j = 1;
            if (e(1, m0Var, k0Var) == obj2) {
                return obj2;
            }
            sVar = sVar2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sVar = k0Var.f4339g;
            p000a.a.V(obj);
        }
        return new n(sVar.f5164d);
    }

    public final float c(float f) {
        return this.f4383e ? f * (-1) : f;
    }

    public final long d(long j2) {
        return this.f4383e ? c.i(-1.0f, j2) : j2;
    }

    public final Object e(int i2, e eVar, p1.c cVar) {
        Object objE = this.f4379a.e(i2, new p0(this, eVar, null), cVar);
        return objE == o1.a.f4158d ? objE : l.f3281a;
    }

    public final float f(long j2) {
        return this.f4382d == M.f4234e ? c.d(j2) : c.e(j2);
    }

    public final long g(float f) {
        if (f == 0.0f) {
            return 0L;
        }
        return this.f4382d == M.f4234e ? p000a.a.b(f, 0.0f) : p000a.a.b(0.0f, f);
    }
}
