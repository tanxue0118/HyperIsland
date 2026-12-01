package p023j;

import B1.d;
import java.util.Arrays;
import p004b0.c;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f3020a = new Object[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3021b;

    public final void a(Object obj) {
        int i2 = this.f3021b + 1;
        Object[] objArr = this.f3020a;
        if (objArr.length < i2) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(i2, (objArr.length * 3) / 2));
            i.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f3020a = objArrCopyOf;
        }
        Object[] objArr2 = this.f3020a;
        int i3 = this.f3021b;
        objArr2[i3] = obj;
        this.f3021b = i3 + 1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z) {
            z zVar = (z) obj;
            int i2 = zVar.f3021b;
            int i3 = this.f3021b;
            if (i2 == i3) {
                Object[] objArr = this.f3020a;
                Object[] objArr2 = zVar.f3020a;
                d dVarV = c.V(0, i3);
                int i4 = dVarV.f261d;
                int i5 = dVarV.f262e;
                if (i4 > i5) {
                    return true;
                }
                while (i.a(objArr[i4], objArr2[i4])) {
                    if (i4 == i5) {
                        return true;
                    }
                    i4++;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object[] objArr = this.f3020a;
        int i2 = this.f3021b;
        int iHashCode = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            Object obj = objArr[i3];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        Object[] objArr = this.f3020a;
        int i2 = this.f3021b;
        for (int i3 = 0; i3 < i2; i3++) {
            Object obj = objArr[i3];
            if (i3 == -1) {
                sb.append((CharSequence) "...");
                String string = sb.toString();
                i.d(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i3 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append((CharSequence) (obj == this ? "(this)" : String.valueOf(obj)));
        }
        sb.append((CharSequence) "]");
        String string2 = sb.toString();
        i.d(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }
}
