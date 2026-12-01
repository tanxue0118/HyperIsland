package E1;

import C.AbstractC0026n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p028k1.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends p {
    public static CharSequence A0(CharSequence charSequence) {
        w1.i.e(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i2 = 0;
        boolean z2 = false;
        while (i2 <= length) {
            boolean zE = w.E(charSequence.charAt(!z2 ? i2 : length));
            if (z2) {
                if (!zE) {
                    break;
                }
                length--;
            } else if (zE) {
                i2++;
            } else {
                z2 = true;
            }
        }
        return charSequence.subSequence(i2, length + 1);
    }

    public static String B0(String str, char... cArr) {
        w1.i.e(str, "<this>");
        int length = str.length() - 1;
        int i2 = 0;
        boolean z2 = false;
        while (i2 <= length) {
            boolean Z2 = p028k1.k.Z(cArr, str.charAt(!z2 ? i2 : length));
            if (z2) {
                if (!Z2) {
                    break;
                }
                length--;
            } else if (Z2) {
                i2++;
            } else {
                z2 = true;
            }
        }
        return str.subSequence(i2, length + 1).toString();
    }

    public static CharSequence C0(String str) {
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                if (!w.E(str.charAt(length))) {
                    return str.subSequence(0, length + 1);
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return "";
    }

    public static boolean f0(CharSequence charSequence, CharSequence charSequence2, boolean z2) {
        w1.i.e(charSequence, "<this>");
        w1.i.e(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (m0(charSequence, (String) charSequence2, 0, z2, 2) < 0) {
                return false;
            }
        } else if (k0(charSequence, charSequence2, 0, charSequence.length(), z2, false) < 0) {
            return false;
        }
        return true;
    }

    public static boolean g0(CharSequence charSequence, char c2) {
        w1.i.e(charSequence, "<this>");
        return l0(charSequence, c2, 0, false, 2) >= 0;
    }

    public static String h0(String str, int i2) {
        w1.i.e(str, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException(AbstractC0026n.f("Requested character count ", i2, " is less than zero.").toString());
        }
        int length = str.length() - i2;
        if (length < 0) {
            length = 0;
        }
        return z0(str, length);
    }

    public static final int i0(CharSequence charSequence) {
        w1.i.e(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int j0(CharSequence charSequence, String str, int i2, boolean z2) {
        w1.i.e(charSequence, "<this>");
        w1.i.e(str, "string");
        return (z2 || !(charSequence instanceof String)) ? k0(charSequence, str, i2, charSequence.length(), z2, false) : ((String) charSequence).indexOf(str, i2);
    }

    public static final int k0(CharSequence charSequence, CharSequence charSequence2, int i2, int i3, boolean z2, boolean z3) {
        B1.b bVar;
        if (z3) {
            int iI0 = i0(charSequence);
            if (i2 > iI0) {
                i2 = iI0;
            }
            if (i3 < 0) {
                i3 = 0;
            }
            bVar = new B1.b(i2, i3, -1);
        } else {
            if (i2 < 0) {
                i2 = 0;
            }
            int length = charSequence.length();
            if (i3 > length) {
                i3 = length;
            }
            bVar = new B1.d(i2, i3, 1);
        }
        boolean z4 = charSequence instanceof String;
        int i4 = bVar.f;
        int i5 = bVar.f262e;
        int i6 = bVar.f261d;
        if (z4 && (charSequence2 instanceof String)) {
            if ((i4 > 0 && i6 <= i5) || (i4 < 0 && i5 <= i6)) {
                while (!p.a0((String) charSequence2, 0, (String) charSequence, i6, ((String) charSequence2).length(), z2)) {
                    if (i6 != i5) {
                        i6 += i4;
                    }
                }
                return i6;
            }
        } else if ((i4 > 0 && i6 <= i5) || (i4 < 0 && i5 <= i6)) {
            while (!r0(charSequence2, 0, charSequence, i6, charSequence2.length(), z2)) {
                if (i6 != i5) {
                    i6 += i4;
                }
            }
            return i6;
        }
        return -1;
    }

    public static int l0(CharSequence charSequence, char c2, int i2, boolean z2, int i3) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        w1.i.e(charSequence, "<this>");
        return (z2 || !(charSequence instanceof String)) ? n0(charSequence, new char[]{c2}, i2, z2) : ((String) charSequence).indexOf(c2, i2);
    }

    public static /* synthetic */ int m0(CharSequence charSequence, String str, int i2, boolean z2, int i3) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        return j0(charSequence, str, i2, z2);
    }

    public static final int n0(CharSequence charSequence, char[] cArr, int i2, boolean z2) {
        w1.i.e(charSequence, "<this>");
        if (!z2 && cArr.length == 1 && (charSequence instanceof String)) {
            int length = cArr.length;
            if (length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            if (length != 1) {
                throw new IllegalArgumentException("Array has more than one element.");
            }
            return ((String) charSequence).indexOf(cArr[0], i2);
        }
        if (i2 < 0) {
            i2 = 0;
        }
        int iI0 = i0(charSequence);
        if (i2 > iI0) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i2);
            for (char c2 : cArr) {
                if (w.w(c2, cCharAt, z2)) {
                    return i2;
                }
            }
            if (i2 == iI0) {
                return -1;
            }
            i2++;
        }
    }

    public static boolean o0(CharSequence charSequence) {
        w1.i.e(charSequence, "<this>");
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            if (!w.E(charSequence.charAt(i2))) {
                return false;
            }
        }
        return true;
    }

    public static int p0(String str, char c2) {
        int iI0 = i0(str);
        w1.i.e(str, "<this>");
        return str.lastIndexOf(c2, iI0);
    }

    public static D1.f q0(String str) {
        w1.i.e(str, "<this>");
        u0(0);
        List listAsList = Arrays.asList("\r\n", "\n", "\r");
        w1.i.d(listAsList, "asList(...)");
        return new D1.f(new c(str, 0, 0, new q(1, listAsList, false)), new r(str, 0));
    }

    public static final boolean r0(CharSequence charSequence, int i2, CharSequence charSequence2, int i3, int i4, boolean z2) {
        w1.i.e(charSequence, "<this>");
        w1.i.e(charSequence2, "other");
        if (i3 < 0 || i2 < 0 || i2 > charSequence.length() - i4 || i3 > charSequence2.length() - i4) {
            return false;
        }
        for (int i5 = 0; i5 < i4; i5++) {
            if (!w.w(charSequence.charAt(i2 + i5), charSequence2.charAt(i3 + i5), z2)) {
                return false;
            }
        }
        return true;
    }

    public static String s0(String str, String str2) {
        w1.i.e(str, "<this>");
        if (!p.d0(str, str2)) {
            return str;
        }
        String strSubstring = str.substring(str2.length());
        w1.i.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String t0(String str, String str2) {
        if (!str.endsWith(str2)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - str2.length());
        w1.i.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final void u0(int i2) {
        if (i2 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i2).toString());
    }

    public static List v0(String str, char[] cArr) {
        w1.i.e(str, "<this>");
        boolean z2 = false;
        if (cArr.length == 1) {
            String strValueOf = String.valueOf(cArr[0]);
            u0(0);
            int iJ0 = j0(str, strValueOf, 0, false);
            if (iJ0 == -1) {
                return p004b0.c.L(str.toString());
            }
            ArrayList arrayList = new ArrayList(10);
            int length = 0;
            do {
                arrayList.add(str.subSequence(length, iJ0).toString());
                length = strValueOf.length() + iJ0;
                iJ0 = j0(str, strValueOf, length, false);
            } while (iJ0 != -1);
            arrayList.add(str.subSequence(length, str.length()).toString());
            return arrayList;
        }
        u0(0);
        D1.l lVar = new D1.l(new c(str, 0, 0, new q(0, cArr, z2)));
        ArrayList arrayList2 = new ArrayList(p028k1.n.b0(lVar, 10));
        Iterator it = lVar.iterator();
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return arrayList2;
            }
            B1.d dVar = (B1.d) bVar.next();
            w1.i.e(dVar, "range");
            arrayList2.add(str.subSequence(dVar.f261d, dVar.f262e + 1).toString());
        }
    }

    public static String w0(String str, String str2, String str3) {
        w1.i.e(str, "<this>");
        w1.i.e(str2, "delimiter");
        w1.i.e(str3, "missingDelimiterValue");
        int iM0 = m0(str, str2, 0, false, 6);
        if (iM0 == -1) {
            return str3;
        }
        String strSubstring = str.substring(str2.length() + iM0, str.length());
        w1.i.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String x0(String str) {
        w1.i.e(str, "<this>");
        w1.i.e(str, "missingDelimiterValue");
        int iP0 = p0(str, '.');
        if (iP0 == -1) {
            return str;
        }
        String strSubstring = str.substring(iP0 + 1, str.length());
        w1.i.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String y0(String str, char c2) {
        int iL0 = l0(str, c2, 0, false, 6);
        if (iL0 == -1) {
            return str;
        }
        String strSubstring = str.substring(0, iL0);
        w1.i.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String z0(String str, int i2) {
        w1.i.e(str, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException(AbstractC0026n.f("Requested character count ", i2, " is less than zero.").toString());
        }
        int length = str.length();
        if (i2 > length) {
            i2 = length;
        }
        String strSubstring = str.substring(0, i2);
        w1.i.d(strSubstring, "substring(...)");
        return strSubstring;
    }
}
