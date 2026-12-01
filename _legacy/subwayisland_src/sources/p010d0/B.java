package p010d0;

import E0.b;
import F1.AbstractC0077y;
import F1.C0059f;
import F1.l0;
import U.f;
import java.lang.reflect.InvocationTargetException;
import p033n.AbstractC0278w;
import p035n1.d;
import p035n1.i;
import p035n1.j;
import p038p.C0308w;
import p1.a;
import p1.c;

/* JADX INFO: loaded from: classes.dex */
public final class B implements b, d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0059f f2408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ D f2409e;
    public C0059f f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j f2410g = j.f2450e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ D f2411h;

    public B(D d2, C0059f c0059f) {
        this.f2411h = d2;
        this.f2408d = c0059f;
        this.f2409e = d2;
    }

    @Override // E0.b
    public final float C() {
        return this.f2409e.C();
    }

    @Override // E0.b
    public final long G(float f) {
        return this.f2409e.G(f);
    }

    @Override // E0.b
    public final float V(long j2) {
        return this.f2409e.V(j2);
    }

    @Override // E0.b
    public final float W(float f) {
        return f / this.f2409e.c();
    }

    @Override // E0.b
    public final long Z(long j2) {
        return this.f2409e.Z(j2);
    }

    public final Object b(j jVar, a aVar) {
        C0059f c0059f = new C0059f(1, AbstractC0278w.k(aVar));
        c0059f.r();
        this.f2410g = jVar;
        this.f = c0059f;
        return c0059f.p();
    }

    @Override // E0.b
    public final float c() {
        return this.f2409e.c();
    }

    @Override // E0.b
    public final float d(long j2) {
        return this.f2409e.d(j2);
    }

    @Override // E0.b
    public final long d0(float f) {
        return this.f2409e.d0(f);
    }

    @Override // p035n1.d
    public final void e(Object obj) throws IllegalAccessException, InvocationTargetException {
        D d2 = this.f2411h;
        synchronized (d2.f2420w) {
            d2.f2420w.l(this);
        }
        this.f2408d.e(obj);
    }

    public final long f() {
        D d2 = this.f2411h;
        d2.getClass();
        long jZ = d2.Z(p000a.a.L(d2).f3268w.c());
        long j2 = d2.f2423z;
        return p000a.a.c(Math.max(0.0f, f.d(jZ) - ((int) (j2 >> 32))) / 2.0f, Math.max(0.0f, f.b(jZ) - ((int) (j2 & 4294967295L))) / 2.0f);
    }

    @Override // E0.b
    public final long f0(long j2) {
        return this.f2409e.f0(j2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(long j2, C0308w c0308w, c cVar) throws Throwable {
        z zVar;
        Throwable th;
        l0 l0Var;
        C0059f c0059f;
        if (cVar instanceof z) {
            zVar = (z) cVar;
            int i2 = zVar.f2495j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zVar.f2495j = i2 - Integer.MIN_VALUE;
            } else {
                zVar = new z(this, cVar);
            }
        } else {
            zVar = new z(this, cVar);
        }
        Object objG = zVar.f2493h;
        Object obj = o1.a.f4158d;
        int i3 = zVar.f2495j;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l0Var = zVar.f2492g;
            try {
                p000a.a.V(objG);
                l0Var.a(C0124b.f2425d);
                return objG;
            } catch (Throwable th2) {
                th = th2;
                l0Var.a(C0124b.f2425d);
                throw th;
            }
        }
        p000a.a.V(objG);
        if (j2 <= 0 && (c0059f = this.f) != null) {
            c0059f.e(p000a.a.k(new k(j2)));
        }
        l0 l0VarO = AbstractC0077y.o(this.f2411h.k0(), null, 0, new A(j2, this, null), 3);
        try {
            zVar.f2492g = l0VarO;
            zVar.f2495j = 1;
            objG = c0308w.g(this, zVar);
            if (objG == obj) {
                return obj;
            }
            l0Var = l0VarO;
            l0Var.a(C0124b.f2425d);
            return objG;
        } catch (Throwable th3) {
            th = th3;
            l0Var = l0VarO;
            l0Var.a(C0124b.f2425d);
            throw th;
        }
    }

    @Override // E0.b
    public final float j0(float f) {
        return this.f2409e.c() * f;
    }

    @Override // E0.b
    public final int l(float f) {
        return this.f2409e.l(f);
    }

    @Override // p035n1.d
    public final i w() {
        return j.f4096d;
    }
}
