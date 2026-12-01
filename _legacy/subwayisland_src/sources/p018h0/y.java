package p018h0;

import E0.a;
import I0.l;
import I0.m;
import java.util.ArrayList;
import java.util.List;
import p004b0.c;
import p024j0.AbstractC0188x;
import p028k1.u;

/* JADX INFO: loaded from: classes.dex */
public final class y extends AbstractC0188x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f2768a = new y();

    @Override // p018h0.n
    public final o e(p pVar, List list, long j2) {
        boolean zIsEmpty = list.isEmpty();
        u uVar = u.f3713d;
        if (zIsEmpty) {
            return pVar.b0(a.j(j2), a.i(j2), uVar, w.f2764g);
        }
        if (list.size() == 1) {
            v vVarF = ((m) list.get(0)).f(j2);
            return pVar.b0(c.x(j2, vVarF.f2760d), c.w(j2, vVarF.f2761e), uVar, new l(vVarF, 1));
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(((m) list.get(i2)).f(j2));
        }
        int size2 = arrayList.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i3 = 0; i3 < size2; i3++) {
            v vVar = (v) arrayList.get(i3);
            iMax = Math.max(vVar.f2760d, iMax);
            iMax2 = Math.max(vVar.f2761e, iMax2);
        }
        return pVar.b0(c.x(j2, iMax), c.w(j2, iMax2), uVar, new m(1, arrayList));
    }
}
