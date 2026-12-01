package p038p;

import C.C0;
import C.G;
import F1.AbstractC0077y;
import H1.b;
import I1.i;
import T.m;
import T.s;
import android.view.KeyEvent;
import androidx.compose.foundation.gestures.a;
import p004b0.d;
import p007c0.g;
import p010d0.D;
import p010d0.j;
import p010d0.q;
import p010d0.y;
import p024j0.AbstractC0174i;
import p024j0.InterfaceC0172g;
import p024j0.Z;
import p024j0.k0;
import p025j1.l;
import p028k1.w;
import p033n.O;
import p033n.h0;
import p041q0.h;
import p044s.f;
import p1.c;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends AbstractC0174i implements Z, m, d, k0, p024j0.i0, InterfaceC0172g {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public h0 f4305A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public i f4306B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final p007c0.d f4307C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final S f4308D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final i f4309E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final q0 f4310F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final Z f4311G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final C0297k f4312H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public C0282a f4313I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public C0 f4314J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public h0 f4315K;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public M f4316s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C0290e f4317t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4318u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public p040q.i f4319v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public b f4320w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public p040q.b f4321x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f4322y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public D f4323z;

    public i0(i iVar, h0 h0Var, InterfaceC0288d interfaceC0288d, M m2, j0 j0Var, p040q.i iVar2, boolean z2, boolean z3) {
        C0290e c0290e = C0290e.f4280g;
        this.f4316s = m2;
        this.f4317t = c0290e;
        this.f4318u = z2;
        this.f4319v = iVar2;
        this.f4305A = h0Var;
        this.f4306B = iVar;
        p007c0.d dVar = new p007c0.d();
        this.f4307C = dVar;
        S s2 = new S();
        s2.f4247q = z2;
        v0(s2);
        this.f4308D = s2;
        i iVar3 = new i(new A0.i(20, new A0.i(a.f2090c)));
        this.f4309E = iVar3;
        h0 h0Var2 = this.f4305A;
        i iVar4 = this.f4306B;
        q0 q0Var = new q0(j0Var, h0Var2, iVar4 == null ? iVar3 : iVar4, m2, z3, dVar);
        this.f4310F = q0Var;
        Z z4 = new Z(q0Var, z2);
        this.f4311G = z4;
        C0297k c0297k = new C0297k(m2, q0Var, z3, interfaceC0288d);
        v0(c0297k);
        this.f4312H = c0297k;
        v0(new g(z4, dVar));
        v0(new s());
        f fVar = new f();
        fVar.f4696q = c0297k;
        v0(fVar);
        G g2 = new G(26, this);
        O o2 = new O();
        o2.f3915q = g2;
        v0(o2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object A0(i0 i0Var, C0304s c0304s, c cVar) throws Throwable {
        H h2;
        i0Var.getClass();
        if (cVar instanceof H) {
            h2 = (H) cVar;
            int i2 = h2.f4216k;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                h2.f4216k = i2 - Integer.MIN_VALUE;
            } else {
                h2 = new H(i0Var, cVar);
            }
        } else {
            h2 = new H(i0Var, cVar);
        }
        Object obj = h2.f4214i;
        o1.a aVar = o1.a.f4158d;
        int i3 = h2.f4216k;
        if (i3 == 0) {
            p000a.a.V(obj);
            p040q.b bVar = i0Var.f4321x;
            if (bVar != null) {
                p040q.i iVar = i0Var.f4319v;
                if (iVar != null) {
                    p040q.c cVar2 = new p040q.c(bVar);
                    h2.f4212g = i0Var;
                    h2.f4213h = c0304s;
                    h2.f4216k = 1;
                    if (iVar.a(cVar2, h2) == aVar) {
                        return aVar;
                    }
                }
            }
            AbstractC0077y.o(i0Var.f4307C.c(), null, 0, new C0285b0(i0Var, c0304s.f4389a, null), 3);
            return l.f3281a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c0304s = h2.f4213h;
        i0Var = h2.f4212g;
        p000a.a.V(obj);
        i0Var.f4321x = null;
        AbstractC0077y.o(i0Var.f4307C.c(), null, 0, new C0285b0(i0Var, c0304s.f4389a, null), 3);
        return l.f3281a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object y0(i0 i0Var, c cVar) throws Throwable {
        F f;
        i0Var.getClass();
        if (cVar instanceof F) {
            f = (F) cVar;
            int i2 = f.f4205j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                f.f4205j = i2 - Integer.MIN_VALUE;
            } else {
                f = new F(i0Var, cVar);
            }
        } else {
            f = new F(i0Var, cVar);
        }
        Object obj = f.f4203h;
        o1.a aVar = o1.a.f4158d;
        int i3 = f.f4205j;
        if (i3 == 0) {
            p000a.a.V(obj);
            p040q.b bVar = i0Var.f4321x;
            if (bVar != null) {
                p040q.i iVar = i0Var.f4319v;
                if (iVar != null) {
                    p040q.a aVar2 = new p040q.a(bVar);
                    f.f4202g = i0Var;
                    f.f4205j = 1;
                    if (iVar.a(aVar2, f) == aVar) {
                        return aVar;
                    }
                }
            }
            AbstractC0077y.o(i0Var.f4307C.c(), null, 0, new C0285b0(i0Var, 0L, null), 3);
            return l.f3281a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i0Var = f.f4202g;
        p000a.a.V(obj);
        i0Var.f4321x = null;
        AbstractC0077y.o(i0Var.f4307C.c(), null, 0, new C0285b0(i0Var, 0L, null), 3);
        return l.f3281a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object z0(i0 i0Var, r rVar, c cVar) throws Throwable {
        G g2;
        p040q.i iVar;
        p040q.b bVar;
        i0 i0Var2;
        p040q.b bVar2;
        i0Var.getClass();
        if (cVar instanceof G) {
            g2 = (G) cVar;
            int i2 = g2.f4211l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                g2.f4211l = i2 - Integer.MIN_VALUE;
            } else {
                g2 = new G(i0Var, cVar);
            }
        } else {
            g2 = new G(i0Var, cVar);
        }
        Object obj = g2.f4209j;
        o1.a aVar = o1.a.f4158d;
        int i3 = g2.f4211l;
        if (i3 != 0) {
            if (i3 == 1) {
                rVar = g2.f4207h;
                i0Var = g2.f4206g;
                p000a.a.V(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar2 = g2.f4208i;
                rVar = g2.f4207h;
                i0Var2 = g2.f4206g;
                p000a.a.V(obj);
            }
            bVar = bVar2;
            i0Var = i0Var2;
            i0Var.f4321x = bVar;
            long j2 = rVar.f4388a;
            return l.f3281a;
        }
        p000a.a.V(obj);
        p040q.b bVar3 = i0Var.f4321x;
        if (bVar3 != null && (iVar = i0Var.f4319v) != null) {
            p040q.a aVar2 = new p040q.a(bVar3);
            g2.f4206g = i0Var;
            g2.f4207h = rVar;
            g2.f4211l = 1;
            if (iVar.a(aVar2, g2) == aVar) {
                return aVar;
            }
        }
        bVar = new p040q.b();
        p040q.i iVar2 = i0Var.f4319v;
        if (iVar2 != null) {
            g2.f4206g = i0Var;
            g2.f4207h = rVar;
            g2.f4208i = bVar;
            g2.f4211l = 2;
            if (iVar2.a(bVar, g2) == aVar) {
                return aVar;
            }
            i0Var2 = i0Var;
            bVar2 = bVar;
            bVar = bVar2;
            i0Var = i0Var2;
        }
        i0Var.f4321x = bVar;
        long j3 = rVar.f4388a;
        return l.f3281a;
    }

    public final void B0() {
        p040q.b bVar = this.f4321x;
        if (bVar != null) {
            p040q.i iVar = this.f4319v;
            if (iVar != null) {
                iVar.b(new p040q.a(bVar));
            }
            this.f4321x = null;
        }
    }

    @Override // p004b0.d
    public final boolean F(KeyEvent keyEvent) {
        long jB;
        if (!this.f4318u) {
            return false;
        }
        if ((!p004b0.a.a(w.c(keyEvent.getKeyCode()), p004b0.a.f2343l) && !p004b0.a.a(w.c(keyEvent.getKeyCode()), p004b0.a.f2342k)) || !p004b0.c.A(p004b0.c.E(keyEvent), 2) || keyEvent.isCtrlPressed()) {
            return false;
        }
        boolean z2 = this.f4310F.f4382d == M.f4233d;
        C0297k c0297k = this.f4312H;
        if (z2) {
            int i2 = (int) (c0297k.f4337y & 4294967295L);
            jB = p000a.a.b(0.0f, p004b0.a.a(w.c(keyEvent.getKeyCode()), p004b0.a.f2342k) ? i2 : -i2);
        } else {
            int i3 = (int) (c0297k.f4337y >> 32);
            jB = p000a.a.b(p004b0.a.a(w.c(keyEvent.getKeyCode()), p004b0.a.f2342k) ? i3 : -i3, 0.0f);
        }
        AbstractC0077y.o(k0(), null, 0, new C0289d0(this, jB, null), 3);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object, java.util.List] */
    @Override // p024j0.i0
    public final void J(p010d0.i iVar, j jVar, long j2) {
        long j3;
        ?? r2 = iVar.f2445a;
        int size = r2.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((Boolean) this.f4317t.j((p010d0.s) r2.get(i2))).booleanValue()) {
                if (this.f4318u && this.f4323z == null) {
                    E e2 = new E(this, null);
                    p010d0.i iVar2 = y.f2491a;
                    D d2 = new D(null, null, null, e2);
                    v0(d2);
                    this.f4323z = d2;
                }
                D d3 = this.f4323z;
                if (d3 == null) {
                    break;
                }
                d3.J(iVar, jVar, j2);
                break;
            }
        }
        if (jVar == j.f2450e && q.d(iVar.f2448d, 6)) {
            ?? r10 = iVar.f2445a;
            int size2 = r10.size();
            for (int i3 = 0; i3 < size2; i3++) {
                if (((p010d0.s) r10.get(i3)).b()) {
                    return;
                }
            }
            w1.i.b(this.f4313I);
            E0.b bVar = p000a.a.L(this).f3266u;
            U.c cVar = new U.c(0L);
            int size3 = r10.size();
            int i4 = 0;
            while (true) {
                j3 = cVar.f1681a;
                if (i4 >= size3) {
                    break;
                }
                cVar = new U.c(U.c.h(j3, ((p010d0.s) r10.get(i4)).f2468j));
                i4++;
            }
            AbstractC0077y.o(k0(), null, 0, new f0(this, U.c.i(-bVar.j0(64), j3), null), 3);
            int size4 = r10.size();
            for (int i5 = 0; i5 < size4; i5++) {
                ((p010d0.s) r10.get(i5)).a();
            }
        }
    }

    @Override // p024j0.k0
    public final void U(h hVar) {
        if (this.f4318u && (this.f4314J == null || this.f4315K == null)) {
            this.f4314J = new C0(8, this);
            this.f4315K = new h0(this, null);
        }
        C0 c2 = this.f4314J;
        if (c2 != null) {
            C1.c[] cVarArr = p041q0.q.f4596a;
            hVar.c(p041q0.g.f4521d, new p041q0.a(null, c2));
        }
        h0 h0Var = this.f4315K;
        if (h0Var != null) {
            C1.c[] cVarArr2 = p041q0.q.f4596a;
            hVar.c(p041q0.g.f4522e, h0Var);
        }
    }

    @Override // p024j0.Z
    public final void X() {
        p000a.a.D(this, new D(this, 2));
    }

    @Override // T.m
    public final void k(T.j jVar) {
        jVar.c(false);
    }

    @Override // O.n
    public final boolean l0() {
        return false;
    }

    @Override // p024j0.i0
    public final void n() {
        D d2 = this.f4323z;
        if (d2 != null) {
            d2.n();
        }
    }

    @Override // O.n
    public final void o0() {
        p000a.a.D(this, new D(this, 2));
        this.f4313I = C0282a.f4263a;
    }

    @Override // p004b0.d
    public final boolean p(KeyEvent keyEvent) {
        return false;
    }

    @Override // O.n
    public final void p0() {
        this.f4322y = false;
        B0();
    }
}
