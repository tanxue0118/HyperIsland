package p054x;

import java.util.ArrayList;
import java.util.List;
import p018h0.m;
import p018h0.n;
import p018h0.o;
import p018h0.p;
import p018h0.v;
import p028k1.u;

/* JADX INFO: loaded from: classes.dex */
public final class f0 implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f0 f5293a = new f0();

    @Override // p018h0.n
    public final o e(p pVar, List list, long j2) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        Integer numValueOf = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(((m) list.get(i2)).f(j2));
        }
        int size2 = arrayList.size();
        Integer numValueOf2 = numValueOf;
        for (int i3 = 0; i3 < size2; i3++) {
            numValueOf2 = Integer.valueOf(Math.max(numValueOf2.intValue(), ((v) arrayList.get(i3)).f2760d));
        }
        int iIntValue = numValueOf2.intValue();
        int size3 = arrayList.size();
        for (int i4 = 0; i4 < size3; i4++) {
            numValueOf = Integer.valueOf(Math.max(numValueOf.intValue(), ((v) arrayList.get(i4)).f2761e));
        }
        return pVar.b0(iIntValue, numValueOf.intValue(), u.f3713d, new I0.m(2, arrayList));
    }
}
