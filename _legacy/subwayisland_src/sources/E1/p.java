package E1;

import p028k1.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class p extends o {
    public static boolean Z(String str, String str2) {
        w1.i.e(str, "<this>");
        return str.endsWith(str2);
    }

    public static final boolean a0(String str, int i2, String str2, int i3, int i4, boolean z2) {
        w1.i.e(str, "<this>");
        w1.i.e(str2, "other");
        return !z2 ? str.regionMatches(i2, str2, i3, i4) : str.regionMatches(z2, i2, str2, i3, i4);
    }

    public static String b0(String str, char c2) {
        w1.i.e(str, "<this>");
        String strReplace = str.replace(c2, ' ');
        w1.i.d(strReplace, "replace(...)");
        return strReplace;
    }

    public static String c0(String str, String str2, String str3) {
        w1.i.e(str, "<this>");
        int iJ0 = i.j0(str, str2, 0, false);
        if (iJ0 < 0) {
            return str;
        }
        int length = str2.length();
        int i2 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i3 = 0;
        do {
            sb.append((CharSequence) str, i3, iJ0);
            sb.append(str3);
            i3 = iJ0 + length;
            if (iJ0 >= str.length()) {
                break;
            }
            iJ0 = i.j0(str, str2, iJ0 + i2, false);
        } while (iJ0 > 0);
        sb.append((CharSequence) str, i3, str.length());
        String string = sb.toString();
        w1.i.d(string, "toString(...)");
        return string;
    }

    public static boolean d0(String str, String str2) {
        w1.i.e(str, "<this>");
        w1.i.e(str2, "prefix");
        return str.startsWith(str2);
    }

    public static Integer e0(String str) {
        boolean z2;
        int i2;
        int i3;
        w1.i.e(str, "<this>");
        w.o(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i4 = 0;
        char cCharAt = str.charAt(0);
        int i5 = -2147483647;
        if (w1.i.f(cCharAt, 48) < 0) {
            i2 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z2 = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i5 = Integer.MIN_VALUE;
                z2 = true;
            }
        } else {
            z2 = false;
            i2 = 0;
        }
        int i6 = -59652323;
        while (i2 < length) {
            int iDigit = Character.digit((int) str.charAt(i2), 10);
            if (iDigit < 0) {
                return null;
            }
            if ((i4 < i6 && (i6 != -59652323 || i4 < (i6 = i5 / 10))) || (i3 = i4 * 10) < i5 + iDigit) {
                return null;
            }
            i4 = i3 - iDigit;
            i2++;
        }
        return z2 ? Integer.valueOf(i4) : Integer.valueOf(-i4);
    }
}
