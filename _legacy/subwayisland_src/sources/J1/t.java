package J1;

import C.AbstractC0026n;
import C.C0;
import F1.AbstractC0077y;
import I1.InterfaceC0085f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class t extends p1.c implements InterfaceC0085f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final InterfaceC0085f f1271g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p035n1.i f1272h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1273i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p035n1.i f1274j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p035n1.d f1275k;

    public t(InterfaceC0085f interfaceC0085f, p035n1.i iVar) {
        super(q.f1268d, p035n1.j.f4096d);
        this.f1271g = interfaceC0085f;
        this.f1272h = iVar;
        this.f1273i = ((Number) iVar.s(0, s.f1270e)).intValue();
    }

    @Override // I1.InterfaceC0085f
    public final Object a(Object obj, p035n1.d dVar) {
        try {
            Object objM = m(dVar, obj);
            return objM == o1.a.f4158d ? objM : p025j1.l.f3281a;
        } catch (Throwable th) {
            this.f1274j = new o(th, dVar.w());
            throw th;
        }
    }

    @Override // p1.a
    public final StackTraceElement c() {
        return null;
    }

    @Override // p1.a
    public final Object k(Object obj) {
        Throwable thA = p025j1.i.a(obj);
        if (thA != null) {
            this.f1274j = new o(thA, w());
        }
        p035n1.d dVar = this.f1275k;
        if (dVar != null) {
            dVar.e(obj);
        }
        return o1.a.f4158d;
    }

    public final Object m(p035n1.d dVar, Object obj) {
        Comparable comparable;
        String strSubstring;
        p035n1.i iVarW = dVar.w();
        AbstractC0077y.e(iVarW);
        p035n1.i iVar = this.f1274j;
        if (iVar != iVarW) {
            int i2 = 0;
            if (iVar instanceof o) {
                String str = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((o) iVar).f1266d + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                w1.i.e(str, "<this>");
                List listA0 = D1.i.a0(E1.i.q0(str));
                ArrayList<String> arrayList = new ArrayList();
                for (Object obj2 : listA0) {
                    if (!E1.i.o0((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(p028k1.n.b0(arrayList, 10));
                for (String str2 : arrayList) {
                    int length = str2.length();
                    int length2 = 0;
                    while (true) {
                        if (length2 >= length) {
                            length2 = -1;
                            break;
                        }
                        if (!p028k1.w.E(str2.charAt(length2))) {
                            break;
                        }
                        length2++;
                    }
                    if (length2 == -1) {
                        length2 = str2.length();
                    }
                    arrayList2.add(Integer.valueOf(length2));
                }
                Iterator it = arrayList2.iterator();
                if (it.hasNext()) {
                    comparable = (Comparable) it.next();
                    while (it.hasNext()) {
                        Comparable comparable2 = (Comparable) it.next();
                        if (comparable.compareTo(comparable2) > 0) {
                            comparable = comparable2;
                        }
                    }
                } else {
                    comparable = null;
                }
                Integer num = (Integer) comparable;
                int iIntValue = num != null ? num.intValue() : 0;
                int length3 = str.length();
                listA0.size();
                int iX = p028k1.m.X(listA0);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : listA0) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        p028k1.m.a0();
                        throw null;
                    }
                    String str3 = (String) obj3;
                    if ((i2 == 0 || i2 == iX) && E1.i.o0(str3)) {
                        strSubstring = null;
                    } else {
                        w1.i.e(str3, "<this>");
                        if (iIntValue < 0) {
                            throw new IllegalArgumentException(AbstractC0026n.f("Requested character count ", iIntValue, " is less than zero.").toString());
                        }
                        int length4 = str3.length();
                        if (iIntValue <= length4) {
                            length4 = iIntValue;
                        }
                        strSubstring = str3.substring(length4);
                        w1.i.d(strSubstring, "substring(...)");
                    }
                    if (strSubstring != null) {
                        arrayList3.add(strSubstring);
                    }
                    i2 = i3;
                }
                StringBuilder sb = new StringBuilder(length3);
                p028k1.l.j0(arrayList3, sb, "\n", "", "", -1, "...", null);
                String string = sb.toString();
                w1.i.d(string, "toString(...)");
                throw new IllegalStateException(string.toString());
            }
            if (((Number) iVarW.s(0, new C0(3, this))).intValue() != this.f1273i) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f1272h + ",\n\t\tbut emission happened in " + iVarW + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f1274j = iVarW;
        }
        this.f1275k = dVar;
        u uVar = v.f1277a;
        InterfaceC0085f interfaceC0085f = this.f1271g;
        w1.i.c(interfaceC0085f, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        uVar.getClass();
        Object objA = interfaceC0085f.a(obj, this);
        if (!w1.i.a(objA, o1.a.f4158d)) {
            this.f1275k = null;
        }
        return objA;
    }

    @Override // p1.a, p1.d
    public final p1.d q() {
        p035n1.d dVar = this.f1275k;
        if (dVar instanceof p1.d) {
            return (p1.d) dVar;
        }
        return null;
    }

    @Override // p1.c, p035n1.d
    public final p035n1.i w() {
        p035n1.i iVar = this.f1274j;
        return iVar == null ? p035n1.j.f4096d : iVar;
    }
}
