package M;

import C.C0006d;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f1433a = new Object();

    public static final void a(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException("index (" + i2 + ") is out of bound of [0, " + i3 + ')');
        }
    }

    public static final int b(int[] iArr, int i2) {
        int length = iArr.length - 1;
        int i3 = 0;
        while (i3 <= length) {
            int i4 = (i3 + length) >>> 1;
            int i5 = iArr[i4];
            if (i2 > i5) {
                i3 = i4 + 1;
            } else {
                if (i2 >= i5) {
                    return i4;
                }
                length = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static h c(h hVar) {
        if (hVar instanceof E) {
            E e2 = (E) hVar;
            if (e2.f1377t == C0006d.w()) {
                e2.f1375r = null;
                return hVar;
            }
        }
        if (hVar instanceof F) {
            F f = (F) hVar;
            if (f.f1380h == C0006d.w()) {
                f.f1379g = null;
                return hVar;
            }
        }
        h hVarH = p.h(hVar, null, false);
        hVarH.j();
        return hVarH;
    }

    public static Object d(v1.a aVar, v1.c cVar) {
        h e2;
        if (cVar == null) {
            return aVar.d();
        }
        h hVar = (h) p.f1418a.e();
        if (hVar instanceof E) {
            E e3 = (E) hVar;
            if (e3.f1377t == C0006d.w()) {
                v1.c cVar2 = e3.f1375r;
                v1.c cVar3 = e3.f1376s;
                try {
                    ((E) hVar).f1375r = p.l(cVar, cVar2, true);
                    ((E) hVar).f1376s = p.b(null, cVar3);
                    return aVar.d();
                } finally {
                    e3.f1375r = cVar2;
                    e3.f1376s = cVar3;
                }
            }
        }
        if (hVar == null || (hVar instanceof C0090c)) {
            e2 = new E(hVar instanceof C0090c ? (C0090c) hVar : null, cVar, null, true, false);
        } else {
            if (cVar == null) {
                return aVar.d();
            }
            e2 = hVar.t(cVar);
        }
        try {
            h hVarJ = e2.j();
            try {
                Object objD = aVar.d();
                h.p(hVarJ);
                e2.c();
                return objD;
            } catch (Throwable th) {
                h.p(hVarJ);
                throw th;
            }
        } catch (Throwable th2) {
            e2.c();
            throw th2;
        }
    }

    public static void e(h hVar, h hVar2, v1.c cVar) {
        if (hVar != hVar2) {
            hVar2.getClass();
            h.p(hVar);
            hVar2.c();
        } else if (hVar instanceof E) {
            ((E) hVar).f1375r = cVar;
        } else if (hVar instanceof F) {
            ((F) hVar).f1379g = cVar;
        } else {
            throw new IllegalStateException(("Non-transparent snapshot was reused: " + hVar).toString());
        }
    }

    public static final void f() {
        throw new UnsupportedOperationException();
    }
}
