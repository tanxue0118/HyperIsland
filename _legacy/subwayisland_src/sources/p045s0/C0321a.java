package p045s0;

import A0.d;
import C0.b;
import D0.g;
import E0.a;
import E0.l;
import F1.C0068o;
import U.f;
import V.AbstractC0096c;
import V.AbstractC0106m;
import V.H;
import V.o;
import android.graphics.Canvas;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.ArrayList;
import p028k1.t;
import p028k1.w;
import p047t0.u;
import p047t0.v;
import p051v0.c;
import p051v0.h;
import w1.i;

/* JADX INFO: renamed from: s0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0321a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f4730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v f4733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CharSequence f4734e;
    public final Object f;

    /* JADX WARN: Code duplicated, block: B:104:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:61:0x0100  */
    public C0321a(d dVar, int i2, boolean z2, long j2) {
        CharSequence charSequence;
        int i3;
        int i4;
        b[] bVarArr;
        Object obj;
        U.d dVar2;
        float fH;
        Spannable spannableString;
        this.f4730a = dVar;
        this.f4731b = i2;
        this.f4732c = j2;
        if (a.i(j2) != 0 || a.j(j2) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (i2 < 1) {
            throw new IllegalArgumentException("maxLines should be greater than 0");
        }
        F f = dVar.f10b;
        CharSequence charSequence2 = dVar.f15h;
        if (z2 && !l.a(f.f4725a.f4870h, p000a.a.w(0)) && !l.a(f.f4725a.f4870h, l.f736c)) {
            r rVar = f.f4726b;
            if (!g.a(rVar.f4788a, Integer.MIN_VALUE)) {
                int i5 = rVar.f4788a;
                if (!g.a(i5, 5) && !g.a(i5, 4) && charSequence2.length() != 0) {
                    if (charSequence2 instanceof Spannable) {
                        charSequence = charSequence2;
                        charSequence = charSequence2;
                        charSequence = charSequence2;
                        charSequence = charSequence2;
                        charSequence = charSequence2;
                        charSequence = charSequence2;
                        charSequence = charSequence2;
                        spannableString = (Spannable) charSequence2;
                    } else {
                        charSequence = charSequence2;
                        charSequence = charSequence2;
                        charSequence = charSequence2;
                        charSequence = charSequence2;
                        charSequence = charSequence2;
                        charSequence = charSequence2;
                        charSequence = charSequence2;
                        spannableString = new SpannableString(charSequence2);
                    }
                    spannableString.setSpan(new c(), spannableString.length() - 1, spannableString.length() - 1, 33);
                    charSequence = spannableString;
                }
            }
        }
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        this.f4734e = charSequence;
        int i6 = f.f4726b.f4788a;
        int i7 = g.a(i6, 1) ? 3 : g.a(i6, 2) ? 4 : g.a(i6, 3) ? 2 : (!g.a(i6, 5) && g.a(i6, 6)) ? 1 : 0;
        r rVar2 = f.f4726b;
        boolean zA = g.a(rVar2.f4788a, 4);
        int i8 = p004b0.c.z(rVar2.f4794h, 2) ? Build.VERSION.SDK_INT <= 32 ? 2 : 4 : 0;
        int i9 = rVar2.f4793g;
        int i10 = i9 & 255;
        if (w.y(i10, 1)) {
            i3 = 0;
        } else if (w.y(i10, 2)) {
            i3 = 1;
        } else if (w.y(i10, 3)) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        int i11 = (i9 >> 8) & 255;
        if (p000a.a.m(i11, 1)) {
            i4 = 0;
        } else if (p000a.a.m(i11, 2)) {
            i4 = 1;
        } else if (p000a.a.m(i11, 3)) {
            i4 = 2;
        } else if (p000a.a.m(i11, 4)) {
            i4 = 3;
        } else {
            i4 = 0;
        }
        int i12 = (i9 >> 16) & 255;
        int i13 = (i12 != 1 && i12 == 2) ? 1 : 0;
        TextUtils.TruncateAt truncateAt = z2 ? TextUtils.TruncateAt.END : null;
        v vVarA = a(i7, zA ? 1 : 0, truncateAt, i2, i8, i3, i4, i13);
        if (!z2 || vVarA.a() <= a.g(j2) || i2 <= 1) {
            this.f4733d = vVarA;
        } else {
            int iG = a.g(j2);
            int i14 = 0;
            while (true) {
                int i15 = vVarA.f4928g;
                if (i14 >= i15) {
                    i14 = i15;
                    break;
                } else if (vVarA.e(i14) > iG) {
                    break;
                } else {
                    i14++;
                }
            }
            if (i14 >= 0 && i14 != this.f4731b) {
                vVarA = a(i7, zA ? 1 : 0, truncateAt, i14 < 1 ? 1 : i14, i8, i3, i4, i13);
            }
            this.f4733d = vVarA;
        }
        d dVar3 = this.f4730a;
        z zVar = f.f4725a;
        dVar3.f14g.c(zVar.f4864a.b(), p000a.a.c(c(), b()), zVar.f4864a.c());
        v vVar = this.f4733d;
        if (vVar.f.getText() instanceof Spanned) {
            Layout layout = vVar.f;
            CharSequence text = layout.getText();
            i.c(text, "null cannot be cast to non-null type android.text.Spanned");
            Spanned spanned = (Spanned) text;
            if (spanned.nextSpanTransition(-1, spanned.length(), b.class) != spanned.length()) {
                CharSequence text2 = layout.getText();
                i.c(text2, "null cannot be cast to non-null type android.text.Spanned");
                bVarArr = (b[]) ((Spanned) text2).getSpans(0, layout.getText().length(), b.class);
            } else {
                bVarArr = null;
            }
        } else {
            bVarArr = null;
        }
        if (bVarArr != null) {
            p028k1.b bVarG = i.g(bVarArr);
            while (bVarG.hasNext()) {
                ((b) bVarG.next()).f596c.setValue(new f(p000a.a.c(c(), b())));
            }
        }
        CharSequence charSequence3 = this.f4734e;
        if (charSequence3 instanceof Spanned) {
            Spanned spanned2 = (Spanned) charSequence3;
            Object[] spans = spanned2.getSpans(0, charSequence3.length(), h.class);
            ArrayList arrayList = new ArrayList(spans.length);
            for (Object obj2 : spans) {
                h hVar = (h) obj2;
                int spanStart = spanned2.getSpanStart(hVar);
                int spanEnd = spanned2.getSpanEnd(hVar);
                int lineForOffset = this.f4733d.f.getLineForOffset(spanStart);
                boolean z3 = lineForOffset >= this.f4731b;
                boolean z4 = this.f4733d.f.getEllipsisCount(lineForOffset) > 0 && spanEnd > this.f4733d.f.getEllipsisStart(lineForOffset);
                boolean z5 = spanEnd > this.f4733d.f(lineForOffset);
                if (z4 || z5 || z3) {
                    dVar2 = null;
                } else {
                    int iOrdinal = (this.f4733d.f.isRtlCharAt(spanStart) ? D0.f.f662e : D0.f.f661d).ordinal();
                    if (iOrdinal == 0) {
                        fH = this.f4733d.h(spanStart, false);
                    } else {
                        if (iOrdinal != 1) {
                            throw new C0068o();
                        }
                        float fH2 = this.f4733d.h(spanStart, false);
                        if (!hVar.f5031d) {
                            throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
                        }
                        fH = fH2 - hVar.f5029b;
                    }
                    if (!hVar.f5031d) {
                        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
                    }
                    float f2 = hVar.f5029b + fH;
                    float fD = this.f4733d.d(lineForOffset) - hVar.b();
                    dVar2 = new U.d(fH, fD, f2, hVar.b() + fD);
                }
                arrayList.add(dVar2);
            }
            obj = arrayList;
        } else {
            obj = t.f3712d;
        }
        this.f = obj;
    }

    public final v a(int i2, int i3, TextUtils.TruncateAt truncateAt, int i4, int i5, int i6, int i7, int i8) {
        float fC = c();
        d dVar = this.f4730a;
        A0.a aVar = A0.b.f7a;
        u uVar = dVar.f10b.f4727c;
        return new v(this.f4734e, fC, dVar.f14g, i2, truncateAt, dVar.f19l, false, i4, i6, i7, i8, i5, i3, dVar.f16i);
    }

    public final float b() {
        return this.f4733d.a();
    }

    public final float c() {
        return a.h(this.f4732c);
    }

    public final void d(o oVar) {
        Canvas canvasA = AbstractC0096c.a(oVar);
        v vVar = this.f4733d;
        if (vVar.f4926d) {
            canvasA.save();
            canvasA.clipRect(0.0f, 0.0f, c(), b());
        }
        if (canvasA.getClipBounds(vVar.f4937p)) {
            int i2 = vVar.f4929h;
            if (i2 != 0) {
                canvasA.translate(0.0f, i2);
            }
            u uVar = p047t0.w.f4939a;
            uVar.f4922a = canvasA;
            vVar.f.draw(uVar);
            if (i2 != 0) {
                canvasA.translate(0.0f, (-1) * i2);
            }
        }
        if (vVar.f4926d) {
            canvasA.restore();
        }
    }

    public final void e(o oVar, long j2, H h2, D0.h hVar, X.c cVar, int i2) {
        d dVar = this.f4730a;
        A0.f fVar = dVar.f14g;
        int i3 = fVar.f24c;
        fVar.d(j2);
        fVar.f(h2);
        fVar.g(hVar);
        fVar.e(cVar);
        fVar.b(i2);
        d(oVar);
        dVar.f14g.b(i3);
    }

    public final void f(o oVar, AbstractC0106m abstractC0106m, float f, H h2, D0.h hVar, X.c cVar, int i2) {
        A0.f fVar = this.f4730a.f14g;
        int i3 = fVar.f24c;
        fVar.c(abstractC0106m, p000a.a.c(c(), b()), f);
        fVar.f(h2);
        fVar.g(hVar);
        fVar.e(cVar);
        fVar.b(i2);
        d(oVar);
        fVar.b(i3);
    }
}
