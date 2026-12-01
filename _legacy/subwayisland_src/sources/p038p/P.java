package p038p;

import E0.b;
import N1.d;
import o1.a;
import p025j1.l;
import p1.c;

/* JADX INFO: loaded from: classes.dex */
public final class P implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f4243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4244e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f4245g = new d(false);

    public P(b bVar) {
        this.f4243d = bVar;
    }

    @Override // E0.b
    public final float C() {
        return this.f4243d.C();
    }

    @Override // E0.b
    public final long G(float f) {
        return this.f4243d.G(f);
    }

    @Override // E0.b
    public final float V(long j2) {
        return this.f4243d.V(j2);
    }

    @Override // E0.b
    public final float W(float f) {
        return this.f4243d.W(f);
    }

    @Override // E0.b
    public final long Z(long j2) {
        return this.f4243d.Z(j2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(c cVar) throws Throwable {
        N n2;
        if (cVar instanceof N) {
            n2 = (N) cVar;
            int i2 = n2.f4238j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                n2.f4238j = i2 - Integer.MIN_VALUE;
            } else {
                n2 = new N(this, cVar);
            }
        } else {
            n2 = new N(this, cVar);
        }
        Object obj = n2.f4236h;
        a aVar = a.f4158d;
        int i3 = n2.f4238j;
        if (i3 == 0) {
            p000a.a.V(obj);
            n2.f4235g = this;
            n2.f4238j = 1;
            if (this.f4245g.c(null, n2) == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = n2.f4235g;
            p000a.a.V(obj);
        }
        this.f4244e = false;
        this.f = false;
        return l.f3281a;
    }

    @Override // E0.b
    public final float c() {
        return this.f4243d.c();
    }

    @Override // E0.b
    public final float d(long j2) {
        return this.f4243d.d(j2);
    }

    @Override // E0.b
    public final long d0(float f) {
        return this.f4243d.d0(f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(c cVar) throws Throwable {
        O o2;
        if (cVar instanceof O) {
            o2 = (O) cVar;
            int i2 = o2.f4242j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                o2.f4242j = i2 - Integer.MIN_VALUE;
            } else {
                o2 = new O(this, cVar);
            }
        } else {
            o2 = new O(this, cVar);
        }
        Object obj = o2.f4240h;
        a aVar = a.f4158d;
        int i3 = o2.f4242j;
        if (i3 == 0) {
            p000a.a.V(obj);
            if (!this.f4244e && !this.f) {
                o2.f4239g = this;
                o2.f4242j = 1;
                if (this.f4245g.c(null, o2) == aVar) {
                    return aVar;
                }
            }
            return Boolean.valueOf(this.f4244e);
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = o2.f4239g;
        p000a.a.V(obj);
        this.f4245g.d(null);
        return Boolean.valueOf(this.f4244e);
    }

    @Override // E0.b
    public final long f0(long j2) {
        return this.f4243d.f0(j2);
    }

    @Override // E0.b
    public final float j0(float f) {
        return this.f4243d.j0(f);
    }

    @Override // E0.b
    public final int l(float f) {
        return this.f4243d.l(f);
    }
}
