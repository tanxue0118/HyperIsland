package p049u0;

import java.text.BreakIterator;
import java.util.Locale;
import p032m1.b;
import p047t0.h;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f4949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BreakIterator f4952d;

    public a(CharSequence charSequence, int i2, Locale locale) {
        this.f4949a = charSequence;
        if (charSequence.length() < 0) {
            throw new IllegalArgumentException("input start index is outside the CharSequence");
        }
        if (i2 < 0 || i2 > charSequence.length()) {
            throw new IllegalArgumentException("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.f4952d = wordInstance;
        this.f4950b = Math.max(0, -50);
        this.f4951c = Math.min(charSequence.length(), i2 + 50);
        wordInstance.setText(new h(charSequence, i2));
    }

    public final void a(int i2) {
        int i3 = this.f4950b;
        int i4 = this.f4951c;
        if (i2 > i4 || i3 > i2) {
            throw new IllegalArgumentException(("Invalid offset: " + i2 + ". Valid range is [" + i3 + " , " + i4 + ']').toString());
        }
    }

    public final boolean b(int i2) {
        return i2 <= this.f4951c && this.f4950b + 1 <= i2 && Character.isLetterOrDigit(Character.codePointBefore(this.f4949a, i2));
    }

    public final boolean c(int i2) {
        int i3 = this.f4950b + 1;
        if (i2 > this.f4951c || i3 > i2) {
            return false;
        }
        return b.j(Character.codePointBefore(this.f4949a, i2));
    }

    public final boolean d(int i2) {
        return i2 < this.f4951c && this.f4950b <= i2 && Character.isLetterOrDigit(Character.codePointAt(this.f4949a, i2));
    }

    public final boolean e(int i2) {
        if (i2 >= this.f4951c || this.f4950b > i2) {
            return false;
        }
        return b.j(Character.codePointAt(this.f4949a, i2));
    }
}
