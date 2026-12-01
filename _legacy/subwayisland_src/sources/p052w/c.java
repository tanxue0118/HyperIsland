package p052w;

import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f5047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f5048b;

    static {
        String str;
        int length = "H".length();
        if (length != 0) {
            int i2 = 1;
            if (length != 1) {
                StringBuilder sb = new StringBuilder("H".length() * 10);
                while (true) {
                    sb.append((CharSequence) "H");
                    if (i2 == 10) {
                        break;
                    } else {
                        i2++;
                    }
                }
                str = sb.toString();
                i.b(str);
            } else {
                char cCharAt = "H".charAt(0);
                char[] cArr = new char[10];
                for (int i3 = 0; i3 < 10; i3++) {
                    cArr[i3] = cCharAt;
                }
                str = new String(cArr);
            }
        } else {
            str = "";
        }
        f5047a = str;
        f5048b = str + '\n' + str;
    }
}
