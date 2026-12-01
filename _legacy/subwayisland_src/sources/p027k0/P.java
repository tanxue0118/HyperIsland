package p027k0;

import C.C0005c0;
import E0.j;
import F1.C0068o;
import H0.k;
import M.q;
import O.n;
import U.b;
import U.d;
import U.e;
import U.f;
import V.A;
import V.AbstractC0106m;
import V.B;
import V.C0101h;
import V.D;
import V.z;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Binder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p000a.a;
import p023j.s;
import p024j0.C0190z;
import p024j0.InterfaceC0173h;
import p024j0.X;
import p025j1.c;
import p028k1.w;
import p033n.AbstractC0274s;
import p041q0.g;
import p041q0.h;
import p041q0.l;
import p041q0.m;
import p041q0.o;
import p041q0.r;
import p045s0.C;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class P implements H0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class[] f3393a = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f3394b = new d(0.0f, 0.0f, 10.0f, 10.0f);

    public static final boolean e(l lVar) {
        return !lVar.i().f4542d.containsKey(o.f4577i);
    }

    public static final boolean f(l lVar) {
        return lVar.f4549c.f3267v == j.f733e;
    }

    public static final boolean g(Object obj) {
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (qVar.d() != C0005c0.f && qVar.d() != C0005c0.f448i && qVar.d() != C0005c0.f446g) {
                return false;
            }
            Object value = qVar.getValue();
            if (value == null) {
                return true;
            }
            return g(value);
        }
        if ((obj instanceof c) && (obj instanceof Serializable)) {
            return false;
        }
        Class[] clsArr = f3393a;
        for (int i2 = 0; i2 < 7; i2++) {
            if (clsArr[i2].isInstance(obj)) {
                return true;
            }
        }
        return false;
    }

    public static final s h(m mVar) {
        l lVarA = mVar.a();
        s sVar = p023j.j.f2967a;
        s sVar2 = new s();
        C0190z c0190z = lVarA.f4549c;
        if (c0190z.B() && c0190z.A()) {
            d dVarE = lVarA.e();
            i(new Region(Math.round(dVarE.f1683a), Math.round(dVarE.f1684b), Math.round(dVarE.f1685c), Math.round(dVarE.f1686d)), lVarA, sVar2, lVarA, new Region());
        }
        return sVar2;
    }

    public static final void i(Region region, l lVar, s sVar, l lVar2, Region region2) {
        C0190z c0190z;
        InterfaceC0173h interfaceC0173hI;
        boolean zB = lVar2.f4549c.B();
        C0190z c0190z2 = lVar2.f4549c;
        boolean z2 = (zB && c0190z2.A()) ? false : true;
        boolean zIsEmpty = region.isEmpty();
        int i2 = lVar.f4552g;
        int i3 = lVar2.f4552g;
        if (!zIsEmpty || i3 == i2) {
            if (!z2 || lVar2.f4551e) {
                h hVar = lVar2.f4550d;
                boolean z3 = hVar.f4543e;
                InterfaceC0173h interfaceC0173h = lVar2.f4547a;
                if (z3 && (interfaceC0173hI = AbstractC0274s.i(c0190z2)) != null) {
                    interfaceC0173h = interfaceC0173hI;
                }
                n nVar = ((n) interfaceC0173h).f1546d;
                Object obj = hVar.f4542d.get(g.f4519b);
                if (obj == null) {
                    obj = null;
                }
                boolean z4 = obj != null;
                boolean z5 = nVar.f1546d.f1557p;
                d dVar = d.f1682e;
                if (z5) {
                    if (z4) {
                        X xJ = a.J(nVar, 8);
                        if (xJ.C0().f1557p) {
                            p018h0.j jVarA = w.A(xJ);
                            b bVar = xJ.f3162B;
                            if (bVar == null) {
                                bVar = new b();
                                bVar.f1677a = 0.0f;
                                bVar.f1678b = 0.0f;
                                bVar.f1679c = 0.0f;
                                bVar.f1680d = 0.0f;
                                xJ.f3162B = bVar;
                            }
                            long jS0 = xJ.s0(xJ.B0());
                            bVar.f1677a = -f.d(jS0);
                            bVar.f1678b = -f.b(jS0);
                            bVar.f1679c = f.d(jS0) + xJ.P();
                            bVar.f1680d = f.b(jS0) + ((int) (xJ.f & 4294967295L));
                            while (true) {
                                if (xJ == jVarA) {
                                    dVar = new d(bVar.f1677a, bVar.f1678b, bVar.f1679c, bVar.f1680d);
                                    break;
                                }
                                xJ.Q0(bVar, false, true);
                                if (bVar.b()) {
                                    break;
                                }
                                xJ = xJ.f3170q;
                                i.b(xJ);
                            }
                        }
                    } else {
                        X xJ2 = a.J(nVar, 8);
                        dVar = w.A(xJ2).N(xJ2, true);
                    }
                }
                int iRound = Math.round(dVar.f1683a);
                int iRound2 = Math.round(dVar.f1684b);
                int iRound3 = Math.round(dVar.f1685c);
                int iRound4 = Math.round(dVar.f1686d);
                region2.set(iRound, iRound2, iRound3, iRound4);
                if (i3 == i2) {
                    i3 = -1;
                }
                if (!region2.op(region, Region.Op.INTERSECT)) {
                    if (lVar2.f4551e) {
                        l lVarJ = lVar2.j();
                        d dVarE = (lVarJ == null || (c0190z = lVarJ.f4549c) == null || !c0190z.B()) ? f3394b : lVarJ.e();
                        sVar.h(i3, new D0(lVar2, new Rect(Math.round(dVarE.f1683a), Math.round(dVarE.f1684b), Math.round(dVarE.f1685c), Math.round(dVarE.f1686d))));
                        return;
                    } else {
                        if (i3 == -1) {
                            sVar.h(i3, new D0(lVar2, region2.getBounds()));
                            return;
                        }
                        return;
                    }
                }
                sVar.h(i3, new D0(lVar2, region2.getBounds()));
                List listH = l.h(lVar2, true, 4);
                for (int size = listH.size() - 1; -1 < size; size--) {
                    i(region, lVar, sVar, (l) listH.get(size), region2);
                }
                if (l(lVar2)) {
                    region.op(iRound, iRound2, iRound3, iRound4, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static final C j(h hVar) {
        v1.c cVar;
        ArrayList arrayList = new ArrayList();
        Object obj = hVar.f4542d.get(g.f4518a);
        if (obj == null) {
            obj = null;
        }
        p041q0.a aVar = (p041q0.a) obj;
        if (aVar == null || (cVar = (v1.c) aVar.f4508b) == null || !((Boolean) cVar.j(arrayList)).booleanValue()) {
            return null;
        }
        return (C) arrayList.get(0);
    }

    public static final boolean k(float[] fArr, float[] fArr2) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        float f10 = fArr[9];
        float f11 = fArr[10];
        float f12 = fArr[11];
        float f13 = fArr[12];
        float f14 = fArr[13];
        float f15 = fArr[14];
        float f16 = fArr[15];
        float f17 = (f * f6) - (f2 * f5);
        float f18 = (f * f7) - (f3 * f5);
        float f19 = (f * f8) - (f4 * f5);
        float f20 = (f2 * f7) - (f3 * f6);
        float f21 = (f2 * f8) - (f4 * f6);
        float f22 = (f3 * f8) - (f4 * f7);
        float f23 = (f9 * f14) - (f10 * f13);
        float f24 = (f9 * f15) - (f11 * f13);
        float f25 = (f9 * f16) - (f12 * f13);
        float f26 = (f10 * f15) - (f11 * f14);
        float f27 = (f10 * f16) - (f12 * f14);
        float f28 = (f11 * f16) - (f12 * f15);
        float f29 = (f22 * f23) + (((f20 * f25) + ((f19 * f26) + ((f17 * f28) - (f18 * f27)))) - (f21 * f24));
        if (f29 == 0.0f) {
            return false;
        }
        float f30 = 1.0f / f29;
        fArr2[0] = ((f8 * f26) + ((f6 * f28) - (f7 * f27))) * f30;
        fArr2[1] = (((f3 * f27) + ((-f2) * f28)) - (f4 * f26)) * f30;
        fArr2[2] = ((f16 * f20) + ((f14 * f22) - (f15 * f21))) * f30;
        fArr2[3] = (((f11 * f21) + ((-f10) * f22)) - (f12 * f20)) * f30;
        float f31 = -f5;
        fArr2[4] = (((f7 * f25) + (f31 * f28)) - (f8 * f24)) * f30;
        fArr2[5] = ((f4 * f24) + ((f28 * f) - (f3 * f25))) * f30;
        float f32 = -f13;
        fArr2[6] = (((f15 * f19) + (f32 * f22)) - (f16 * f18)) * f30;
        fArr2[7] = ((f12 * f18) + ((f22 * f9) - (f11 * f19))) * f30;
        fArr2[8] = ((f8 * f23) + ((f5 * f27) - (f6 * f25))) * f30;
        fArr2[9] = (((f25 * f2) + ((-f) * f27)) - (f4 * f23)) * f30;
        fArr2[10] = ((f16 * f17) + ((f13 * f21) - (f14 * f19))) * f30;
        fArr2[11] = (((f19 * f10) + ((-f9) * f21)) - (f12 * f17)) * f30;
        fArr2[12] = (((f6 * f24) + (f31 * f26)) - (f7 * f23)) * f30;
        fArr2[13] = ((f3 * f23) + ((f * f26) - (f2 * f24))) * f30;
        fArr2[14] = (((f14 * f18) + (f32 * f20)) - (f15 * f17)) * f30;
        fArr2[15] = ((f11 * f17) + ((f9 * f20) - (f10 * f18))) * f30;
        return true;
    }

    public static final boolean l(l lVar) {
        if (o(lVar)) {
            h hVar = lVar.f4550d;
            if (!hVar.f4543e) {
                Set setKeySet = hVar.f4542d.keySet();
                if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                    Iterator it = setKeySet.iterator();
                    while (it.hasNext()) {
                        if (((r) it.next()).f4599c) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final boolean m(V.C c2, float f, float f2, D d2, D d3) {
        boolean zP;
        if (!(c2 instanceof A)) {
            if (!(c2 instanceof B)) {
                if (c2 instanceof z) {
                    return n(((z) c2).f1787a, f, f2, d2, d3);
                }
                throw new C0068o();
            }
            e eVar = ((B) c2).f1697a;
            float f3 = eVar.f1687a;
            if (f < f3) {
                return false;
            }
            float f4 = eVar.f1689c;
            if (f >= f4) {
                return false;
            }
            float f5 = eVar.f1688b;
            if (f2 < f5) {
                return false;
            }
            float f6 = eVar.f1690d;
            if (f2 >= f6) {
                return false;
            }
            long j2 = eVar.f1691e;
            float fB = U.a.b(j2);
            long j3 = eVar.f;
            if (U.a.b(j3) + fB <= eVar.b()) {
                long j4 = eVar.f1693h;
                float fB2 = U.a.b(j4);
                long j5 = eVar.f1692g;
                if (U.a.b(j5) + fB2 <= eVar.b()) {
                    if (U.a.c(j4) + U.a.c(j2) <= eVar.a()) {
                        if (U.a.c(j5) + U.a.c(j3) <= eVar.a()) {
                            float fB3 = U.a.b(j2) + f3;
                            float fC = U.a.c(j2) + f5;
                            float fB4 = f4 - U.a.b(j3);
                            float fC2 = f5 + U.a.c(j3);
                            float fB5 = f4 - U.a.b(j5);
                            float fC3 = f6 - U.a.c(j5);
                            float fC4 = f6 - U.a.c(j4);
                            float fB6 = U.a.b(j4) + f3;
                            if (f < fB3 && f2 < fC) {
                                zP = p(f, f2, eVar.f1691e, fB3, fC);
                            } else if (f < fB6 && f2 > fC4) {
                                zP = p(f, f2, eVar.f1693h, fB6, fC4);
                            } else if (f > fB4 && f2 < fC2) {
                                zP = p(f, f2, eVar.f, fB4, fC2);
                            } else if (f > fB5 && f2 > fC3) {
                                zP = p(f, f2, eVar.f1692g, fB5, fC3);
                            }
                            return zP;
                        }
                    }
                }
            }
            D dG = d3 == null ? AbstractC0106m.g() : d3;
            D.b(dG, eVar);
            return n(dG, f, f2, d2, d3);
        }
        d dVar = ((A) c2).f1696a;
        if (dVar.f1683a > f || f >= dVar.f1685c || dVar.f1684b > f2 || f2 >= dVar.f1686d) {
            return false;
        }
        return true;
    }

    public static final boolean n(D d2, float f, float f2, D d3, D d4) {
        d dVar = new d(f - 0.005f, f2 - 0.005f, f + 0.005f, f2 + 0.005f);
        if (d3 == null) {
            d3 = AbstractC0106m.g();
        }
        D.a(d3, dVar);
        if (d4 == null) {
            d4 = AbstractC0106m.g();
        }
        C0101h c0101h = (C0101h) d4;
        c0101h.d(d2, d3, 1);
        boolean zIsEmpty = c0101h.f1759a.isEmpty();
        c0101h.e();
        ((C0101h) d3).e();
        return !zIsEmpty;
    }

    public static final boolean o(l lVar) {
        X xC = lVar.c();
        if (xC != null ? xC.J0() : false) {
            return false;
        }
        return !lVar.f4550d.f4542d.containsKey(o.f4581m);
    }

    public static final boolean p(float f, float f2, long j2, float f3, float f4) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        float fB = U.a.b(j2);
        float fC = U.a.c(j2);
        return ((f6 * f6) / (fC * fC)) + ((f5 * f5) / (fB * fB)) <= 1.0f;
    }

    public static final k q(C0202f0 c0202f0, int i2) {
        Object next;
        Iterator<T> it = c0202f0.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((C0190z) ((Map.Entry) next).getKey()).f3251e != i2);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (k) entry.getValue();
        }
        return null;
    }

    public static final String r(Object obj) {
        return (obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName()) + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }

    public static final String s(int i2) {
        if (p041q0.e.a(i2, 0)) {
            return "android.widget.Button";
        }
        if (p041q0.e.a(i2, 1)) {
            return "android.widget.CheckBox";
        }
        if (p041q0.e.a(i2, 3)) {
            return "android.widget.RadioButton";
        }
        if (p041q0.e.a(i2, 5)) {
            return "android.widget.ImageView";
        }
        if (p041q0.e.a(i2, 6)) {
            return "android.widget.Spinner";
        }
        return null;
    }

    public static void t(View view) {
        try {
            if (!K0.f3371v) {
                K0.f3371v = true;
                K0.f3369t = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                K0.f3370u = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                Method method = K0.f3369t;
                if (method != null) {
                    method.setAccessible(true);
                }
                Field field = K0.f3370u;
                if (field != null) {
                    field.setAccessible(true);
                }
            }
            Field field2 = K0.f3370u;
            if (field2 != null) {
                field2.setBoolean(view, true);
            }
            Method method2 = K0.f3369t;
            if (method2 != null) {
                method2.invoke(view, null);
            }
        } catch (Throwable unused) {
            K0.f3372w = true;
        }
    }
}
