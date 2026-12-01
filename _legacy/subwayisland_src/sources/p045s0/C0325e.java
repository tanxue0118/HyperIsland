package p045s0;

import I1.i;
import java.util.List;
import p016g1.w;
import p028k1.l;
import p028k1.t;

/* JADX INFO: renamed from: s0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0325e implements CharSequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f4748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f4749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f4750d;

    static {
        i iVar = y.f4845a;
    }

    public C0325e(String str, List list, List list2, List list3) {
        this.f4747a = str;
        this.f4748b = list;
        this.f4749c = list2;
        this.f4750d = list3;
        if (list2 != null) {
            List listQ0 = l.q0(list2, new w(1));
            int size = listQ0.size();
            int i2 = -1;
            int i3 = 0;
            while (i3 < size) {
                C0324d c0324d = (C0324d) listQ0.get(i3);
                if (c0324d.f4744b < i2) {
                    throw new IllegalArgumentException("ParagraphStyle should not overlap");
                }
                int length = this.f4747a.length();
                int i4 = c0324d.f4745c;
                if (i4 > length) {
                    throw new IllegalArgumentException(("ParagraphStyle range [" + c0324d.f4744b + ", " + i4 + ") is out of boundary").toString());
                }
                i3++;
                i2 = i4;
            }
        }
    }

    public final List a() {
        List list = this.f4748b;
        return list == null ? t.f3712d : list;
    }

    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0325e subSequence(int i2, int i3) {
        if (i2 > i3) {
            throw new IllegalArgumentException(("start (" + i2 + ") should be less or equal to end (" + i3 + ')').toString());
        }
        String str = this.f4747a;
        if (i2 == 0 && i3 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i2, i3);
        w1.i.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return new C0325e(strSubstring, AbstractC0326f.a(this.f4748b, i2, i3), AbstractC0326f.a(this.f4749c, i2, i3), AbstractC0326f.a(this.f4750d, i2, i3));
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i2) {
        return this.f4747a.charAt(i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0325e)) {
            return false;
        }
        C0325e c0325e = (C0325e) obj;
        return w1.i.a(this.f4747a, c0325e.f4747a) && w1.i.a(this.f4748b, c0325e.f4748b) && w1.i.a(this.f4749c, c0325e.f4749c) && w1.i.a(this.f4750d, c0325e.f4750d);
    }

    public final int hashCode() {
        int iHashCode = this.f4747a.hashCode() * 31;
        List list = this.f4748b;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List list2 = this.f4749c;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List list3 = this.f4750d;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f4747a.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f4747a;
    }
}
