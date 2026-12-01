package I0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m extends w1.j implements v1.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1072e;
    public final /* synthetic */ ArrayList f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(int i2, ArrayList arrayList) {
        super(1);
        this.f1072e = i2;
        this.f = arrayList;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f1072e) {
            case 0:
                p018h0.u uVar = (p018h0.u) obj;
                ArrayList arrayList = this.f;
                int iX = p028k1.m.X(arrayList);
                if (iX >= 0) {
                    int i2 = 0;
                    while (true) {
                        p018h0.u.f(uVar, (p018h0.v) arrayList.get(i2), 0, 0);
                        if (i2 != iX) {
                            i2++;
                        }
                    }
                }
                break;
            case 1:
                p018h0.u uVar2 = (p018h0.u) obj;
                ArrayList arrayList2 = this.f;
                int size = arrayList2.size();
                for (int i3 = 0; i3 < size; i3++) {
                    p018h0.u.g(uVar2, (p018h0.v) arrayList2.get(i3), 0, 0);
                }
                break;
            default:
                p018h0.u uVar3 = (p018h0.u) obj;
                ArrayList arrayList3 = this.f;
                int size2 = arrayList3.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    p018h0.u.d(uVar3, (p018h0.v) arrayList3.get(i4), 0, 0);
                }
                break;
        }
        return p025j1.l.f3281a;
    }
}
