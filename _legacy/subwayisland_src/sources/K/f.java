package K;

import C.C0024m;
import C.C0045x;
import C.C0046x0;
import C.r;
import java.util.ArrayList;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f1298a = new e(0, new long[0], new Object[0]);

    public static final int a(int i2, int i3) {
        return i2 << (((i3 % 10) * 3) + 1);
    }

    public static final a b(int i2, p025j1.c cVar, r rVar) {
        Object objH = rVar.H();
        if (objH == C0024m.f475a) {
            objH = new a(i2, cVar, true);
            rVar.Y(objH);
        }
        a aVar = (a) objH;
        if (!i.a(aVar.f, cVar)) {
            boolean z2 = aVar.f == null;
            aVar.f = cVar;
            if (!z2 && aVar.f1285e) {
                C0046x0 c0046x0 = aVar.f1286g;
                if (c0046x0 != null) {
                    C0045x c0045x = c0046x0.f576b;
                    if (c0045x != null) {
                        c0045x.m(c0046x0, null);
                    }
                    aVar.f1286g = null;
                }
                ArrayList arrayList = aVar.f1287h;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        C0046x0 c0046x1 = (C0046x0) arrayList.get(i3);
                        C0045x c0045x2 = c0046x1.f576b;
                        if (c0045x2 != null) {
                            c0045x2.m(c0046x1, null);
                        }
                    }
                    arrayList.clear();
                }
            }
        }
        return aVar;
    }

    public static final boolean c(C0046x0 c0046x0, C0046x0 c0046x1) {
        return c0046x0 == null || ((c0046x0 instanceof C0046x0) && (!c0046x0.b() || c0046x0.equals(c0046x1) || i.a(c0046x0.f577c, c0046x1.f577c)));
    }
}
