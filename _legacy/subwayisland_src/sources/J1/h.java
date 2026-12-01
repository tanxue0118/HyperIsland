package J1;

import F1.AbstractC0077y;
import F1.C0069p;
import I1.C0082c;
import I1.InterfaceC0084e;
import I1.InterfaceC0085f;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class h implements p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p035n1.i f1245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1246e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final InterfaceC0084e f1247g;

    public h(InterfaceC0084e interfaceC0084e, p035n1.i iVar, int i2, int i3) {
        this.f1245d = iVar;
        this.f1246e = i2;
        this.f = i3;
        this.f1247g = interfaceC0084e;
    }

    public abstract h a(p035n1.i iVar, int i2, int i3);

    public InterfaceC0084e b() {
        return null;
    }

    public abstract Object c(InterfaceC0085f interfaceC0085f, p1.c cVar);

    public final String d() {
        String str;
        ArrayList arrayList = new ArrayList(4);
        p035n1.j jVar = p035n1.j.f4096d;
        p035n1.i iVar = this.f1245d;
        if (iVar != jVar) {
            arrayList.add("context=" + iVar);
        }
        int i2 = this.f1246e;
        if (i2 != -3) {
            arrayList.add("capacity=" + i2);
        }
        int i3 = this.f;
        if (i3 != 1) {
            if (i3 == 1) {
                str = "SUSPEND";
            } else if (i3 != 2) {
                str = i3 != 3 ? "null" : "DROP_LATEST";
            } else {
                str = "DROP_OLDEST";
            }
            arrayList.add("onBufferOverflow=".concat(str));
        }
        return getClass().getSimpleName() + '[' + p028k1.l.k0(arrayList, ", ", null, null, null, 62) + ']';
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:31:0x007f  */
    /* JADX WARN: Code duplicated, block: B:37:? A[RETURN, SYNTHETIC] */
    @Override // I1.InterfaceC0084e
    public final Object f(InterfaceC0085f interfaceC0085f, p035n1.d dVar) {
        Object objC;
        p025j1.l lVar = p025j1.l.f3281a;
        o1.a aVar = o1.a.f4158d;
        if (this.f1246e == -3) {
            p035n1.i iVarW = dVar.w();
            Boolean bool = Boolean.FALSE;
            C0069p c0069p = C0069p.f834g;
            p035n1.i iVar = this.f1245d;
            p035n1.i iVarT = !((Boolean) iVar.s(bool, c0069p)).booleanValue() ? iVarW.t(iVar) : AbstractC0077y.f(iVarW, iVar, false);
            if (w1.i.a(iVarT, iVarW)) {
                objC = c(interfaceC0085f, (p1.c) dVar);
                if (objC != aVar) {
                    return lVar;
                }
            } else {
                p035n1.e eVar = p035n1.e.f4095d;
                if (w1.i.a(iVarT.k(eVar), iVarW.k(eVar))) {
                    p035n1.i iVarW2 = dVar.w();
                    if (!(interfaceC0085f instanceof w ? true : interfaceC0085f instanceof r)) {
                        interfaceC0085f = new C0082c(interfaceC0085f, iVarW2);
                    }
                    objC = c.a(iVarT, interfaceC0085f, K1.a.l(iVarT), new g(this, null), dVar);
                    if (objC != aVar) {
                        objC = lVar;
                    }
                    if (objC != aVar) {
                        return lVar;
                    }
                } else {
                    objC = AbstractC0077y.c(new e(interfaceC0085f, this, null), dVar);
                    if (objC != aVar) {
                        objC = lVar;
                    }
                    if (objC != aVar) {
                        return lVar;
                    }
                }
            }
        } else {
            objC = AbstractC0077y.c(new e(interfaceC0085f, this, null), dVar);
            if (objC != aVar) {
                objC = lVar;
            }
            if (objC != aVar) {
                return lVar;
            }
        }
        return objC;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    @Override // J1.p
    public final InterfaceC0084e k(p035n1.i iVar, int i2, int i3) {
        p035n1.i iVar2 = this.f1245d;
        p035n1.i iVarT = iVar.t(iVar2);
        int i4 = this.f;
        int i5 = this.f1246e;
        if (i3 == 1) {
            if (i5 != -3) {
                if (i2 == -3) {
                    i2 = i5;
                } else if (i5 != -2) {
                    if (i2 == -2) {
                        i2 = i5;
                    } else {
                        i2 += i5;
                        if (i2 < 0) {
                            i2 = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            i3 = i4;
        }
        return (w1.i.a(iVarT, iVar2) && i2 == i5 && i3 == i4) ? this : a(iVarT, i2, i3);
    }

    public final String toString() {
        return this.f1247g + " -> " + d();
    }
}
