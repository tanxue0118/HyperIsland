package T;

import java.util.Arrays;
import java.util.Comparator;
import p024j0.C0190z;

/* JADX INFO: loaded from: classes.dex */
public final class v implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f1674a = new v();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        s sVar = (s) obj;
        s sVar2 = (s) obj2;
        int i2 = 0;
        if (!d.t(sVar) || !d.t(sVar2)) {
            if (d.t(sVar)) {
                return -1;
            }
            return d.t(sVar2) ? 1 : 0;
        }
        C0190z c0190zL = p000a.a.L(sVar);
        C0190z c0190zL2 = p000a.a.L(sVar2);
        if (w1.i.a(c0190zL, c0190zL2)) {
            return 0;
        }
        Object[] objArrCopyOf = new C0190z[16];
        int i3 = 0;
        while (c0190zL != null) {
            int i4 = i3 + 1;
            if (objArrCopyOf.length < i4) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i4, objArrCopyOf.length * 2));
                w1.i.d(objArrCopyOf, "copyOf(this, newSize)");
            }
            if (i3 != 0) {
                p028k1.k.b0(objArrCopyOf, objArrCopyOf, 0 + 1, 0, i3);
            }
            objArrCopyOf[0] = c0190zL;
            i3++;
            c0190zL = c0190zL.q();
        }
        Object[] objArrCopyOf2 = new C0190z[16];
        int i5 = 0;
        while (c0190zL2 != null) {
            int i6 = i5 + 1;
            if (objArrCopyOf2.length < i6) {
                objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, Math.max(i6, objArrCopyOf2.length * 2));
                w1.i.d(objArrCopyOf2, "copyOf(this, newSize)");
            }
            if (i5 != 0) {
                p028k1.k.b0(objArrCopyOf2, objArrCopyOf2, 0 + 1, 0, i5);
            }
            objArrCopyOf2[0] = c0190zL2;
            i5++;
            c0190zL2 = c0190zL2.q();
        }
        int iMin = Math.min(i3 - 1, i5 - 1);
        if (iMin >= 0) {
            while (w1.i.a(objArrCopyOf[i2], objArrCopyOf2[i2])) {
                if (i2 != iMin) {
                    i2++;
                }
            }
            return w1.i.f(((C0190z) objArrCopyOf[i2]).r(), ((C0190z) objArrCopyOf2[i2]).r());
        }
        throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
    }
}
