package p030m;

import C.C0006d;
import M.o;
import O.b;
import O.p;
import java.util.concurrent.CancellationException;
import o1.a;
import p025j1.l;
import p027k0.C0229t0;
import p035n1.i;
import v1.c;
import w1.t;

/* JADX INFO: renamed from: m.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0246e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0253l f3809a = new C0253l(Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0254m f3810b = new C0254m(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0255n f3811c = new C0255n(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0256o f3812d = new C0256o(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0253l f3813e = new C0253l(Float.NEGATIVE_INFINITY);
    public static final C0254m f = new C0254m(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0255n f3814g = new C0255n(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0256o f3815h = new C0256o(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    public static C0245d a(float f2) {
        return new C0245d(Float.valueOf(f2), M.f3784a, Float.valueOf(0.01f), 8);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x011f  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public static final Object b(C0252k c0252k, InterfaceC0247f interfaceC0247f, long j2, c cVar, p1.c cVar2) throws Throwable {
        F f2;
        t tVar;
        c cVar3;
        C0252k c0252k2;
        C0250i c0250i;
        C0250i c0250i2;
        I i2;
        C0252k c0252k3 = c0252k;
        InterfaceC0247f interfaceC0247f2 = interfaceC0247f;
        if (cVar2 instanceof F) {
            f2 = (F) cVar2;
            int i3 = f2.f3757l;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                f2.f3757l = i3 - Integer.MIN_VALUE;
            } else {
                f2 = new F(cVar2);
            }
        } else {
            f2 = new F(cVar2);
        }
        F f3 = f2;
        Object obj = f3.f3756k;
        a aVar = a.f4158d;
        int i4 = f3.f3757l;
        if (i4 == 0) {
            p000a.a.V(obj);
            Object objF = interfaceC0247f2.f(0L);
            p pVarG = interfaceC0247f2.g(0L);
            t tVar2 = new t();
            i iVar = f3.f4494e;
            try {
                if (j2 == Long.MIN_VALUE) {
                    w1.i.b(iVar);
                    H h2 = new H(tVar2, objF, interfaceC0247f, pVarG, c0252k, f(iVar), cVar);
                    f3.f3752g = c0252k3;
                    f3.f3753h = interfaceC0247f2;
                    cVar3 = cVar;
                    f3.f3754i = cVar3;
                    f3.f3755j = tVar2;
                    f3.f3757l = 1;
                    if (c(interfaceC0247f2, h2, f3) == aVar) {
                        return aVar;
                    }
                } else {
                    cVar3 = cVar;
                    try {
                        C0250i c0250i3 = new C0250i(objF, interfaceC0247f.i(), pVarG, j2, interfaceC0247f.d(), j2, new G(c0252k3, 1));
                        w1.i.b(iVar);
                        tVar2 = tVar2;
                        e(c0250i3, j2, f(iVar), interfaceC0247f, c0252k, cVar);
                        tVar2.f5165d = c0250i3;
                    } catch (CancellationException e2) {
                        e = e2;
                        tVar2 = tVar2;
                        tVar = tVar2;
                        c0250i = (C0250i) tVar.f5165d;
                        if (c0250i != null) {
                            c0250i.f3826i.setValue(Boolean.FALSE);
                        }
                        c0250i2 = (C0250i) tVar.f5165d;
                        if (c0250i2 != null) {
                            c0252k3.f3831i = false;
                        }
                        throw e;
                    }
                }
                c0252k2 = c0252k3;
                tVar = tVar2;
            } catch (CancellationException e3) {
                e = e3;
            }
        } else {
            if (i4 != 1 && i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tVar = f3.f3755j;
            c cVar4 = f3.f3754i;
            InterfaceC0247f interfaceC0247f3 = f3.f3753h;
            c0252k2 = f3.f3752g;
            try {
                p000a.a.V(obj);
                cVar3 = cVar4;
                interfaceC0247f2 = interfaceC0247f3;
            } catch (CancellationException e4) {
                e = e4;
                c0252k3 = c0252k2;
                c0250i = (C0250i) tVar.f5165d;
                if (c0250i != null) {
                    c0250i.f3826i.setValue(Boolean.FALSE);
                }
                c0250i2 = (C0250i) tVar.f5165d;
                if (c0250i2 != null && c0250i2.f3824g == c0252k3.f3829g) {
                    c0252k3.f3831i = false;
                }
                throw e;
            }
        }
        do {
            Object obj2 = tVar.f5165d;
            w1.i.b(obj2);
            if (!((Boolean) ((C0250i) obj2).f3826i.getValue()).booleanValue()) {
                return l.f3281a;
            }
            i iVar2 = f3.f4494e;
            w1.i.b(iVar2);
            i2 = new I(tVar, f(iVar2), interfaceC0247f2, c0252k2, cVar3);
            f3.f3752g = c0252k2;
            f3.f3753h = interfaceC0247f2;
            f3.f3754i = cVar3;
            f3.f3755j = tVar;
            f3.f3757l = 2;
        } while (c(interfaceC0247f2, i2, f3) != aVar);
        return aVar;
    }

    public static final Object c(InterfaceC0247f interfaceC0247f, c cVar, F f2) {
        boolean zC = interfaceC0247f.c();
        i iVar = f2.f4494e;
        if (!zC) {
            o oVar = new o(1, cVar);
            w1.i.b(iVar);
            return C0006d.A(iVar).p(oVar, f2);
        }
        w1.i.b(iVar);
        if (iVar.k(C0229t0.f3599d) != null) {
            throw new ClassCastException();
        }
        w1.i.b(iVar);
        return C0006d.A(iVar).p(cVar, f2);
    }

    public static final p d(p pVar) {
        p pVarC = pVar.c();
        int iB = pVarC.b();
        for (int i2 = 0; i2 < iB; i2++) {
            pVarC.e(pVar.a(i2), i2);
        }
        return pVarC;
    }

    public static final void e(C0250i c0250i, long j2, float f2, InterfaceC0247f interfaceC0247f, C0252k c0252k, c cVar) {
        long jH = f2 == 0.0f ? interfaceC0247f.h() : (long) ((j2 - c0250i.f3821c) / f2);
        c0250i.f3824g = j2;
        c0250i.f3823e.setValue(interfaceC0247f.f(jH));
        c0250i.f = interfaceC0247f.g(jH);
        if (interfaceC0247f.e(jH)) {
            c0250i.f3825h = c0250i.f3824g;
            c0250i.f3826i.setValue(Boolean.FALSE);
        }
        i(c0250i, c0252k);
        cVar.j(c0250i);
    }

    public static final float f(i iVar) {
        p pVar = (p) iVar.k(b.f1534q);
        float fD = pVar != null ? pVar.d() : 1.0f;
        if (fD >= 0.0f) {
            return fD;
        }
        throw new IllegalStateException("negative scale factor");
    }

    public static E g() {
        return new E(1.0f, 1500.0f, null);
    }

    public static K h(int i2, u uVar) {
        return new K(i2, 0, uVar);
    }

    public static final void i(C0250i c0250i, C0252k c0252k) {
        c0252k.f3828e.setValue(c0250i.f3823e.getValue());
        p pVar = c0252k.f;
        p pVar2 = c0250i.f;
        int iB = pVar.b();
        for (int i2 = 0; i2 < iB; i2++) {
            pVar.e(pVar2.a(i2), i2);
        }
        c0252k.f3830h = c0250i.f3825h;
        c0252k.f3829g = c0250i.f3824g;
        c0252k.f3831i = ((Boolean) c0250i.f3826i.getValue()).booleanValue();
    }
}
