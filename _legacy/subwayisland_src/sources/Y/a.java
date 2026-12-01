package Y;

import A0.i;
import A0.o;
import F1.AbstractC0077y;
import F1.InterfaceC0075w;
import T.t;
import V.q;
import java.util.ArrayList;
import p010d0.s;
import p024j0.B;
import p024j0.C0179n;
import p024j0.C0190z;
import p027k0.C0234w;
import p028k1.l;
import p030m.AbstractC0246e;
import p030m.C0245d;
import p030m.K;
import p030m.v;
import p040q.h;
import p056y.C;
import p056y.u;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1943c = AbstractC0246e.a(0.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1944d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f1945e;

    /* JADX WARN: Multi-variable type inference failed */
    public a(v1.a aVar, boolean z2) {
        this.f1941a = z2;
        this.f1942b = (j) aVar;
    }

    public void a(B b2, float f, long j2) {
        float fFloatValue = ((Number) ((C0245d) this.f1943c).c()).floatValue();
        if (fFloatValue > 0.0f) {
            long jB = q.b(fFloatValue, j2);
            if (!this.f1941a) {
                b2.S(jB, f, (124 & 4) != 0 ? b2.O() : 0L, 1.0f, X.f.f1934b, null, 3);
                return;
            }
            X.b bVar = b2.f3029d;
            float fD = U.f.d(bVar.a());
            float fB = U.f.b(bVar.a());
            o oVar = bVar.f1931e;
            long jI = oVar.i();
            oVar.f().i();
            try {
                ((o) ((i) oVar.f40a).f33e).f().n(0.0f, 0.0f, fD, fB, 1);
                b2.S(jB, f, (124 & 4) != 0 ? b2.O() : 0L, 1.0f, X.f.f1934b, null, 3);
            } finally {
                oVar.f().a();
                oVar.r(jI);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r6v4, types: [v1.a, w1.j] */
    public void b(h hVar, InterfaceC0075w interfaceC0075w) {
        float f;
        boolean z2 = hVar instanceof p040q.f;
        ArrayList arrayList = (ArrayList) this.f1944d;
        if (z2) {
            arrayList.add(hVar);
        } else if (hVar instanceof p040q.g) {
            arrayList.remove(((p040q.g) hVar).f4502a);
        } else if (hVar instanceof p040q.d) {
            arrayList.add(hVar);
        } else if (hVar instanceof p040q.e) {
            arrayList.remove(((p040q.e) hVar).f4501a);
        } else if (hVar instanceof p040q.b) {
            arrayList.add(hVar);
        } else if (hVar instanceof p040q.c) {
            arrayList.remove(((p040q.c) hVar).f4500a);
        } else if (!(hVar instanceof p040q.a)) {
            return;
        } else {
            arrayList.remove(((p040q.a) hVar).f4499a);
        }
        h hVar2 = (h) l.m0(arrayList);
        if (w1.i.a((h) this.f1945e, hVar2)) {
            return;
        }
        if (hVar2 != null) {
            p056y.h hVar3 = (p056y.h) ((j) this.f1942b).d();
            if (z2) {
                f = hVar3.f5429c;
            } else if (hVar instanceof p040q.d) {
                f = hVar3.f5428b;
            } else {
                f = hVar instanceof p040q.b ? hVar3.f5427a : 0.0f;
            }
            K k2 = u.f5468a;
            boolean z3 = hVar2 instanceof p040q.f;
            K k3 = u.f5468a;
            if (!z3 && ((hVar2 instanceof p040q.d) || (hVar2 instanceof p040q.b))) {
                k3 = new K(45, v.f3857b, 2);
            }
            AbstractC0077y.o(interfaceC0075w, null, 0, new p056y.B(this, f, k3, null), 3);
        } else {
            h hVar4 = (h) this.f1945e;
            K k4 = u.f5468a;
            boolean z4 = hVar4 instanceof p040q.f;
            K k5 = u.f5468a;
            if (!z4 && !(hVar4 instanceof p040q.d) && (hVar4 instanceof p040q.b)) {
                k5 = new K(150, v.f3857b, 2);
            }
            AbstractC0077y.o(interfaceC0075w, null, 0, new C(this, k5, null), 3);
        }
        this.f1945e = hVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int c(I1.i iVar, C0234w c0234w, boolean z2) {
        int i2;
        Object[] objArr;
        o oVar;
        int i3;
        C0179n c0179n = (C0179n) this.f1945e;
        if (this.f1941a) {
            return 0;
        }
        try {
            this.f1941a = true;
            t tVarX = ((i) this.f1944d).x(iVar, c0234w);
            p023j.o oVar2 = (p023j.o) tVarX.f1671b;
            int iC = oVar2.c();
            while (true) {
                if (i2 >= iC) {
                    objArr = true;
                    break;
                }
                s sVar = (s) oVar2.d(i2);
                i2 = (sVar.f2463d || sVar.f2466h) ? 0 : i2 + 1;
                objArr = false;
                break;
            }
            int iC2 = oVar2.c();
            int i4 = 0;
            while (true) {
                oVar = (o) this.f1943c;
                if (i4 >= iC2) {
                    break;
                }
                s sVar2 = (s) oVar2.d(i4);
                if (objArr != false || p010d0.q.a(sVar2)) {
                    ((C0190z) this.f1942b).u(sVar2.f2462c, (C0179n) this.f1945e, p010d0.q.e(sVar2.f2467i, 1), true);
                    if (!c0179n.isEmpty()) {
                        oVar.a(sVar2.f2460a, c0179n, p010d0.q.a(sVar2));
                        c0179n.clear();
                    }
                }
                i4++;
            }
            ((p010d0.h) oVar.f41b).d();
            boolean zC = oVar.c(tVarX, z2);
            if (!tVarX.f1670a) {
                int iC3 = oVar2.c();
                for (int i5 = 0; i5 < iC3; i5++) {
                    s sVar3 = (s) oVar2.d(i5);
                    if (!U.c.b(p010d0.q.h(sVar3, true), 0L) && sVar3.b()) {
                        i3 = 2;
                        int i6 = (zC ? 1 : 0) | i3;
                        this.f1941a = false;
                        return i6;
                    }
                }
            }
            i3 = 0;
            int i7 = (zC ? 1 : 0) | i3;
            this.f1941a = false;
            return i7;
        } catch (Throwable th) {
            this.f1941a = false;
            throw th;
        }
    }

    public void d() {
        if (this.f1941a) {
            return;
        }
        p023j.o oVar = (p023j.o) ((i) this.f1944d).f33e;
        int i2 = oVar.f2974g;
        Object[] objArr = oVar.f;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            objArr[i4] = null;
        }
        oVar.f2974g = 0;
        oVar.f2972d = false;
        o oVar2 = (o) this.f1943c;
        E.d dVar = ((p010d0.h) oVar2.f41b).f2444a;
        int i5 = dVar.f;
        if (i5 > 0) {
            Object[] objArr2 = dVar.f706d;
            do {
                ((p010d0.g) objArr2[i3]).f();
                i3++;
            } while (i3 < i5);
        }
        ((p010d0.h) oVar2.f41b).f2444a.g();
    }
}
