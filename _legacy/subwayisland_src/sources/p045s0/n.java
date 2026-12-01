package p045s0;

import C.AbstractC0026n;
import E1.i;
import android.text.Layout;
import android.text.TextUtils;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.List;
import p028k1.t;
import p028k1.w;
import p032m1.b;
import p047t0.j;
import p055x0.d;

/* JADX INFO: loaded from: classes.dex */
public final class n implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f4774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f4776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f4777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f4778e;

    public n(Layout layout) {
        this.f4775b = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iL0 = i.l0(((Layout) this.f4775b).getText(), '\n', length, false, 4);
            length = iL0 < 0 ? ((Layout) this.f4775b).getText().length() : iL0 + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < ((Layout) this.f4775b).getText().length());
        this.f4774a = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add(null);
        }
        this.f4776c = arrayList2;
        this.f4777d = new boolean[this.f4774a.size()];
        this.f4774a.size();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [j1.d, java.lang.Object] */
    @Override // p045s0.q
    public float a() {
        return ((Number) this.f4777d.getValue()).floatValue();
    }

    @Override // p045s0.q
    public boolean b() {
        ArrayList arrayList = this.f4774a;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((p) arrayList.get(i2)).f4785a.b()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [j1.d, java.lang.Object] */
    @Override // p045s0.q
    public float c() {
        return ((Number) this.f4778e.getValue()).floatValue();
    }

    public float d(int i2, boolean z2) {
        Layout layout = (Layout) this.f4775b;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i2));
        if (i2 > lineEnd) {
            i2 = lineEnd;
        }
        return z2 ? layout.getPrimaryHorizontal(i2) : layout.getSecondaryHorizontal(i2);
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0225  */
    /* JADX WARN: Code duplicated, block: B:141:0x022f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0183  */
    /* JADX WARN: Code duplicated, block: B:90:0x0189  */
    /* JADX WARN: Code duplicated, block: B:91:0x018c  */
    public float e(int i2, boolean z2, boolean z3) {
        int lineForOffset;
        int i3;
        int i4;
        boolean z4;
        Bidi bidi;
        char[] cArr;
        boolean z5;
        boolean z6;
        int i5;
        int iF;
        int i6;
        int i7;
        boolean z7;
        if (!z3) {
            return d(i2, z2);
        }
        Layout layout = (Layout) this.f4775b;
        if (i2 <= 0) {
            lineForOffset = 0;
        } else {
            if (i2 >= layout.getText().length()) {
                lineForOffset = layout.getLineCount();
            } else {
                lineForOffset = layout.getLineForOffset(i2);
                int lineStart = layout.getLineStart(lineForOffset);
                int lineEnd = layout.getLineEnd(lineForOffset);
                if (lineStart == i2 || lineEnd == i2) {
                    if (lineStart == i2) {
                        if (z3) {
                        }
                    } else if (!z3) {
                        lineForOffset++;
                    }
                }
            }
            lineForOffset--;
        }
        int lineStart2 = layout.getLineStart(lineForOffset);
        int lineEnd2 = layout.getLineEnd(lineForOffset);
        if (i2 != lineStart2 && i2 != lineEnd2) {
            return d(i2, z2);
        }
        if (i2 == 0 || i2 == layout.getText().length()) {
            return d(i2, z2);
        }
        ArrayList arrayList = this.f4774a;
        Integer numValueOf = Integer.valueOf(i2);
        int size = arrayList.size();
        w1.i.e(arrayList, "<this>");
        int size2 = arrayList.size();
        if (size < 0) {
            throw new IllegalArgumentException(AbstractC0026n.f("fromIndex (0) is greater than toIndex (", size, ")."));
        }
        if (size > size2) {
            throw new IndexOutOfBoundsException("toIndex (" + size + ") is greater than size (" + size2 + ").");
        }
        int i8 = size - 1;
        int i9 = 0;
        while (true) {
            if (i9 > i8) {
                i3 = -(i9 + 1);
                break;
            }
            i3 = (i9 + i8) >>> 1;
            int iF2 = b.f((Comparable) arrayList.get(i3), numValueOf);
            if (iF2 >= 0) {
                if (iF2 <= 0) {
                    break;
                }
                i8 = i3 - 1;
            } else {
                i9 = i3 + 1;
            }
        }
        int i10 = i3 < 0 ? -(i3 + 1) : i3 + 1;
        if (z3 && i10 > 0) {
            int i11 = i10 - 1;
            if (i2 == ((Number) arrayList.get(i11)).intValue()) {
                i10 = i11;
            }
        }
        boolean z8 = layout.getParagraphDirection(layout.getLineForOffset(i10 == 0 ? 0 : ((Number) arrayList.get(i10 + (-1))).intValue())) == -1;
        int iF3 = f(lineEnd2, lineStart2);
        int iIntValue = i10 == 0 ? 0 : ((Number) arrayList.get(i10 - 1)).intValue();
        int i12 = lineStart2 - iIntValue;
        int i13 = iF3 - iIntValue;
        boolean[] zArr = (boolean[]) this.f4777d;
        boolean z9 = zArr[i10];
        ArrayList arrayList2 = (ArrayList) this.f4776c;
        if (z9) {
            bidi = (Bidi) arrayList2.get(i10);
            i4 = -1;
        } else {
            int iIntValue2 = i10 == 0 ? 0 : ((Number) arrayList.get(i10 - 1)).intValue();
            int iIntValue3 = ((Number) arrayList.get(i10)).intValue();
            int i14 = iIntValue3 - iIntValue2;
            char[] cArr2 = (char[]) this.f4778e;
            if (cArr2 == null || cArr2.length < i14) {
                cArr2 = new char[i14];
            }
            TextUtils.getChars(layout.getText(), iIntValue2, iIntValue3, cArr2, 0);
            if (Bidi.requiresBidi(cArr2, 0, i14)) {
                int iIntValue4 = i10 == 0 ? 0 : ((Number) arrayList.get(i10 - 1)).intValue();
                i4 = -1;
                bidi = new Bidi(cArr2, 0, null, 0, i14, layout.getParagraphDirection(layout.getLineForOffset(iIntValue4)) == -1 ? 1 : 0);
                z4 = true;
                if (bidi.getRunCount() == 1) {
                }
                arrayList2.set(i10, bidi);
                zArr[i10] = z4;
                if (bidi != null) {
                    cArr = (char[]) this.f4778e;
                    if (cArr2 == cArr) {
                        cArr2 = null;
                    } else {
                        cArr2 = cArr;
                    }
                }
                this.f4778e = cArr2;
            } else {
                i4 = -1;
                z4 = true;
            }
            bidi = null;
            arrayList2.set(i10, bidi);
            zArr[i10] = z4;
            if (bidi != null) {
                cArr = (char[]) this.f4778e;
                if (cArr2 == cArr) {
                    cArr2 = null;
                } else {
                    cArr2 = cArr;
                }
            }
            this.f4778e = cArr2;
        }
        Bidi bidiCreateLineBidi = bidi != null ? bidi.createLineBidi(i12, i13) : null;
        if (bidiCreateLineBidi == null) {
            z5 = true;
        } else {
            if (bidiCreateLineBidi.getRunCount() != 1) {
                int runCount = bidiCreateLineBidi.getRunCount();
                j[] jVarArr = new j[runCount];
                for (int i15 = 0; i15 < runCount; i15++) {
                    jVarArr[i15] = new j(bidiCreateLineBidi.getRunStart(i15) + lineStart2, bidiCreateLineBidi.getRunLimit(i15) + lineStart2, bidiCreateLineBidi.getRunLevel(i15) % 2 == 1);
                }
                int runCount2 = bidiCreateLineBidi.getRunCount();
                byte[] bArr = new byte[runCount2];
                for (int i16 = 0; i16 < runCount2; i16++) {
                    bArr[i16] = (byte) bidiCreateLineBidi.getRunLevel(i16);
                }
                boolean z10 = false;
                Bidi.reorderVisually(bArr, 0, jVarArr, 0, runCount);
                if (i2 != lineStart2) {
                    boolean z11 = z8;
                    if (i2 > iF3) {
                        i5 = lineForOffset;
                        iF = f(i2, lineStart2);
                    } else {
                        i5 = lineForOffset;
                        iF = i2;
                    }
                    int i17 = 0;
                    while (true) {
                        if (i17 >= runCount) {
                            i6 = i4;
                            break;
                        }
                        if (jVarArr[i17].f4891b == iF) {
                            i6 = i17;
                            break;
                        }
                        i17++;
                    }
                    j jVar = jVarArr[i6];
                    if (z2 || z11 == jVar.f4892c) {
                        z10 = z11;
                    } else if (!z11) {
                        z10 = true;
                    }
                    if (i6 == 0 && z10) {
                        return layout.getLineLeft(i5);
                    }
                    if (i6 != runCount - 1 || z10) {
                        return z10 ? layout.getPrimaryHorizontal(jVarArr[i6 - 1].f4891b) : layout.getPrimaryHorizontal(jVarArr[i6 + 1].f4891b);
                    }
                    return layout.getLineRight(i5);
                }
                int i18 = 0;
                while (true) {
                    if (i18 >= runCount) {
                        i7 = i4;
                        break;
                    }
                    if (jVarArr[i18].f4890a == i2) {
                        i7 = i18;
                        break;
                    }
                    i18++;
                }
                j jVar2 = jVarArr[i7];
                if (!z2) {
                    z7 = z8;
                    if (z7 != jVar2.f4892c) {
                        z10 = z7;
                    }
                    if (i7 != 0 && z10) {
                        return layout.getLineLeft(lineForOffset);
                    }
                    int i19 = lineForOffset;
                    if (i7 == runCount - 1 || z10) {
                        return z10 ? layout.getPrimaryHorizontal(jVarArr[i7 - 1].f4890a) : layout.getPrimaryHorizontal(jVarArr[i7 + 1].f4890a);
                    }
                    return layout.getLineRight(i19);
                }
                z7 = z8;
                if (!z7) {
                    z10 = true;
                }
                if (i7 != 0) {
                }
                int i110 = lineForOffset;
                if (i7 == runCount - 1) {
                }
                if (z10) {
                }
            }
            z5 = true;
        }
        boolean zIsRtlCharAt = layout.isRtlCharAt(lineStart2);
        if (z2 || z8 == zIsRtlCharAt) {
            z6 = z8 == 0 ? z5 : false;
        }
        if (i2 == lineStart2 ? z6 : !z6 ? z5 : false) {
            z6 = z8;
            return layout.getLineLeft(lineForOffset);
        }
        z6 = z8;
        return layout.getLineRight(lineForOffset);
    }

    public int f(int i2, int i3) {
        while (i2 > i3) {
            char cCharAt = ((Layout) this.f4775b).getText().charAt(i2 - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760 && ((w1.i.f(cCharAt, 8192) < 0 || w1.i.f(cCharAt, 8202) > 0 || cCharAt == 8199) && cCharAt != 8287 && cCharAt != 12288)) {
                break;
            }
            i2--;
        }
        return i2;
    }

    public n(C0325e c0325e, F f, List list, E0.b bVar, d dVar) {
        r rVar;
        String strSubstring;
        int i2;
        int i3;
        C0325e c0325e2 = c0325e;
        this.f4775b = c0325e2;
        this.f4776c = list;
        this.f4777d = w.F(new m(this, 1));
        this.f4778e = w.F(new m(this, 0));
        int i4 = AbstractC0326f.f4751a;
        int length = c0325e2.f4747a.length();
        List list2 = c0325e2.f4749c;
        list2 = list2 == null ? t.f3712d : list2;
        ArrayList arrayList = new ArrayList();
        int size = list2.size();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            rVar = f.f4726b;
            if (i5 >= size) {
                break;
            }
            C0324d c0324d = (C0324d) list2.get(i5);
            r rVar2 = (r) c0324d.f4743a;
            int i7 = c0324d.f4744b;
            if (i7 != i6) {
                arrayList.add(new C0324d(i6, i7, rVar));
            }
            r rVarA = rVar.a(rVar2);
            int i8 = c0324d.f4745c;
            arrayList.add(new C0324d(i7, i8, rVarA));
            i5++;
            i6 = i8;
        }
        if (i6 != length) {
            arrayList.add(new C0324d(i6, length, rVar));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new C0324d(0, 0, rVar));
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        int i9 = 0;
        while (i9 < size2) {
            C0324d c0324d2 = (C0324d) arrayList.get(i9);
            int i10 = c0324d2.f4744b;
            int i11 = c0324d2.f4745c;
            if (i10 != i11) {
                strSubstring = c0325e2.f4747a.substring(i10, i11);
                w1.i.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
                strSubstring = "";
            }
            C0325e c0325e3 = new C0325e(strSubstring, AbstractC0326f.b(c0325e2, i10, i11), null, null);
            r rVar3 = (r) c0324d2.f4743a;
            if (D0.i.a(rVar3.f4789b, Integer.MIN_VALUE)) {
                rVar3 = new r(rVar3.f4788a, rVar.f4789b, rVar3.f4790c, rVar3.f4791d, rVar3.f4792e, rVar3.f, rVar3.f4793g, rVar3.f4794h, rVar3.f4795i);
            }
            F f2 = new F(f.f4725a, rVar.a(rVar3));
            List listA = c0325e3.a();
            List list3 = this.f4776c;
            ArrayList arrayList3 = new ArrayList(list3.size());
            int size3 = list3.size();
            int i12 = 0;
            while (true) {
                i2 = c0324d2.f4744b;
                if (i12 >= size3) {
                    break;
                }
                Object obj = list3.get(i12);
                C0324d c0324d3 = (C0324d) obj;
                if (AbstractC0326f.c(i2, i11, c0324d3.f4744b, c0324d3.f4745c)) {
                    arrayList3.add(obj);
                }
                i12++;
            }
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int size4 = arrayList3.size();
            for (int i13 = 0; i13 < size4; i13++) {
                C0324d c0324d4 = (C0324d) arrayList3.get(i13);
                int i14 = c0324d4.f4744b;
                if (i2 <= i14 && (i3 = c0324d4.f4745c) <= i11) {
                    arrayList4.add(new C0324d(i14 - i2, i3 - i2, c0324d4.f4743a));
                } else {
                    throw new IllegalArgumentException("placeholder can not overlap with paragraph.");
                }
            }
            p pVar = new p(new A0.d(strSubstring, f2, listA, arrayList4, dVar, bVar), i2, i11);
            arrayList2 = arrayList2;
            arrayList2.add(pVar);
            i9++;
            arrayList = arrayList;
            size2 = size2;
            c0325e2 = c0325e;
        }
        this.f4774a = arrayList2;
    }
}
