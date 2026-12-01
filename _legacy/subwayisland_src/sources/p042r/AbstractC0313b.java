package p042r;

import C.AbstractC0026n;
import C.C0006d;
import C.InterfaceC0038t0;
import C.r;
import O.a;
import O.o;
import java.util.List;
import p004b0.c;
import p018h0.m;
import p018h0.p;
import p018h0.v;
import p024j0.C0169d;
import p024j0.C0170e;
import p024j0.C0175j;
import p024j0.InterfaceC0171f;
import w1.i;

/* JADX INFO: renamed from: r.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0313b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0312a f4622a = new C0312a(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0312a f4623b = new C0312a(1);

    public static final void a(r rVar, o oVar) {
        l lVar = l.f4637c;
        int i2 = rVar.f507N;
        o oVarD = a.d(rVar, oVar);
        InterfaceC0038t0 interfaceC0038t0M = rVar.m();
        InterfaceC0171f.f3196c.getClass();
        C0175j c0175j = C0170e.f3192b;
        A0.o oVar2 = rVar.f508a;
        rVar.S();
        if (rVar.f506M) {
            rVar.l(c0175j);
        } else {
            rVar.b0();
        }
        C0006d.L(rVar, lVar, C0170e.f3195e);
        C0006d.L(rVar, interfaceC0038t0M, C0170e.f3194d);
        C0006d.L(rVar, oVarD, C0170e.f3193c);
        C0169d c0169d = C0170e.f;
        if (rVar.f506M || !i.a(rVar.H(), Integer.valueOf(i2))) {
            AbstractC0026n.k(i2, rVar, i2, c0169d);
        }
        rVar.q(true);
    }

    public static final B b(m mVar) {
        Object objH = mVar.H();
        if (objH instanceof B) {
            return (B) objH;
        }
        return null;
    }

    public static final float c(B b2) {
        if (b2 != null) {
            return b2.f4601a;
        }
        return 0.0f;
    }

    public static p018h0.o d(A a2, int i2, int i3, int i4, int i5, int i6, p pVar, List list, v[] vVarArr, int i7) throws Throwable {
        int i8;
        int[] iArr;
        String str;
        float f;
        String str2;
        String str3;
        String str4;
        long j2;
        int i9;
        int i10;
        A a3;
        int i11;
        int i12;
        int iS;
        int i13;
        long j3;
        boolean z2;
        int i14 = i7;
        long j4 = i6;
        int[] iArr2 = new int[i14];
        float f2 = 0.0f;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int iMin = 0;
        int i18 = 0;
        while (i15 < i14) {
            m mVar = (m) list.get(i15);
            float fC = c(b(mVar));
            if (fC > 0.0f) {
                f2 += fC;
                i16++;
                j4 = j4;
            } else {
                int i19 = i4 - i17;
                v vVarF = vVarArr[i15];
                if (vVarF == null) {
                    vVarF = mVar.f(a2.h(0, i4 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i19 < 0 ? 0 : i19, i5, false));
                } else {
                    j4 = j4;
                }
                v vVar = vVarF;
                int iJ = a2.j(vVar);
                int i20 = a2.i(vVar);
                iArr2[i15] = iJ;
                int i21 = i19 - iJ;
                if (i21 < 0) {
                    i21 = 0;
                }
                iMin = Math.min(i6, i21);
                i17 += iJ + iMin;
                int iMax = Math.max(i18, i20);
                vVarArr[i15] = vVar;
                i18 = iMax;
            }
            i15++;
            i14 = i7;
            j4 = j4;
        }
        long j5 = j4;
        int i22 = i18;
        if (i16 == 0) {
            i12 = i17 - iMin;
            i9 = i2;
            a3 = a2;
            i10 = i22;
            iArr = iArr2;
            i11 = 0;
            iS = 0;
        } else {
            int i23 = i4 != Integer.MAX_VALUE ? i4 : i2;
            long j6 = j5 * ((long) (i16 - 1));
            long j7 = ((long) (i23 - i17)) - j6;
            if (j7 < 0) {
                j7 = 0;
            }
            float f3 = j7 / f2;
            long jRound = j7;
            int i24 = 0;
            while (true) {
                i8 = i22;
                iArr = iArr2;
                str = "weightedSize ";
                f = f2;
                str2 = "weightChildrenCount ";
                str3 = "totalWeight ";
                str4 = "arrangementSpacingPx ";
                j2 = j7;
                if (i24 >= i7) {
                    break;
                }
                float fC2 = c(b((m) list.get(i24)));
                long j8 = j6;
                float f4 = f3 * fC2;
                try {
                    jRound -= (long) Math.round(f4);
                    i24++;
                    i22 = i8;
                    iArr2 = iArr;
                    f2 = f;
                    j7 = j2;
                    j6 = j8;
                } catch (IllegalArgumentException e2) {
                    throw new IllegalArgumentException("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/297974033 mainAxisMax " + i4 + "mainAxisMin " + i2 + "targetSpace " + i23 + "arrangementSpacingPx " + j5 + "weightChildrenCount " + i16 + "fixedSpace " + i17 + "arrangementSpacingTotal " + j8 + "remainingToTarget " + j2 + str3 + f + "weightUnitSpace " + f3 + "itemWeight " + fC2 + str + f4).initCause(e2);
                }
            }
            i9 = i2;
            long j9 = j6;
            long j10 = j5;
            String str5 = "weightUnitSpace ";
            long j11 = j2;
            String str6 = "remainingToTarget ";
            String str7 = "fixedSpace ";
            int i25 = i17;
            int i26 = 0;
            int i27 = 0;
            String str8 = "arrangementSpacingTotal ";
            i10 = i8;
            while (i26 < i7) {
                if (vVarArr[i26] == null) {
                    m mVar2 = (m) list.get(i26);
                    B b2 = b(mVar2);
                    int i28 = i16;
                    float fC3 = c(b2);
                    if (fC3 <= 0.0f) {
                        throw new IllegalStateException("All weights <= 0 should have placeables");
                    }
                    String str9 = str2;
                    int iSignum = Long.signum(jRound);
                    long j12 = j10;
                    jRound -= (long) iSignum;
                    float f5 = f3 * fC3;
                    int iMax2 = Math.max(0, Math.round(f5) + iSignum);
                    if (b2 != null) {
                        try {
                            z2 = b2.f4602b;
                        } catch (IllegalArgumentException e3) {
                            e = e3;
                            f3 = f3;
                            str4 = str4;
                            fC3 = fC3;
                            str6 = str6;
                            throw new IllegalArgumentException("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax " + i4 + "mainAxisMin " + i9 + "targetSpace " + i23 + str4 + j12 + str9 + i28 + str7 + i25 + str8 + j9 + str6 + j11 + str3 + f + str5 + f3 + "weight " + fC3 + str + f5 + "crossAxisDesiredSize nullremainderUnit " + iSignum + "childMainAxisSize " + iMax2).initCause(e);
                        }
                    } else {
                        z2 = true;
                    }
                    try {
                        v vVarF2 = mVar2.f(a2.h((!z2 || iMax2 == Integer.MAX_VALUE) ? 0 : iMax2, iMax2, i5, true));
                        int iJ2 = a2.j(vVarF2);
                        int i29 = a2.i(vVarF2);
                        iArr[i26] = iJ2;
                        i27 += iJ2;
                        int iMax3 = Math.max(i10, i29);
                        vVarArr[i26] = vVarF2;
                        i10 = iMax3;
                        i13 = i28;
                        str2 = str9;
                        j3 = j12;
                        str4 = str4;
                    } catch (IllegalArgumentException e4) {
                        e = e4;
                        throw new IllegalArgumentException("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax " + i4 + "mainAxisMin " + i9 + "targetSpace " + i23 + str4 + j12 + str9 + i28 + str7 + i25 + str8 + j9 + str6 + j11 + str3 + f + str5 + f3 + "weight " + fC3 + str + f5 + "crossAxisDesiredSize nullremainderUnit " + iSignum + "childMainAxisSize " + iMax2).initCause(e);
                    }
                } else {
                    i13 = i16;
                    str6 = str6;
                    j3 = j10;
                }
                i26++;
                i16 = i13;
                j9 = j9;
                j11 = j11;
                str = str;
                str5 = str5;
                str3 = str3;
                str7 = str7;
                f = f;
                j10 = j3;
                str6 = str6;
                i25 = i25;
                f3 = f3;
                str8 = str8;
            }
            a3 = a2;
            int i30 = i25;
            i11 = 0;
            i12 = i30;
            iS = c.s((int) (((long) i27) + j9), 0, i4 - i30);
        }
        int i31 = iS + i12;
        if (i31 < 0) {
            i31 = i11;
        }
        int iMax4 = Math.max(i31, i9);
        int iMax5 = Math.max(i10, Math.max(i3, i11));
        int[] iArr3 = new int[i7];
        for (int i32 = i11; i32 < i7; i32++) {
            iArr3[i32] = i11;
        }
        a3.d(iMax4, pVar, iArr, iArr3);
        return a2.b(vVarArr, pVar, iArr3, iMax4, iMax5);
    }
}
