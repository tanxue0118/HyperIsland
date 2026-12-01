package I1;

import C.C0005c0;
import C.C0006d;
import C.C0029o0;
import V.AbstractC0097d;
import android.text.Spannable;
import android.text.SpannableString;
import com.subwayisland.XposedInit;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.LinkedHashMap;
import p024j0.AbstractC0174i;
import p024j0.C0175j;
import p024j0.C0190z;
import p024j0.InterfaceC0177l;
import p024j0.b0;
import p024j0.o0;
import p027k0.C0234w;

/* JADX INFO: loaded from: classes.dex */
public final class i implements InterfaceC0084e, L.h, V.v, V0.n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f1145e;
    public Object f;

    public /* synthetic */ i(Object obj, int i2, Object obj2) {
        this.f1144d = i2;
        this.f1145e = obj;
        this.f = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [O.n] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [O.n] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [E.d] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [E.d] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v5 */
    public static void i(C0190z c0190z) {
        p024j0.H h2 = c0190z.f3239A;
        int i2 = 0;
        if (h2.f3082b == 5 && !h2.f3084d && !h2.f3083c && !c0190z.f3247I && c0190z.B()) {
            O.n nVar = (O.n) c0190z.f3271z.f;
            if ((nVar.f1548g & 256) != 0) {
                while (nVar != null) {
                    if ((nVar.f & 256) != 0) {
                        ?? E2 = nVar;
                        ?? dVar = 0;
                        while (E2 != 0) {
                            if (E2 instanceof InterfaceC0177l) {
                                InterfaceC0177l interfaceC0177l = (InterfaceC0177l) E2;
                                interfaceC0177l.h0(p000a.a.J(interfaceC0177l, 256));
                            } else if ((E2.f & 256) != 0 && (E2 instanceof AbstractC0174i)) {
                                O.n nVar2 = ((AbstractC0174i) E2).f3207r;
                                int i3 = 0;
                                while (nVar2 != null) {
                                    if ((nVar2.f & 256) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            E2 = E2;
                                            dVar = dVar;
                                            dVar = dVar;
                                            E2 = nVar2;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new E.d(new O.n[16]);
                                            }
                                            if (E2 != 0) {
                                                dVar.b(E2);
                                                E2 = 0;
                                            }
                                            dVar.b(nVar2);
                                        }
                                    } else {
                                        E2 = E2;
                                        dVar = dVar;
                                    }
                                    nVar2 = nVar2.f1550i;
                                    E2 = E2;
                                    dVar = dVar;
                                }
                                if (i3 == 1) {
                                    E2 = E2;
                                    dVar = dVar;
                                } else {
                                    E2 = E2;
                                    dVar = dVar;
                                }
                            }
                            E2 = p000a.a.e(dVar);
                        }
                    }
                    if ((nVar.f1548g & 256) == 0) {
                        break;
                    } else {
                        nVar = nVar.f1550i;
                    }
                }
            }
        }
        c0190z.f3246H = false;
        E.d dVarT = c0190z.t();
        int i4 = dVarT.f;
        if (i4 > 0) {
            Object[] objArr = dVarT.f706d;
            do {
                i((C0190z) objArr[i2]);
                i2++;
            } while (i2 < i4);
        }
    }

    @Override // V0.n
    public Object a() {
        return (V0.v) this.f1145e;
    }

    @Override // L.h
    public Object b(L.b bVar, Object obj) {
        return ((v1.e) this.f1145e).g(bVar, obj);
    }

    @Override // V0.n
    public boolean c(CharSequence charSequence, int i2, int i3, V0.t tVar) {
        if ((tVar.f1838c & 4) > 0) {
            return true;
        }
        if (((V0.v) this.f1145e) == null) {
            this.f1145e = new V0.v(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((A0.n) this.f).getClass();
        ((V0.v) this.f1145e).setSpan(new V0.u(tVar), i2, i3, 33);
        return true;
    }

    @Override // V.v
    public void d(Y.c cVar) {
        synchronized (this.f) {
            if (!cVar.f1963r) {
                cVar.f1963r = true;
                cVar.b();
            }
        }
    }

    @Override // V.v
    public Y.c e() {
        Y.c cVar;
        synchronized (this.f) {
            AbstractC0097d.a((C0234w) this.f1145e);
            cVar = new Y.c(new Y.d());
        }
        return cVar;
    }

    @Override // I1.InterfaceC0084e
    public Object f(InterfaceC0085f interfaceC0085f, p035n1.d dVar) {
        Object objF = ((J1.n) this.f1145e).f(new C0082c(new w1.p(), interfaceC0085f, (C) this.f), dVar);
        return objF == o1.a.f4158d ? objF : p025j1.l.f3281a;
    }

    public void g(C0190z c0190z) {
        if (c0190z.A()) {
            ((o0) this.f).add(c0190z);
        } else {
            p000a.a.T("DepthSortedSet.add called on an unattached node");
            throw null;
        }
    }

    public void h(C0190z c0190z, boolean z2) {
        i iVar = (i) this.f;
        i iVar2 = (i) this.f1145e;
        if (z2) {
            iVar2.g(c0190z);
            iVar.g(c0190z);
        } else {
            if (((o0) iVar2.f).contains(c0190z)) {
                return;
            }
            iVar.g(c0190z);
        }
    }

    public p018h0.n j() {
        return (p018h0.n) ((C0029o0) this.f).getValue();
    }

    public boolean l() {
        return !(((o0) ((i) this.f).f).isEmpty() && ((o0) ((i) this.f1145e).f).isEmpty());
    }

    public boolean m(C0190z c0190z) {
        if (c0190z.A()) {
            return ((o0) this.f).remove(c0190z);
        }
        p000a.a.T("DepthSortedSet.remove called on an unattached node");
        throw null;
    }

    public String toString() {
        switch (this.f1144d) {
            case 6:
                return ((o0) this.f).toString();
            default:
                return super.toString();
        }
    }

    public i(C0190z c0190z, p018h0.n nVar) {
        this.f1144d = 8;
        this.f1145e = c0190z;
        this.f = C0006d.E(nVar, C0005c0.f448i);
    }

    public i(int i2) {
        this.f1144d = i2;
        switch (i2) {
            case 7:
                this.f1145e = new i(6);
                this.f = new i(6);
                break;
            case XposedInit.$stable /* 8 */:
            case 9:
            case 12:
            case 13:
            default:
                this.f1145e = p028k1.w.F(C0175j.f);
                this.f = new o0(new b0(1));
                break;
            case 10:
                this.f1145e = new E.d(new C0190z[16]);
                break;
            case 11:
                this.f1145e = new E.d(new Reference[16]);
                this.f = new ReferenceQueue();
                break;
            case 14:
                this.f1145e = new A0.n(0, false);
                this.f = new V0.p();
                break;
            case 15:
                this.f1145e = new LinkedHashMap();
                this.f = new LinkedHashMap();
                break;
        }
    }

    public i(C0234w c0234w) {
        this.f1144d = 3;
        this.f1145e = c0234w;
        this.f = new Object();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i(v1.c cVar, v1.c cVar2) {
        this.f1144d = 12;
        this.f1145e = (w1.j) cVar;
        this.f = (w1.j) cVar2;
    }

    public i(A0.i iVar) {
        this.f1144d = 13;
        this.f1145e = iVar;
        this.f = androidx.compose.foundation.gestures.a.f2089b;
    }
}
