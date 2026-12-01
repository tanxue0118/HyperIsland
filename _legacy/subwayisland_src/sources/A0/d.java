package A0;

import C.C0035s;
import C.X0;
import V.AbstractC0106m;
import V.G;
import V.H;
import V.K;
import V0.u;
import V0.v;
import android.graphics.Typeface;
import android.os.LocaleList;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.ScaleXSpan;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import p045s0.AbstractC0326f;
import p045s0.C0324d;
import p045s0.F;
import p045s0.q;
import p045s0.z;
import p055x0.r;
import p055x0.t;

/* JADX INFO: loaded from: classes.dex */
public final class d implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F f10b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f11c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f12d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p055x0.d f13e;
    public final E0.b f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f14g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CharSequence f15h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p047t0.k f16i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public o f17j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f18k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f19l;

    /* JADX WARN: Code duplicated, block: B:11:0x0072  */
    /* JADX WARN: Code duplicated, block: B:14:0x007b  */
    /* JADX WARN: Code duplicated, block: B:244:0x0448  */
    /* JADX WARN: Code duplicated, block: B:256:0x046b  */
    /* JADX WARN: Code duplicated, block: B:297:0x0526  */
    /* JADX WARN: Code duplicated, block: B:337:0x05ff  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v71, types: [A0.o, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public d(String str, F f, List list, List list2, p055x0.d dVar, E0.b bVar) {
        Locale locale;
        int i2;
        ?? r2;
        float fD;
        float fC;
        ArrayList arrayList;
        Integer[] numArr;
        z zVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        long j2;
        float fC2;
        int length;
        ?? r3;
        ?? r4;
        v vVar;
        int iMax;
        int iMin;
        u[] uVarArr;
        int i9;
        C0324d c0324d;
        p059z0.b bVar2;
        Typeface typeface;
        this.f9a = str;
        this.f10b = f;
        List list3 = list;
        this.f11c = list3;
        this.f12d = list2;
        this.f13e = dVar;
        this.f = bVar;
        float fC3 = bVar.c();
        f fVar = new f(1);
        ((TextPaint) fVar).density = fC3;
        fVar.f23b = D0.h.f664b;
        fVar.f24c = 3;
        fVar.f25d = H.f1721d;
        this.f14g = fVar;
        p045s0.u uVar = f.f4727c;
        i iVar = k.f35a;
        i iVar2 = k.f35a;
        X0 x0U = (X0) iVar2.f33e;
        if (x0U == null) {
            if (V0.h.f1798k != null) {
                x0U = iVar2.u();
                iVar2.f33e = x0U;
            } else {
                x0U = l.f36a;
            }
        }
        this.f18k = ((Boolean) x0U.getValue()).booleanValue();
        int i10 = f.f4726b.f4789b;
        p059z0.b bVar3 = f.f4725a.f4873k;
        if (D0.i.a(i10, 4)) {
            i2 = 2;
        } else if (D0.i.a(i10, 5)) {
            i2 = 3;
        } else if (D0.i.a(i10, 1)) {
            i2 = 0;
        } else if (D0.i.a(i10, 2)) {
            i2 = 1;
        } else {
            if (!(D0.i.a(i10, 3) ? true : D0.i.a(i10, Integer.MIN_VALUE))) {
                throw new IllegalStateException("Invalid TextDirection.");
            }
            int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale((bVar3 == null || (locale = ((p059z0.a) bVar3.f5701d.get(0)).f5700a) == null) ? Locale.getDefault() : locale);
            if (layoutDirectionFromLocale == 0 || layoutDirectionFromLocale != 1) {
                i2 = 2;
            } else {
                i2 = 3;
            }
        }
        this.f19l = i2;
        c cVar = new c(this);
        D0.n nVar = f.f4726b.f4795i;
        nVar = nVar == null ? D0.n.f675c : nVar;
        fVar.setFlags(nVar.f678b ? fVar.getFlags() | 128 : fVar.getFlags() & (-129));
        int i11 = nVar.f677a;
        if (i11 == 1) {
            fVar.setFlags(fVar.getFlags() | 64);
            fVar.setHinting(0);
        } else if (i11 == 2) {
            fVar.getFlags();
            fVar.setHinting(1);
        } else if (i11 == 3) {
            fVar.getFlags();
            fVar.setHinting(0);
        } else {
            fVar.getFlags();
        }
        z zVar2 = f.f4725a;
        boolean zIsEmpty = list.isEmpty();
        long jB = E0.l.b(zVar2.f4865b);
        boolean zA = E0.m.a(jB, 4294967296L);
        long j3 = zVar2.f4865b;
        if (zA) {
            fVar.setTextSize(bVar.d(j3));
        } else if (E0.m.a(jB, 8589934592L)) {
            fVar.setTextSize(E0.l.c(j3) * fVar.getTextSize());
        }
        r rVar = zVar2.f;
        if ((rVar == null && zVar2.f4867d == null && zVar2.f4866c == null) ? false : true) {
            p055x0.l lVar = zVar2.f4866c;
            lVar = lVar == null ? p055x0.l.f : lVar;
            p055x0.j jVar = zVar2.f4867d;
            int i12 = jVar != null ? jVar.f5367a : 0;
            p055x0.k kVar = zVar2.f4868e;
            t tVarB = ((p055x0.e) dVar).b(rVar, lVar, i12, kVar != null ? kVar.f5368a : 1);
            if (tVarB instanceof t) {
                Object obj = tVarB.f5386d;
                w1.i.c(obj, "null cannot be cast to non-null type android.graphics.Typeface");
                typeface = (Typeface) obj;
            } else {
                o oVar = new o(tVarB, this.f17j);
                this.f17j = oVar;
                Object obj2 = oVar.f42c;
                w1.i.c(obj2, "null cannot be cast to non-null type android.graphics.Typeface");
                typeface = (Typeface) obj2;
            }
            fVar.setTypeface(typeface);
        }
        p059z0.b bVar4 = zVar2.f4873k;
        if (bVar4 != null) {
            p059z0.b bVar5 = p059z0.b.f;
            o oVar2 = p059z0.c.f5703a;
            oVar2.getClass();
            LocaleList localeList = LocaleList.getDefault();
            synchronized (((n) oVar2.f42c)) {
                try {
                    bVar2 = (p059z0.b) oVar2.f41b;
                    if (bVar2 == null || localeList != ((LocaleList) oVar2.f40a)) {
                        int size = localeList.size();
                        ArrayList arrayList2 = new ArrayList(size);
                        for (int i13 = 0; i13 < size; i13++) {
                            arrayList2.add(new p059z0.a(localeList.get(i13)));
                        }
                        bVar2 = new p059z0.b(arrayList2);
                        oVar2.f40a = localeList;
                        oVar2.f41b = bVar2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!bVar4.equals(bVar2)) {
                B0.a.f258a.b(fVar, bVar4);
            }
        }
        String str2 = zVar2.f4869g;
        if (str2 != null && !str2.equals("")) {
            fVar.setFontFeatureSettings(str2);
        }
        D0.l lVar2 = zVar2.f4872j;
        if (lVar2 != null && !lVar2.equals(D0.l.f669c)) {
            fVar.setTextScaleX(fVar.getTextScaleX() * lVar2.f670a);
            fVar.setTextSkewX(fVar.getTextSkewX() + lVar2.f671b);
        }
        D0.k kVar2 = zVar2.f4864a;
        fVar.d(kVar2.a());
        fVar.c(kVar2.b(), 9205357640488583168L, kVar2.c());
        fVar.f(zVar2.f4876n);
        fVar.g(zVar2.f4875m);
        fVar.e(zVar2.f4877o);
        long j4 = zVar2.f4870h;
        if (E0.m.a(E0.l.b(j4), 4294967296L) && E0.l.c(j4) != 0.0f) {
            float textScaleX = fVar.getTextScaleX() * fVar.getTextSize();
            float fD2 = bVar.d(j4);
            if (textScaleX != 0.0f) {
                fVar.setLetterSpacing(fD2 / textScaleX);
            }
        } else if (E0.m.a(E0.l.b(j4), 8589934592L)) {
            fVar.setLetterSpacing(E0.l.c(j4));
        }
        boolean z2 = (zIsEmpty || !E0.m.a(E0.l.b(j4), 4294967296L) || E0.l.c(j4) == 0.0f) ? false : true;
        long j5 = V.q.f1774g;
        long j6 = zVar2.f4874l;
        boolean z3 = (V.q.c(j6, j5) || V.q.c(j6, V.q.f)) ? false : true;
        D0.a aVar = zVar2.f4871i;
        boolean z4 = (aVar == null || Float.compare(aVar.f651a, 0.0f) == 0) ? false : true;
        z zVar3 = (z2 || z3 || z4) ? new z(0L, 0L, (p055x0.l) null, (p055x0.j) null, (p055x0.k) null, (r) null, (String) null, z2 ? j4 : E0.l.f736c, z4 ? aVar : null, (D0.l) null, (p059z0.b) null, z3 ? j6 : j5, (D0.h) null, (H) null, 63103) : null;
        if (zVar3 != null) {
            int size2 = list.size() + 1;
            ArrayList arrayList3 = new ArrayList(size2);
            int i14 = 0;
            while (i14 < size2) {
                if (i14 == 0) {
                    c0324d = new C0324d(0, this.f9a.length(), zVar3);
                    i9 = 1;
                } else {
                    i9 = 1;
                    c0324d = (C0324d) this.f11c.get(i14 - 1);
                }
                arrayList3.add(c0324d);
                i14 += i9;
            }
            list3 = arrayList3;
        }
        ?? r5 = this.f9a;
        float textSize = this.f14g.getTextSize();
        F f2 = this.f10b;
        List list4 = this.f12d;
        E0.b bVar6 = this.f;
        boolean z5 = this.f18k;
        a aVar2 = b.f7a;
        if (!z5) {
            r2 = r5;
        } else if (V0.h.f1798k != null) {
            p045s0.u uVar2 = f2.f4727c;
            if (uVar2 != null) {
                p045s0.t tVar = uVar2.f4798a;
            }
            V0.h hVarA = V0.h.a();
            int length2 = r5.length();
            if (!(hVarA.b() == 1)) {
                throw new IllegalStateException("Not initialized yet");
            }
            if (length2 < 0) {
                throw new IllegalArgumentException("end cannot be negative");
            }
            if (!(length2 >= 0)) {
                throw new IllegalArgumentException("start should be <= than end");
            }
            if (!(r5.length() >= 0)) {
                throw new IllegalArgumentException("start should be < than charSequence length");
            }
            if (!(length2 <= r5.length())) {
                throw new IllegalArgumentException("end should be < than charSequence length");
            }
            if (r5.length() == 0 || length2 == 0) {
                r4 = r5;
            } else {
                ?? r7 = hVarA.f1803e.f1793b;
                r7.getClass();
                if (r5 instanceof Spannable) {
                    vVar = new v((Spannable) r5);
                } else if (!(r5 instanceof Spanned) || ((Spanned) r5).nextSpanTransition(-1, length2 + 1, u.class) > length2) {
                    vVar = null;
                } else {
                    vVar = new v();
                    vVar.f1844a = false;
                    vVar.f1845b = new SpannableString(r5);
                }
                if (vVar == null || (uVarArr = (u[]) vVar.f1845b.getSpans(0, length2, u.class)) == null || uVarArr.length <= 0) {
                    iMax = length2;
                    iMin = 0;
                } else {
                    int length3 = uVarArr.length;
                    iMax = length2;
                    int i15 = 0;
                    iMin = 0;
                    while (i15 < length3) {
                        int i16 = length3;
                        u uVar3 = uVarArr[i15];
                        u[] uVarArr2 = uVarArr;
                        int spanStart = vVar.f1845b.getSpanStart(uVar3);
                        int spanEnd = vVar.f1845b.getSpanEnd(uVar3);
                        if (spanStart != iMax) {
                            vVar.removeSpan(uVar3);
                        }
                        iMin = Math.min(spanStart, iMin);
                        iMax = Math.max(spanEnd, iMax);
                        i15++;
                        uVarArr = uVarArr2;
                        length3 = i16;
                    }
                }
                if (iMin == iMax || iMin >= r5.length()) {
                    r4 = r5;
                } else {
                    v vVar2 = (v) r7.m(r5, iMin, iMax, Integer.MAX_VALUE, false, new I1.i(vVar, 4, (n) r7.f40a));
                    if (vVar2 != null) {
                        r4 = vVar2.f1845b;
                    } else {
                        r4 = r5;
                    }
                }
            }
            w1.i.b(r4);
            r2 = r4;
        } else {
            r2 = r5;
        }
        if (!list3.isEmpty() || !list4.isEmpty() || !w1.i.a(f2.f4726b.f4791d, D0.m.f672c) || !p000a.a.B(f2.f4726b.f4790c)) {
            r3 = r2;
            Spannable spannableString = r2 instanceof Spannable ? (Spannable) r2 : new SpannableString(r2);
            if (w1.i.a(f2.f4725a.f4875m, D0.h.f665c)) {
                spannableString.setSpan(b.f7a, 0, r5.length(), 33);
            }
            p045s0.r rVar2 = f2.f4726b;
            D0.e eVar = rVar2.f;
            eVar = eVar == null ? D0.e.f658c : eVar;
            long j7 = rVar2.f4790c;
            long jB2 = E0.l.b(j7);
            if (E0.m.a(jB2, 4294967296L)) {
                if (bVar6.C() > 1.05d) {
                    fC = E0.l.c(j7) / E0.l.c(bVar6.G(textSize));
                    fD = fC * textSize;
                } else {
                    fD = bVar6.d(j7);
                }
            } else if (E0.m.a(jB2, 8589934592L)) {
                fC = E0.l.c(j7);
                fD = fC * textSize;
            } else {
                fD = Float.NaN;
            }
            float f3 = fD;
            if (!Float.isNaN(f3)) {
                if (spannableString.length() == 0) {
                    length = spannableString.length() + 1;
                } else {
                    if (spannableString.length() == 0) {
                        throw new NoSuchElementException("Char sequence is empty.");
                    }
                    if (spannableString.charAt(E1.i.i0(spannableString)) == '\n') {
                        length = spannableString.length() + 1;
                    } else {
                        length = spannableString.length();
                    }
                }
                int i17 = length;
                int i18 = eVar.f660b;
                spannableString.setSpan(new p051v0.g(f3, i17, (i18 & 1) > 0, (i18 & 16) > 0, eVar.f659a), 0, spannableString.length(), 33);
            }
            D0.m mVar = f2.f4726b.f4791d;
            if (mVar != null) {
                long jW = p000a.a.w(0);
                long j8 = mVar.f673a;
                boolean zA2 = E0.l.a(j8, jW);
                long j9 = mVar.f674b;
                if ((!zA2 || !E0.l.a(j9, p000a.a.w(0))) && !p000a.a.B(j8) && !p000a.a.B(j9)) {
                    long jB3 = E0.l.b(j8);
                    if (E0.m.a(jB3, 4294967296L)) {
                        fC2 = bVar6.d(j8);
                        j2 = 8589934592L;
                    } else {
                        j2 = 8589934592L;
                        fC2 = E0.m.a(jB3, 8589934592L) ? E0.l.c(j8) * textSize : 0.0f;
                    }
                    long jB4 = E0.l.b(j9);
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(E0.m.a(jB4, 4294967296L) ? bVar6.d(j9) : E0.m.a(jB4, j2) ? textSize * E0.l.c(j9) : 0.0f)), 0, spannableString.length(), 33);
                }
            }
            ArrayList arrayList4 = new ArrayList(list3.size());
            int size3 = list3.size();
            for (int i19 = 0; i19 < size3; i19++) {
                Object obj3 = list3.get(i19);
                Object obj4 = ((C0324d) obj3).f4743a;
                z zVar4 = (z) obj4;
                if (((zVar4.f == null && zVar4.f4867d == null && zVar4.f4866c == null) ? false : true) || ((z) obj4).f4868e != null) {
                    arrayList4.add(obj3);
                }
            }
            z zVar5 = f2.f4725a;
            r rVar3 = zVar5.f;
            z zVar6 = ((rVar3 != null || zVar5.f4867d != null || zVar5.f4866c != null) || zVar5.f4868e != null) ? new z(0L, 0L, zVar5.f4866c, zVar5.f4867d, zVar5.f4868e, rVar3, (String) null, 0L, (D0.a) null, (D0.l) null, (p059z0.b) null, 0L, (D0.h) null, (H) null, 65475) : null;
            B0.b bVar7 = new B0.b(spannableString, 0, cVar);
            if (arrayList4.size() > 1) {
                int size4 = arrayList4.size();
                int i20 = size4 * 2;
                Integer[] numArr2 = new Integer[i20];
                for (int i21 = 0; i21 < i20; i21++) {
                    numArr2[i21] = 0;
                }
                int size5 = arrayList4.size();
                for (int i22 = 0; i22 < size5; i22++) {
                    C0324d c0324d2 = (C0324d) arrayList4.get(i22);
                    numArr2[i22] = Integer.valueOf(c0324d2.f4744b);
                    numArr2[i22 + size4] = Integer.valueOf(c0324d2.f4745c);
                }
                Integer[] numArr3 = numArr2;
                if (numArr3.length > 1) {
                    Arrays.sort(numArr3);
                }
                if (i20 == 0) {
                    throw new NoSuchElementException("Array is empty.");
                }
                int iIntValue = numArr2[0].intValue();
                int i23 = 0;
                while (i23 < i20) {
                    Integer num = numArr2[i23];
                    int iIntValue2 = num.intValue();
                    if (iIntValue2 == iIntValue) {
                        arrayList = arrayList4;
                        numArr = numArr2;
                        zVar = zVar6;
                        i3 = 1;
                    } else {
                        int size6 = arrayList4.size();
                        z zVarC = zVar6;
                        int i24 = 0;
                        while (i24 < size6) {
                            ArrayList arrayList5 = arrayList4;
                            C0324d c0324d3 = (C0324d) arrayList4.get(i24);
                            Integer[] numArr4 = numArr2;
                            int i25 = c0324d3.f4744b;
                            z zVar7 = zVar6;
                            int i26 = c0324d3.f4745c;
                            if (i25 != i26 && AbstractC0326f.c(iIntValue, iIntValue2, i25, i26)) {
                                z zVar8 = (z) c0324d3.f4743a;
                                zVarC = zVarC != null ? zVarC.c(zVar8) : zVar8;
                            }
                            i24++;
                            arrayList4 = arrayList5;
                            zVar6 = zVar7;
                            numArr2 = numArr4;
                        }
                        arrayList = arrayList4;
                        numArr = numArr2;
                        zVar = zVar6;
                        i3 = 1;
                        if (zVarC != null) {
                            bVar7.f(zVarC, Integer.valueOf(iIntValue), num);
                        }
                        iIntValue = iIntValue2;
                    }
                    i23 += i3;
                    arrayList4 = arrayList;
                    zVar6 = zVar;
                    numArr2 = numArr;
                }
            } else if (!arrayList4.isEmpty()) {
                z zVar9 = (z) ((C0324d) arrayList4.get(0)).f4743a;
                bVar7.f(zVar6 != null ? zVar6.c(zVar9) : zVar9, Integer.valueOf(((C0324d) arrayList4.get(0)).f4744b), Integer.valueOf(((C0324d) arrayList4.get(0)).f4745c));
            }
            int size7 = list3.size();
            boolean z6 = false;
            for (int i27 = 0; i27 < size7; i27++) {
                C0324d c0324d4 = (C0324d) list3.get(i27);
                int i28 = c0324d4.f4744b;
                if (i28 >= 0 && i28 < spannableString.length() && (i6 = c0324d4.f4745c) > i28 && i6 <= spannableString.length()) {
                    z zVar10 = (z) c0324d4.f4743a;
                    D0.a aVar3 = zVar10.f4871i;
                    int i29 = c0324d4.f4744b;
                    int i30 = c0324d4.f4745c;
                    if (aVar3 != null) {
                        spannableString.setSpan(new p051v0.a(aVar3.f651a, 0), i29, i30, 33);
                    }
                    D0.k kVar3 = zVar10.f4864a;
                    p000a.a.N(spannableString, kVar3.a(), i29, i30);
                    AbstractC0106m abstractC0106mB = kVar3.b();
                    float fC4 = kVar3.c();
                    if (abstractC0106mB != null) {
                        if (abstractC0106mB instanceof K) {
                            p000a.a.N(spannableString, ((K) abstractC0106mB).f1742b, i29, i30);
                        } else {
                            spannableString.setSpan(new C0.b((G) abstractC0106mB, fC4), i29, i30, 33);
                        }
                    }
                    D0.h hVar = zVar10.f4875m;
                    if (hVar != null) {
                        int i31 = hVar.f666a;
                        spannableString.setSpan(new p051v0.j((i31 | 1) == i31, (i31 | 2) == i31), i29, i30, 33);
                    }
                    p000a.a.O(spannableString, zVar10.f4865b, bVar6, i29, i30);
                    String str3 = zVar10.f4869g;
                    if (str3 != null) {
                        p051v0.b bVar8 = new p051v0.b(0, str3);
                        i7 = 33;
                        spannableString.setSpan(bVar8, i29, i30, 33);
                    } else {
                        i7 = 33;
                    }
                    D0.l lVar3 = zVar10.f4872j;
                    if (lVar3 != null) {
                        spannableString.setSpan(new ScaleXSpan(lVar3.f670a), i29, i30, i7);
                        spannableString.setSpan(new p051v0.a(lVar3.f671b, 1), i29, i30, i7);
                    }
                    p059z0.b bVar9 = zVar10.f4873k;
                    if (bVar9 != null) {
                        spannableString.setSpan(B0.a.f258a.a(bVar9), i29, i30, i7);
                    }
                    long j10 = zVar10.f4874l;
                    if (j10 != 16) {
                        spannableString.setSpan(new BackgroundColorSpan(AbstractC0106m.z(j10)), i29, i30, 33);
                    }
                    H h2 = zVar10.f4876n;
                    if (h2 != null) {
                        int iZ = AbstractC0106m.z(h2.f1722a);
                        long j11 = h2.f1723b;
                        float fD3 = U.c.d(j11);
                        float fE = U.c.e(j11);
                        float f4 = h2.f1724c;
                        p051v0.i iVar3 = new p051v0.i(iZ, fD3, fE, f4 == 0.0f ? Float.MIN_VALUE : f4);
                        i8 = 33;
                        spannableString.setSpan(iVar3, i29, i30, 33);
                    } else {
                        i8 = 33;
                    }
                    X.c cVar2 = zVar10.f4877o;
                    if (cVar2 != null) {
                        spannableString.setSpan(new C0.a(cVar2), i29, i30, i8);
                    }
                    if (E0.m.a(E0.l.b(zVar10.f4870h), 4294967296L) || E0.m.a(E0.l.b(zVar10.f4870h), 8589934592L)) {
                        z6 = true;
                    }
                }
            }
            if (z6) {
                int size8 = list3.size();
                int i32 = 0;
                while (i32 < size8) {
                    C0324d c0324d5 = (C0324d) list3.get(i32);
                    int i33 = c0324d5.f4744b;
                    z zVar11 = (z) c0324d5.f4743a;
                    if (i33 >= 0 && i33 < spannableString.length() && (i5 = c0324d5.f4745c) > i33) {
                        if (i5 > spannableString.length()) {
                            i4 = 1;
                        } else {
                            long j12 = zVar11.f4870h;
                            long jB5 = E0.l.b(j12);
                            Object fVar2 = E0.m.a(jB5, 4294967296L) ? new p051v0.f(bVar6.d(j12)) : E0.m.a(jB5, 8589934592L) ? new p051v0.e(E0.l.c(j12)) : null;
                            if (fVar2 != null) {
                                spannableString.setSpan(fVar2, i33, i5, 33);
                            }
                        }
                        i32 += i4;
                    }
                    i4 = 1;
                    i32 += i4;
                }
            }
            r3 = spannableString;
            if (list4.size() > 0) {
                C0324d c0324d6 = (C0324d) list4.get(0);
                if (c0324d6.f4743a != null) {
                    throw new ClassCastException();
                }
                for (Object obj5 : spannableString.getSpans(c0324d6.f4744b, c0324d6.f4745c, u.class)) {
                    spannableString.removeSpan((u) obj5);
                }
                throw null;
            }
        }
        r3 = r2;
        this.f15h = r3;
        this.f16i = new p047t0.k(r3, this.f14g, this.f19l);
    }

    @Override // p045s0.q
    public final float a() {
        p047t0.k kVar = this.f16i;
        if (!Float.isNaN(kVar.f4897e)) {
            return kVar.f4897e;
        }
        TextPaint textPaint = kVar.f4894b;
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = kVar.f4893a;
        lineInstance.setText(new p047t0.h(charSequence, charSequence.length()));
        PriorityQueue<p025j1.f> priorityQueue = new PriorityQueue(10, new C0035s(4));
        int i2 = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new p025j1.f(Integer.valueOf(i2), Integer.valueOf(next)));
            } else {
                p025j1.f fVar = (p025j1.f) priorityQueue.peek();
                if (fVar != null && ((Number) fVar.f3276e).intValue() - ((Number) fVar.f3275d).intValue() < next - i2) {
                    priorityQueue.poll();
                    priorityQueue.add(new p025j1.f(Integer.valueOf(i2), Integer.valueOf(next)));
                }
            }
            i2 = next;
        }
        float fMax = 0.0f;
        for (p025j1.f fVar2 : priorityQueue) {
            fMax = Math.max(fMax, Layout.getDesiredWidth(charSequence, ((Number) fVar2.f3275d).intValue(), ((Number) fVar2.f3276e).intValue(), textPaint));
        }
        kVar.f4897e = fMax;
        return fMax;
    }

    @Override // p045s0.q
    public final boolean b() {
        o oVar = this.f17j;
        if (!(oVar != null ? oVar.k() : false)) {
            if (this.f18k) {
                return false;
            }
            p045s0.u uVar = this.f10b.f4727c;
            i iVar = k.f35a;
            i iVar2 = k.f35a;
            X0 x0U = (X0) iVar2.f33e;
            if (x0U == null) {
                if (V0.h.f1798k != null) {
                    x0U = iVar2.u();
                    iVar2.f33e = x0U;
                } else {
                    x0U = l.f36a;
                }
            }
            if (!((Boolean) x0U.getValue()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @Override // p045s0.q
    public final float c() {
        return this.f16i.b();
    }
}
