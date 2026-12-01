package p047t0;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f4900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextPaint f4903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4904e;
    public final TextDirectionHeuristic f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Layout.Alignment f4905g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4906h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextUtils.TruncateAt f4907i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4908j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f4909k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f4910l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f4911m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f4912n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f4913o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f4914p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f4915q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f4916r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f4917s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int[] f4918t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int[] f4919u;

    public s(CharSequence charSequence, int i2, int i3, TextPaint textPaint, int i4, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i5, TextUtils.TruncateAt truncateAt, int i6, float f, float f2, int i7, boolean z2, boolean z3, int i8, int i9, int i10, int i11, int[] iArr, int[] iArr2) {
        this.f4900a = charSequence;
        this.f4901b = i2;
        this.f4902c = i3;
        this.f4903d = textPaint;
        this.f4904e = i4;
        this.f = textDirectionHeuristic;
        this.f4905g = alignment;
        this.f4906h = i5;
        this.f4907i = truncateAt;
        this.f4908j = i6;
        this.f4909k = f;
        this.f4910l = f2;
        this.f4911m = i7;
        this.f4912n = z2;
        this.f4913o = z3;
        this.f4914p = i8;
        this.f4915q = i9;
        this.f4916r = i10;
        this.f4917s = i11;
        this.f4918t = iArr;
        this.f4919u = iArr2;
        if (i2 < 0 || i2 > i3) {
            throw new IllegalArgumentException("invalid start value");
        }
        int length = charSequence.length();
        if (i3 < 0 || i3 > length) {
            throw new IllegalArgumentException("invalid end value");
        }
        if (i5 < 0) {
            throw new IllegalArgumentException("invalid maxLines value");
        }
        if (i4 < 0) {
            throw new IllegalArgumentException("invalid width value");
        }
        if (i6 < 0) {
            throw new IllegalArgumentException("invalid ellipsizedWidth value");
        }
        if (f < 0.0f) {
            throw new IllegalArgumentException("invalid lineSpacingMultiplier value");
        }
    }
}
