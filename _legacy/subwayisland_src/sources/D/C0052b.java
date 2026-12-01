package D;

import C.AbstractC0026n;
import C.C0006d;
import C.U;
import C.W0;
import java.util.ArrayList;

/* JADX INFO: renamed from: D.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0052b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C.r f612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0051a f613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f614c;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f617g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f622l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final U f615d = new U();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f616e = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final W0 f618h = new W0();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f619i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f620j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f621k = -1;

    public C0052b(C.r rVar, C0051a c0051a) {
        this.f612a = rVar;
        this.f613b = c0051a;
    }

    public final void a() {
        c();
        W0 w2 = this.f618h;
        if (w2.f426d.isEmpty()) {
            this.f617g++;
        } else {
            ArrayList arrayList = w2.f426d;
            arrayList.remove(arrayList.size() - 1);
        }
    }

    public final void b() {
        int i2 = this.f617g;
        if (i2 > 0) {
            C0051a c0051a = this.f613b;
            c0051a.getClass();
            z zVar = z.f650c;
            C c2 = c0051a.f611a;
            c2.g0(zVar);
            p028k1.w.O(c2, 0, i2);
            int i3 = c2.f609g;
            int i4 = zVar.f598a;
            int iZ = C.Z(c2, i4);
            int i5 = zVar.f599b;
            if (i3 != iZ || c2.f610h != C.Z(c2, i5)) {
                StringBuilder sb = new StringBuilder();
                int i6 = 0;
                for (int i7 = 0; i7 < i4; i7++) {
                    if (((1 << i7) & c2.f609g) != 0) {
                        if (i6 > 0) {
                            sb.append(", ");
                        }
                        sb.append(zVar.b(i7));
                        i6++;
                    }
                }
                String string = sb.toString();
                StringBuilder sbH = AbstractC0026n.h(string, "StringBuilder().apply(builderAction).toString()");
                int i8 = 0;
                int i9 = 0;
                while (i8 < i5) {
                    int i10 = i5;
                    if (((1 << i8) & c2.f610h) != 0) {
                        if (i6 > 0) {
                            sbH.append(", ");
                        }
                        sbH.append(zVar.c(i8));
                        i9++;
                    }
                    i8++;
                    i5 = i10;
                }
                String string2 = sbH.toString();
                w1.i.d(string2, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb2 = new StringBuilder("Error while pushing ");
                sb2.append(zVar);
                sb2.append(". Not all arguments were provided. Missing ");
                AbstractC0026n.o(sb2, i6, " int arguments (", string, ") and ");
                AbstractC0026n.p(sb2, i9, " object arguments (", string2, ").");
                throw null;
            }
            this.f617g = 0;
        }
        W0 w2 = this.f618h;
        if (w2.f426d.isEmpty()) {
            return;
        }
        C0051a c0051a2 = this.f613b;
        ArrayList arrayList = w2.f426d;
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i11] = arrayList.get(i11);
        }
        c0051a2.getClass();
        if (size != 0) {
            f fVar = f.f627c;
            C c3 = c0051a2.f611a;
            c3.g0(fVar);
            p028k1.w.P(c3, 0, objArr);
            int i12 = c3.f609g;
            int i13 = fVar.f598a;
            int iZ2 = C.Z(c3, i13);
            int i14 = fVar.f599b;
            if (i12 != iZ2 || c3.f610h != C.Z(c3, i14)) {
                StringBuilder sb3 = new StringBuilder();
                int i15 = 0;
                for (int i16 = 0; i16 < i13; i16++) {
                    if (((1 << i16) & c3.f609g) != 0) {
                        if (i15 > 0) {
                            sb3.append(", ");
                        }
                        sb3.append(fVar.b(i16));
                        i15++;
                    }
                }
                String string3 = sb3.toString();
                StringBuilder sbH2 = AbstractC0026n.h(string3, "StringBuilder().apply(builderAction).toString()");
                int i17 = 0;
                int i18 = 0;
                while (i17 < i14) {
                    int i19 = i14;
                    if (((1 << i17) & c3.f610h) != 0) {
                        if (i15 > 0) {
                            sbH2.append(", ");
                        }
                        sbH2.append(fVar.c(i17));
                        i18++;
                    }
                    i17++;
                    i14 = i19;
                }
                String string4 = sbH2.toString();
                w1.i.d(string4, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb4 = new StringBuilder("Error while pushing ");
                sb4.append(fVar);
                sb4.append(". Not all arguments were provided. Missing ");
                AbstractC0026n.o(sb4, i15, " int arguments (", string3, ") and ");
                AbstractC0026n.p(sb4, i18, " object arguments (", string4, ").");
                throw null;
            }
        }
        arrayList.clear();
    }

    public final void c() {
        int i2 = this.f622l;
        if (i2 > 0) {
            int i3 = this.f619i;
            if (i3 >= 0) {
                b();
                C0051a c0051a = this.f613b;
                c0051a.getClass();
                s sVar = s.f643c;
                C c2 = c0051a.f611a;
                c2.g0(sVar);
                p028k1.w.O(c2, 0, i3);
                p028k1.w.O(c2, 1, i2);
                int i4 = c2.f609g;
                int i5 = sVar.f598a;
                int iZ = C.Z(c2, i5);
                int i6 = sVar.f599b;
                if (i4 != iZ || c2.f610h != C.Z(c2, i6)) {
                    StringBuilder sb = new StringBuilder();
                    int i7 = 0;
                    for (int i8 = 0; i8 < i5; i8++) {
                        if (((1 << i8) & c2.f609g) != 0) {
                            if (i7 > 0) {
                                sb.append(", ");
                            }
                            sb.append(sVar.b(i8));
                            i7++;
                        }
                    }
                    String string = sb.toString();
                    StringBuilder sbH = AbstractC0026n.h(string, "StringBuilder().apply(builderAction).toString()");
                    int i9 = 0;
                    int i10 = 0;
                    while (i10 < i6) {
                        int i11 = i6;
                        if (((1 << i10) & c2.f610h) != 0) {
                            if (i7 > 0) {
                                sbH.append(", ");
                            }
                            sbH.append(sVar.c(i10));
                            i9++;
                        }
                        i10++;
                        i6 = i11;
                    }
                    String string2 = sbH.toString();
                    w1.i.d(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb2 = new StringBuilder("Error while pushing ");
                    sb2.append(sVar);
                    sb2.append(". Not all arguments were provided. Missing ");
                    AbstractC0026n.o(sb2, i7, " int arguments (", string, ") and ");
                    AbstractC0026n.p(sb2, i9, " object arguments (", string2, ").");
                    throw null;
                }
                this.f619i = -1;
            } else {
                int i12 = this.f621k;
                int i13 = this.f620j;
                b();
                C0051a c0051a2 = this.f613b;
                c0051a2.getClass();
                p pVar = p.f640c;
                C c3 = c0051a2.f611a;
                c3.g0(pVar);
                p028k1.w.O(c3, 1, i12);
                p028k1.w.O(c3, 0, i13);
                p028k1.w.O(c3, 2, i2);
                int i14 = c3.f609g;
                int i15 = pVar.f598a;
                int iZ2 = C.Z(c3, i15);
                int i16 = pVar.f599b;
                if (i14 != iZ2 || c3.f610h != C.Z(c3, i16)) {
                    StringBuilder sb3 = new StringBuilder();
                    int i17 = 0;
                    for (int i18 = 0; i18 < i15; i18++) {
                        if (((1 << i18) & c3.f609g) != 0) {
                            if (i17 > 0) {
                                sb3.append(", ");
                            }
                            sb3.append(pVar.b(i18));
                            i17++;
                        }
                    }
                    String string3 = sb3.toString();
                    StringBuilder sbH2 = AbstractC0026n.h(string3, "StringBuilder().apply(builderAction).toString()");
                    int i19 = 0;
                    int i20 = 0;
                    while (i19 < i16) {
                        int i21 = i16;
                        if (((1 << i19) & c3.f610h) != 0) {
                            if (i17 > 0) {
                                sbH2.append(", ");
                            }
                            sbH2.append(pVar.c(i19));
                            i20++;
                        }
                        i19++;
                        i16 = i21;
                    }
                    String string4 = sbH2.toString();
                    w1.i.d(string4, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb4 = new StringBuilder("Error while pushing ");
                    sb4.append(pVar);
                    sb4.append(". Not all arguments were provided. Missing ");
                    AbstractC0026n.o(sb4, i17, " int arguments (", string3, ") and ");
                    AbstractC0026n.p(sb4, i20, " object arguments (", string4, ").");
                    throw null;
                }
                this.f620j = -1;
                this.f621k = -1;
            }
            this.f622l = 0;
        }
    }

    public final void d(boolean z2) {
        C.r rVar = this.f612a;
        int i2 = z2 ? rVar.f497D.f353i : rVar.f497D.f351g;
        int i3 = i2 - this.f;
        if (!(i3 >= 0)) {
            C0006d.s("Tried to seek backward");
            throw null;
        }
        if (i3 > 0) {
            C0051a c0051a = this.f613b;
            c0051a.getClass();
            d dVar = d.f625c;
            C c2 = c0051a.f611a;
            c2.g0(dVar);
            p028k1.w.O(c2, 0, i3);
            int i4 = c2.f609g;
            int i5 = dVar.f598a;
            int iZ = C.Z(c2, i5);
            int i6 = dVar.f599b;
            if (i4 == iZ && c2.f610h == C.Z(c2, i6)) {
                this.f = i2;
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i7 = 0;
            for (int i8 = 0; i8 < i5; i8++) {
                if (((1 << i8) & c2.f609g) != 0) {
                    if (i7 > 0) {
                        sb.append(", ");
                    }
                    sb.append(dVar.b(i8));
                    i7++;
                }
            }
            String string = sb.toString();
            StringBuilder sbH = AbstractC0026n.h(string, "StringBuilder().apply(builderAction).toString()");
            int i9 = 0;
            for (int i10 = 0; i10 < i6; i10++) {
                if (((1 << i10) & c2.f610h) != 0) {
                    if (i7 > 0) {
                        sbH.append(", ");
                    }
                    sbH.append(dVar.c(i10));
                    i9++;
                }
            }
            String string2 = sbH.toString();
            w1.i.d(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(dVar);
            sb2.append(". Not all arguments were provided. Missing ");
            AbstractC0026n.o(sb2, i7, " int arguments (", string, ") and ");
            AbstractC0026n.p(sb2, i9, " object arguments (", string2, ").");
            throw null;
        }
    }

    public final void e(int i2, int i3) {
        if (i3 > 0) {
            if (!(i2 >= 0)) {
                C0006d.s("Invalid remove index " + i2);
                throw null;
            }
            if (this.f619i == i2) {
                this.f622l += i3;
                return;
            }
            c();
            this.f619i = i2;
            this.f622l = i3;
        }
    }
}
