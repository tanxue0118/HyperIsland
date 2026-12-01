package D;

import C.C0004c;
import C.C0006d;
import C.C0043w;
import C.O0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class o extends A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f639c = new o(1, 0, 2);

    @Override // D.A
    public final void a(B b2, A0.o oVar, O0 o2, C0043w c0043w) {
        C0004c c0004c;
        int iC;
        int iA = b2.a(0);
        if (!(o2.f384n == 0)) {
            C0006d.s("Cannot move a group while inserting");
            throw null;
        }
        if (!(iA >= 0)) {
            C0006d.s("Parameter offset is out of bounds");
            throw null;
        }
        if (iA == 0) {
            return;
        }
        int i2 = o2.f390t;
        int i3 = o2.f392v;
        int i4 = o2.f391u;
        int i5 = i2;
        while (iA > 0) {
            i5 += o2.f373b[(o2.p(i5) * 5) + 3];
            if (i5 > i4) {
                C0006d.s("Parameter offset is out of bounds");
                throw null;
            }
            iA--;
        }
        int i6 = o2.f373b[(o2.p(i5) * 5) + 3];
        int iF = o2.f(o2.f373b, o2.p(o2.f390t));
        int iF2 = o2.f(o2.f373b, o2.p(i5));
        int i7 = i5 + i6;
        int iF3 = o2.f(o2.f373b, o2.p(i7));
        int i8 = iF3 - iF2;
        o2.s(i8, Math.max(o2.f390t - 1, 0));
        o2.r(i6);
        int[] iArr = o2.f373b;
        int iP = o2.p(i7) * 5;
        p028k1.k.a0(iArr, iArr, o2.p(i2) * 5, iP, (i6 * 5) + iP);
        if (i8 > 0) {
            Object[] objArr = o2.f374c;
            p028k1.k.b0(objArr, objArr, iF, o2.g(iF2 + i8), o2.g(iF3 + i8));
        }
        int i9 = iF2 + i8;
        int i10 = i9 - iF;
        int i11 = o2.f381k;
        int i12 = o2.f382l;
        int length = o2.f374c.length;
        int i13 = o2.f383m;
        int i14 = i2 + i6;
        int i15 = i2;
        while (i15 < i14) {
            int iP2 = o2.p(i15);
            int i16 = i14;
            int i17 = i10;
            iArr[(iP2 * 5) + 4] = O0.h(O0.h(o2.f(iArr, iP2) - i10, i13 < iP2 ? 0 : i11, i12, length), o2.f381k, o2.f382l, o2.f374c.length);
            i15++;
            i14 = i16;
            i10 = i17;
            i11 = i11;
            i12 = i12;
        }
        int i18 = i7 + i6;
        int iN = o2.n();
        int iL = C0006d.l(o2.f375d, i7, iN);
        ArrayList arrayList = new ArrayList();
        if (iL >= 0) {
            while (iL < o2.f375d.size() && (iC = o2.c((c0004c = (C0004c) o2.f375d.get(iL)))) >= i7 && iC < i18) {
                arrayList.add(c0004c);
                o2.f375d.remove(iL);
            }
        }
        int i19 = i2 - i7;
        int size = arrayList.size();
        for (int i20 = 0; i20 < size; i20++) {
            C0004c c0004c2 = (C0004c) arrayList.get(i20);
            int iC2 = o2.c(c0004c2) + i19;
            if (iC2 >= o2.f377g) {
                c0004c2.f444a = -(iN - iC2);
            } else {
                c0004c2.f444a = iC2;
            }
            o2.f375d.add(C0006d.l(o2.f375d, iC2, iN), c0004c2);
        }
        if (o2.A(i7, i6)) {
            C0006d.s("Unexpectedly removed anchors");
            throw null;
        }
        o2.l(i3, o2.f391u, i2);
        if (i8 > 0) {
            o2.B(i9, i8, i7 - 1);
        }
    }

    @Override // D.A
    public final String b(int i2) {
        return p028k1.w.x(i2, 0) ? "offset" : super.b(i2);
    }
}
