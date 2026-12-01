package I0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class n implements p018h0.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f1073a = new n();

    @Override // p018h0.n
    public final p018h0.o e(p018h0.p pVar, List list, long j2) {
        int iMax;
        int size = list.size();
        p028k1.u uVar = p028k1.u.f3713d;
        int i2 = 0;
        if (size == 0) {
            return pVar.b0(0, 0, uVar, f.f1055i);
        }
        if (size == 1) {
            p018h0.v vVarF = ((p018h0.m) list.get(0)).f(j2);
            return pVar.b0(vVarF.f2760d, vVarF.f2761e, uVar, new l(vVarF, 0));
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        for (int i3 = 0; i3 < size2; i3++) {
            arrayList.add(((p018h0.m) list.get(i3)).f(j2));
        }
        int iX = p028k1.m.X(arrayList);
        if (iX >= 0) {
            int iMax2 = 0;
            iMax = 0;
            while (true) {
                p018h0.v vVar = (p018h0.v) arrayList.get(i2);
                iMax2 = Math.max(iMax2, vVar.f2760d);
                iMax = Math.max(iMax, vVar.f2761e);
                if (i2 == iX) {
                    break;
                }
                i2++;
            }
            i2 = iMax2;
        } else {
            iMax = 0;
        }
        return pVar.b0(i2, iMax, uVar, new m(0, arrayList));
    }
}
