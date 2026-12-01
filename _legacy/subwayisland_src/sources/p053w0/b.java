package p053w0;

import java.util.Map;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f5143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f5144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5145c;

    public final int a(int i2, Object obj) {
        int i3 = this.f5145c;
        if (i3 == 0) {
            return -1;
        }
        int iA = a.a(this.f5143a, i3, i2);
        if (iA < 0 || i.a(obj, this.f5144b[iA << 1])) {
            return iA;
        }
        int i4 = iA + 1;
        while (i4 < i3 && this.f5143a[i4] == i2) {
            if (i.a(obj, this.f5144b[i4 << 1])) {
                return i4;
            }
            i4++;
        }
        for (int i5 = iA - 1; i5 >= 0 && this.f5143a[i5] == i2; i5--) {
            if (i.a(obj, this.f5144b[i5 << 1])) {
                return i5;
            }
        }
        return ~i4;
    }

    public final int b() {
        int i2 = this.f5145c;
        if (i2 == 0) {
            return -1;
        }
        int iA = a.a(this.f5143a, i2, 0);
        if (iA < 0 || this.f5144b[iA << 1] == null) {
            return iA;
        }
        int i3 = iA + 1;
        while (i3 < i2 && this.f5143a[i3] == 0) {
            if (this.f5144b[i3 << 1] == null) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iA - 1; i4 >= 0 && this.f5143a[i4] == 0; i4--) {
            if (this.f5144b[i4 << 1] == null) {
                return i4;
            }
        }
        return ~i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (!(obj instanceof b)) {
                if (!(obj instanceof Map) || this.f5145c != ((Map) obj).size()) {
                    return false;
                }
                int i2 = this.f5145c;
                for (int i3 = 0; i3 < i2; i3++) {
                    Object[] objArr = this.f5144b;
                    int i4 = i3 << 1;
                    Object obj2 = objArr[i4];
                    Object obj3 = objArr[i4 + 1];
                    Object obj4 = ((Map) obj).get(obj2);
                    if (obj3 == null) {
                        if (obj4 != null || !((Map) obj).containsKey(obj2)) {
                            return false;
                        }
                    } else if (!obj3.equals(obj4)) {
                        return false;
                    }
                }
                return true;
            }
            b bVar = (b) obj;
            int i5 = this.f5145c;
            if (i5 != bVar.f5145c) {
                return false;
            }
            for (int i6 = 0; i6 < i5; i6++) {
                Object[] objArr2 = this.f5144b;
                int i7 = i6 << 1;
                Object obj5 = objArr2[i7];
                Object obj6 = objArr2[i7 + 1];
                int iB = obj5 == null ? bVar.b() : bVar.a(obj5.hashCode(), obj5);
                Object obj7 = iB >= 0 ? bVar.f5144b[(iB << 1) + 1] : null;
                if (obj6 == null) {
                    if (obj7 == null) {
                        if ((obj5 == null ? bVar.b() : bVar.a(obj5.hashCode(), obj5)) >= 0) {
                        }
                    }
                    return false;
                }
                if (!obj6.equals(obj7)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.f5143a;
        Object[] objArr = this.f5144b;
        int i2 = this.f5145c;
        int i3 = 1;
        int i4 = 0;
        int iHashCode = 0;
        while (i4 < i2) {
            Object obj = objArr[i3];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i4];
            i4++;
            i3 += 2;
        }
        return iHashCode;
    }

    public final String toString() {
        int i2 = this.f5145c;
        if (i2 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i2 * 28);
        sb.append('{');
        int i3 = this.f5145c;
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            int i5 = i4 << 1;
            Object obj = this.f5144b[i5];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object obj2 = this.f5144b[i5 + 1];
            if (obj2 != this) {
                sb.append(obj2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
