package p045s0;

import java.util.ArrayList;
import java.util.List;
import p004b0.c;

/* JADX INFO: renamed from: s0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0326f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f4751a = 0;

    static {
        new C0325e("", null, null, null);
    }

    public static final ArrayList a(List list, int i2, int i3) {
        if (i2 > i3) {
            throw new IllegalArgumentException(("start (" + i2 + ") should be less than or equal to end (" + i3 + ')').toString());
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            Object obj = list.get(i4);
            C0324d c0324d = (C0324d) obj;
            if (c(i2, i3, c0324d.f4744b, c0324d.f4745c)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            C0324d c0324d2 = (C0324d) arrayList.get(i5);
            arrayList2.add(new C0324d(c0324d2.f4743a, Math.max(i2, c0324d2.f4744b) - i2, Math.min(i3, c0324d2.f4745c) - i2, c0324d2.f4746d));
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }

    public static final List b(C0325e c0325e, int i2, int i3) {
        List list;
        if (i2 == i3 || (list = c0325e.f4748b) == null) {
            return null;
        }
        if (i2 == 0 && i3 >= c0325e.f4747a.length()) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            Object obj = list.get(i4);
            C0324d c0324d = (C0324d) obj;
            if (c(i2, i3, c0324d.f4744b, c0324d.f4745c)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            C0324d c0324d2 = (C0324d) arrayList.get(i5);
            arrayList2.add(new C0324d(c.s(c0324d2.f4744b, i2, i3) - i2, c.s(c0324d2.f4745c, i2, i3) - i2, c0324d2.f4743a));
        }
        return arrayList2;
    }

    public static final boolean c(int i2, int i3, int i4, int i5) {
        if (Math.max(i2, i4) < Math.min(i3, i5)) {
            return true;
        }
        if (i2 <= i4 && i5 <= i3) {
            if (i3 != i5) {
                return true;
            }
            if ((i4 == i5) == (i2 == i3)) {
                return true;
            }
        }
        if (i4 <= i2 && i3 <= i5) {
            if (i5 != i3) {
                return true;
            }
            if ((i2 == i3) == (i4 == i5)) {
                return true;
            }
        }
        return false;
    }
}
