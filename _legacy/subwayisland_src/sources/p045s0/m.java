package p045s0;

import java.util.ArrayList;
import v1.a;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class m extends j implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4773e;
    public final /* synthetic */ n f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(n nVar, int i2) {
        super(0);
        this.f4773e = i2;
        this.f = nVar;
    }

    @Override // v1.a
    public final Object d() {
        Object obj;
        Object obj2;
        switch (this.f4773e) {
            case 0:
                ArrayList arrayList = this.f.f4774a;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    Object obj3 = arrayList.get(0);
                    float fB = ((p) obj3).f4785a.f16i.b();
                    int iX = p028k1.m.X(arrayList);
                    int i2 = 1;
                    if (1 <= iX) {
                        while (true) {
                            Object obj4 = arrayList.get(i2);
                            float fB2 = ((p) obj4).f4785a.f16i.b();
                            if (Float.compare(fB, fB2) < 0) {
                                obj3 = obj4;
                                fB = fB2;
                            }
                            if (i2 != iX) {
                                i2++;
                            }
                        }
                    }
                    obj = obj3;
                }
                p pVar = (p) obj;
                return Float.valueOf(pVar != null ? pVar.f4785a.f16i.b() : 0.0f);
            default:
                ArrayList arrayList2 = this.f.f4774a;
                if (arrayList2.isEmpty()) {
                    obj2 = null;
                } else {
                    Object obj5 = arrayList2.get(0);
                    float fA = ((p) obj5).f4785a.a();
                    int iX2 = p028k1.m.X(arrayList2);
                    int i3 = 1;
                    if (1 <= iX2) {
                        while (true) {
                            Object obj6 = arrayList2.get(i3);
                            float fA2 = ((p) obj6).f4785a.a();
                            if (Float.compare(fA, fA2) < 0) {
                                obj5 = obj6;
                                fA = fA2;
                            }
                            if (i3 != iX2) {
                                i3++;
                            }
                        }
                    }
                    obj2 = obj5;
                }
                p pVar2 = (p) obj2;
                return Float.valueOf(pVar2 != null ? pVar2.f4785a.a() : 0.0f);
        }
    }
}
