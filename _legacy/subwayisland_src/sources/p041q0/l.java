package p041q0;

import C.G;
import E.d;
import E1.r;
import O.n;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p000a.a;
import p024j0.C0190z;
import p024j0.InterfaceC0173h;
import p024j0.X;
import p028k1.t;
import p028k1.w;
import p033n.AbstractC0274s;
import v1.c;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f4547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0190z f4549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f4550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4551e;
    public l f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4552g;

    public l(n nVar, boolean z2, C0190z c0190z, h hVar) {
        this.f4547a = nVar;
        this.f4548b = z2;
        this.f4549c = c0190z;
        this.f4550d = hVar;
        this.f4552g = c0190z.f3251e;
    }

    public static /* synthetic */ List h(l lVar, boolean z2, int i2) {
        boolean z3 = (i2 & 1) != 0 ? !lVar.f4548b : false;
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        return lVar.g(z3, z2, false);
    }

    public final l a(e eVar, c cVar) {
        h hVar = new h();
        hVar.f4543e = false;
        hVar.f = false;
        cVar.j(hVar);
        l lVar = new l(new j(cVar), false, new C0190z(this.f4552g + (eVar != null ? 1000000000 : 2000000000), true), hVar);
        lVar.f4551e = true;
        lVar.f = this;
        return lVar;
    }

    public final void b(C0190z c0190z, ArrayList arrayList, boolean z2) {
        d dVarS = c0190z.s();
        int i2 = dVarS.f;
        if (i2 > 0) {
            Object[] objArr = dVarS.f706d;
            int i3 = 0;
            do {
                C0190z c0190z2 = (C0190z) objArr[i3];
                if (c0190z2.A() && (z2 || !c0190z2.f3247I)) {
                    if (c0190z2.f3271z.f(8)) {
                        arrayList.add(AbstractC0274s.a(c0190z2, this.f4548b));
                    } else {
                        b(c0190z2, arrayList, z2);
                    }
                }
                i3++;
            } while (i3 < i2);
        }
    }

    public final X c() {
        if (this.f4551e) {
            l lVarJ = j();
            if (lVarJ != null) {
                return lVarJ.c();
            }
            return null;
        }
        InterfaceC0173h interfaceC0173hI = AbstractC0274s.i(this.f4549c);
        if (interfaceC0173hI == null) {
            interfaceC0173hI = this.f4547a;
        }
        return a.J(interfaceC0173hI, 8);
    }

    public final void d(List list) {
        List listO = o(false, false);
        int size = listO.size();
        for (int i2 = 0; i2 < size; i2++) {
            l lVar = (l) listO.get(i2);
            if (lVar.l()) {
                list.add(lVar);
            } else if (!lVar.f4550d.f) {
                lVar.d(list);
            }
        }
    }

    public final U.d e() {
        X xC = c();
        if (xC != null) {
            if (!xC.C0().f1557p) {
                xC = null;
            }
            if (xC != null) {
                return w.A(xC).N(xC, true);
            }
        }
        return U.d.f1682e;
    }

    public final U.d f() {
        X xC = c();
        if (xC != null) {
            if (!xC.C0().f1557p) {
                xC = null;
            }
            if (xC != null) {
                return w.l(xC);
            }
        }
        return U.d.f1682e;
    }

    public final List g(boolean z2, boolean z3, boolean z4) {
        if (!z2 && this.f4550d.f) {
            return t.f3712d;
        }
        if (!l()) {
            return o(z3, z4);
        }
        ArrayList arrayList = new ArrayList();
        d(arrayList);
        return arrayList;
    }

    public final h i() {
        boolean zL = l();
        h hVar = this.f4550d;
        if (!zL) {
            return hVar;
        }
        h hVar2 = new h();
        hVar2.f4543e = hVar.f4543e;
        hVar2.f = hVar.f;
        hVar2.f4542d.putAll(hVar.f4542d);
        n(hVar2);
        return hVar2;
    }

    public final l j() {
        C0190z c0190zQ;
        l lVar = this.f;
        if (lVar != null) {
            return lVar;
        }
        C0190z c0190z = this.f4549c;
        boolean z2 = this.f4548b;
        if (!z2) {
            c0190zQ = null;
            break;
        }
        k kVar = k.f4546e;
        c0190zQ = c0190z.q();
        while (true) {
            if (c0190zQ == null) {
                c0190zQ = null;
                break;
            }
            if (((Boolean) kVar.j(c0190zQ)).booleanValue()) {
                break;
            }
            c0190zQ = c0190zQ.q();
        }
        if (c0190zQ == null) {
            for (C0190z c0190zQ2 = c0190z.q(); c0190zQ2 != null; c0190zQ2 = c0190zQ2.q()) {
                if (c0190zQ2.f3271z.f(8)) {
                    c0190zQ = c0190zQ2;
                }
            }
            c0190zQ = null;
        }
        if (c0190zQ == null) {
            return null;
        }
        return AbstractC0274s.a(c0190zQ, z2);
    }

    public final h k() {
        return this.f4550d;
    }

    public final boolean l() {
        return this.f4548b && this.f4550d.f4543e;
    }

    /* JADX WARN: Code duplicated, block: B:23:? A[RETURN, SYNTHETIC] */
    public final boolean m() {
        if (!this.f4551e && h(this, true, 4).isEmpty()) {
            C0190z c0190zQ = this.f4549c.q();
            while (c0190zQ != null) {
                h hVarN = c0190zQ.n();
                if (hVarN == null || !hVarN.f4543e) {
                    c0190zQ = c0190zQ.q();
                } else if (c0190zQ == null) {
                    return true;
                }
            }
            c0190zQ = null;
            if (c0190zQ == null) {
                return true;
            }
        }
        return false;
    }

    public final void n(h hVar) {
        if (this.f4550d.f) {
            return;
        }
        List listO = o(false, false);
        int size = listO.size();
        for (int i2 = 0; i2 < size; i2++) {
            l lVar = (l) listO.get(i2);
            if (!lVar.l()) {
                for (Map.Entry entry : lVar.f4550d.f4542d.entrySet()) {
                    r rVar = (r) entry.getKey();
                    Object value = entry.getValue();
                    LinkedHashMap linkedHashMap = hVar.f4542d;
                    Object obj = linkedHashMap.get(rVar);
                    i.c(rVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
                    Object objG = rVar.f4598b.g(obj, value);
                    if (objG != null) {
                        linkedHashMap.put(rVar, objG);
                    }
                }
                lVar.n(hVar);
            }
        }
    }

    public final List o(boolean z2, boolean z3) {
        if (this.f4551e) {
            return t.f3712d;
        }
        ArrayList arrayList = new ArrayList();
        b(this.f4549c, arrayList, z3);
        if (z2) {
            r rVar = o.f4586r;
            h hVar = this.f4550d;
            LinkedHashMap linkedHashMap = hVar.f4542d;
            Object obj = linkedHashMap.get(rVar);
            if (obj == null) {
                obj = null;
            }
            e eVar = (e) obj;
            if (eVar != null && hVar.f4543e && !arrayList.isEmpty()) {
                arrayList.add(a(eVar, new G(29, eVar)));
            }
            r rVar2 = o.f4570a;
            if (linkedHashMap.containsKey(rVar2) && !arrayList.isEmpty() && hVar.f4543e) {
                Object obj2 = linkedHashMap.get(rVar2);
                if (obj2 == null) {
                    obj2 = null;
                }
                List list = (List) obj2;
                String str = list != null ? (String) p028k1.l.h0(list) : null;
                if (str != null) {
                    arrayList.add(0, a(null, new r(str, 1)));
                }
            }
        }
        return arrayList;
    }
}
