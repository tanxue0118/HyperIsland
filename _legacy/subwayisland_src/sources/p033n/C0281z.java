package p033n;

import C.C0034r0;
import F1.AbstractC0077y;
import T.c;
import T.r;
import android.view.KeyEvent;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p004b0.d;
import p010d0.D;
import p010d0.j;
import p010d0.q;
import p010d0.y;
import p024j0.AbstractC0174i;
import p024j0.InterfaceC0173h;
import p024j0.i0;
import p024j0.k0;
import p024j0.n0;
import p025j1.l;
import p028k1.w;
import p040q.f;
import p040q.i;
import p040q.k;
import p041q0.e;
import p041q0.g;
import p041q0.h;
import p041q0.o;
import v1.a;

/* JADX INFO: renamed from: n.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0281z extends AbstractC0174i implements i0, d, c, k0, n0 {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final e0 f4069J = new e0(3);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public D f4070A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public InterfaceC0173h f4071B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public k f4072C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public f f4073D;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public i f4076G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f4077H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final e0 f4078I;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public i f4079s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public W f4080t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f4081u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public e f4082v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f4083w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public a f4084x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final L f4086z;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final H f4085y = new H();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final LinkedHashMap f4074E = new LinkedHashMap();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public long f4075F = 0;

    public C0281z(i iVar, W w2, boolean z2, String str, e eVar, a aVar) {
        this.f4079s = iVar;
        this.f4080t = w2;
        this.f4081u = str;
        this.f4082v = eVar;
        this.f4083w = z2;
        this.f4084x = aVar;
        this.f4086z = new L(iVar);
        i iVar2 = this.f4079s;
        this.f4076G = iVar2;
        this.f4077H = iVar2 == null && this.f4080t != null;
        this.f4078I = f4069J;
    }

    public final void A0() {
        W w2;
        if (this.f4071B == null && (w2 = this.f4080t) != null) {
            if (this.f4079s == null) {
                this.f4079s = new i();
            }
            this.f4086z.y0(this.f4079s);
            i iVar = this.f4079s;
            w1.i.b(iVar);
            InterfaceC0173h interfaceC0173hB = w2.b(iVar);
            v0(interfaceC0173hB);
            this.f4071B = interfaceC0173hB;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0079  */
    public final void B0(i iVar, W w2, boolean z2, String str, e eVar, a aVar) {
        boolean z3;
        boolean z4;
        InterfaceC0173h interfaceC0173h;
        boolean z5 = false;
        if (w1.i.a(this.f4076G, iVar)) {
            z3 = false;
        } else {
            z0();
            this.f4076G = iVar;
            this.f4079s = iVar;
            z3 = true;
        }
        if (!w1.i.a(this.f4080t, w2)) {
            this.f4080t = w2;
            z3 = true;
        }
        boolean z6 = this.f4083w;
        L l2 = this.f4086z;
        if (z6 != z2) {
            InterfaceC0173h interfaceC0173h2 = this.f4085y;
            if (z2) {
                v0(interfaceC0173h2);
                v0(l2);
            } else {
                w0(interfaceC0173h2);
                w0(l2);
                z0();
            }
            p004b0.c.H(this);
            this.f4083w = z2;
        }
        if (!w1.i.a(this.f4081u, str)) {
            this.f4081u = str;
            p004b0.c.H(this);
        }
        if (!w1.i.a(this.f4082v, eVar)) {
            this.f4082v = eVar;
            p004b0.c.H(this);
        }
        this.f4084x = aVar;
        boolean z7 = this.f4077H;
        i iVar2 = this.f4076G;
        if (z7 != (iVar2 == null && this.f4080t != null)) {
            if (iVar2 == null && this.f4080t != null) {
                z5 = true;
            }
            this.f4077H = z5;
            z4 = (z5 || this.f4071B != null) ? z3 : true;
        }
        if (z4 && ((interfaceC0173h = this.f4071B) != null || !this.f4077H)) {
            if (interfaceC0173h != null) {
                w0(interfaceC0173h);
            }
            this.f4071B = null;
            A0();
        }
        l2.y0(this.f4079s);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0073  */
    /* JADX WARN: Code duplicated, block: B:21:0x007f  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // p004b0.d
    public final boolean F(KeyEvent keyEvent) {
        int iC;
        k kVar;
        int iC2;
        A0();
        boolean z2 = this.f4083w;
        LinkedHashMap linkedHashMap = this.f4074E;
        if (z2) {
            int i2 = A.f3876b;
            if (p004b0.c.A(p004b0.c.E(keyEvent), 2) && ((iC2 = (int) (w.c(keyEvent.getKeyCode()) >> 32)) == 23 || iC2 == 66 || iC2 == 160)) {
                if (linkedHashMap.containsKey(new p004b0.a(w.c(keyEvent.getKeyCode())))) {
                    return false;
                }
                k kVar2 = new k(this.f4075F);
                linkedHashMap.put(new p004b0.a(w.c(keyEvent.getKeyCode())), kVar2);
                if (this.f4079s != null) {
                    AbstractC0077y.o(k0(), null, 0, new C0261e(this, kVar2, null), 3);
                }
            } else {
                if (this.f4083w) {
                    return false;
                }
                int i3 = A.f3876b;
                if (p004b0.c.A(p004b0.c.E(keyEvent), 1)) {
                    return false;
                }
                iC = (int) (w.c(keyEvent.getKeyCode()) >> 32);
                if (iC == 23 && iC != 66 && iC != 160) {
                    return false;
                }
                kVar = (k) linkedHashMap.remove(new p004b0.a(w.c(keyEvent.getKeyCode())));
                if (kVar != null && this.f4079s != null) {
                    AbstractC0077y.o(k0(), null, 0, new C0262f(this, kVar, null), 3);
                }
                this.f4084x.d();
            }
        } else {
            if (this.f4083w) {
                return false;
            }
            int i4 = A.f3876b;
            if (p004b0.c.A(p004b0.c.E(keyEvent), 1)) {
                return false;
            }
            iC = (int) (w.c(keyEvent.getKeyCode()) >> 32);
            if (iC == 23) {
            }
            kVar = (k) linkedHashMap.remove(new p004b0.a(w.c(keyEvent.getKeyCode())));
            if (kVar != null) {
                AbstractC0077y.o(k0(), null, 0, new C0262f(this, kVar, null), 3);
            }
            this.f4084x.d();
        }
        return true;
    }

    @Override // T.c
    public final void H(r rVar) {
        if (rVar.a()) {
            A0();
        }
        if (this.f4083w) {
            this.f4086z.H(rVar);
        }
    }

    @Override // p024j0.i0
    public final void J(p010d0.i iVar, j jVar, long j2) {
        long j3 = ((j2 >> 33) << 32) | (((j2 << 32) >> 33) & 4294967295L);
        this.f4075F = p000a.a.b((int) (j3 >> 32), (int) (j3 & 4294967295L));
        A0();
        if (this.f4083w && jVar == j.f2450e) {
            int i2 = iVar.f2448d;
            if (q.d(i2, 4)) {
                AbstractC0077y.o(k0(), null, 0, new C0263g(this, null), 3);
            } else if (q.d(i2, 5)) {
                AbstractC0077y.o(k0(), null, 0, new C0264h(this, null), 3);
            }
        }
        if (this.f4070A == null) {
            C0265i c0265i = new C0265i(this, null);
            p010d0.i iVar2 = y.f2491a;
            D d2 = new D(null, null, null, c0265i);
            v0(d2);
            this.f4070A = d2;
        }
        D d3 = this.f4070A;
        if (d3 != null) {
            d3.J(iVar, jVar, j2);
        }
    }

    @Override // p024j0.n0
    public final Object M() {
        return this.f4078I;
    }

    @Override // p024j0.k0
    public final void U(h hVar) {
        e eVar = this.f4082v;
        if (eVar != null) {
            p041q0.q.c(hVar, eVar.f4514a);
        }
        String str = this.f4081u;
        C0034r0 c0034r0 = new C0034r0(15, this);
        C1.c[] cVarArr = p041q0.q.f4596a;
        hVar.c(g.f4519b, new p041q0.a(str, c0034r0));
        if (this.f4083w) {
            this.f4086z.U(hVar);
        } else {
            hVar.c(o.f4577i, l.f3281a);
        }
        y0(hVar);
    }

    @Override // O.n
    public final boolean l0() {
        return false;
    }

    @Override // p024j0.i0
    public final void n() {
        f fVar;
        i iVar = this.f4079s;
        if (iVar != null && (fVar = this.f4073D) != null) {
            iVar.b(new p040q.g(fVar));
        }
        this.f4073D = null;
        D d2 = this.f4070A;
        if (d2 != null) {
            d2.n();
        }
    }

    @Override // O.n
    public final void o0() {
        if (!this.f4077H) {
            A0();
        }
        if (this.f4083w) {
            v0(this.f4085y);
            v0(this.f4086z);
        }
    }

    @Override // p004b0.d
    public final boolean p(KeyEvent keyEvent) {
        return false;
    }

    @Override // O.n
    public final void p0() {
        z0();
        if (this.f4076G == null) {
            this.f4079s = null;
        }
        InterfaceC0173h interfaceC0173h = this.f4071B;
        if (interfaceC0173h != null) {
            w0(interfaceC0173h);
        }
        this.f4071B = null;
    }

    @Override // p024j0.k0
    public final boolean w() {
        return true;
    }

    public void y0(h hVar) {
    }

    public final void z0() {
        i iVar = this.f4079s;
        LinkedHashMap linkedHashMap = this.f4074E;
        if (iVar != null) {
            k kVar = this.f4072C;
            if (kVar != null) {
                iVar.b(new p040q.j(kVar));
            }
            f fVar = this.f4073D;
            if (fVar != null) {
                iVar.b(new p040q.g(fVar));
            }
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                iVar.b(new p040q.j((k) it.next()));
            }
        }
        this.f4072C = null;
        this.f4073D = null;
        linkedHashMap.clear();
    }
}
