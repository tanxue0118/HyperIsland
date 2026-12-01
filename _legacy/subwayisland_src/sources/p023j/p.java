package p023j;

import java.util.ConcurrentModificationException;
import p026k.a;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f2975a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object[] f2976b = new Object[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f2977c = new Object();

    public static final void a(C0163g c0163g, int i2) {
        i.e(c0163g, "<this>");
        c0163g.f2963d = new int[i2];
        c0163g.f2964e = new Object[i2];
    }

    public static final int b(C0163g c0163g, Object obj, int i2) {
        i.e(c0163g, "<this>");
        int i3 = c0163g.f;
        if (i3 == 0) {
            return -1;
        }
        try {
            int iA = a.a(c0163g.f2963d, c0163g.f, i2);
            if (iA < 0 || i.a(obj, c0163g.f2964e[iA])) {
                return iA;
            }
            int i4 = iA + 1;
            while (i4 < i3 && c0163g.f2963d[i4] == i2) {
                if (i.a(obj, c0163g.f2964e[i4])) {
                    return i4;
                }
                i4++;
            }
            for (int i5 = iA - 1; i5 >= 0 && c0163g.f2963d[i5] == i2; i5--) {
                if (i.a(obj, c0163g.f2964e[i5])) {
                    return i5;
                }
            }
            return ~i4;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }
}
