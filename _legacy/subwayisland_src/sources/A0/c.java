package A0;

import p054x.C0345q;
import p054x.W;

/* JADX INFO: loaded from: classes.dex */
public final class c extends w1.j implements v1.g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f8e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Object obj) {
        super(4);
        this.f8e = obj;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003b  */
    /* JADX WARN: Code duplicated, block: B:13:0x0043  */
    /* JADX WARN: Code duplicated, block: B:14:0x0045  */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0065  */
    public Object a(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        p018h0.j jVar = (p018h0.j) obj2;
        long jB = ((U.c) obj3).f1681a;
        C0345q c0345q = (C0345q) obj4;
        long jM = jVar.m();
        float fD = (int) (jM >> 32);
        float fE = (int) (jM & 4294967295L);
        float fD2 = U.c.d(jB);
        if (0.0f > fD2 || fD2 > fD) {
            if (U.c.d(jB) < 0.0f) {
                fD = 0.0f;
            } else if (U.c.d(jB) <= fD) {
                fD = U.c.d(jB);
            }
            if (U.c.e(jB) < 0.0f) {
                fE = 0.0f;
            } else if (U.c.e(jB) <= fE) {
                fE = U.c.e(jB);
            }
            jB = p000a.a.b(fD, fE);
        } else {
            float fE2 = U.c.e(jB);
            if (0.0f > fE2 || fE2 > fE) {
                if (U.c.d(jB) < 0.0f) {
                    fD = 0.0f;
                } else if (U.c.d(jB) <= fD) {
                    fD = U.c.d(jB);
                }
                if (U.c.e(jB) < 0.0f) {
                    fE = 0.0f;
                } else if (U.c.e(jB) <= fE) {
                    fE = U.c.e(jB);
                }
                jB = p000a.a.b(fD, fE);
            }
        }
        W w2 = (W) this.f8e;
        long jA = W.a(w2, jVar, jB);
        if (p000a.a.A(jA)) {
            w2.l(zBooleanValue);
            w2.f5250r = null;
            w2.o(jA, 9205357640488583168L, false, c0345q);
            w2.f5240h.a(T.i.f1646i);
            w2.f5251s = false;
            w2.p();
        }
        return p025j1.l.f3281a;
    }
}
