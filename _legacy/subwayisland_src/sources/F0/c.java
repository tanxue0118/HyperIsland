package F0;

import A0.n;
import java.util.Arrays;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f768b;

    public c(float[] fArr, float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            throw new IllegalArgumentException("Array lengths must match and be nonzero");
        }
        this.f767a = fArr;
        this.f768b = fArr2;
    }

    @Override // F0.a
    public final float a(float f) {
        return n.a(f, this.f767a, this.f768b);
    }

    @Override // F0.a
    public final float b(float f) {
        return n.a(f, this.f768b, this.f767a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Arrays.equals(this.f767a, cVar.f767a) && Arrays.equals(this.f768b, cVar.f768b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f768b) + (Arrays.hashCode(this.f767a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FontScaleConverter{fromSpValues=");
        String string = Arrays.toString(this.f767a);
        i.d(string, "toString(this)");
        sb.append(string);
        sb.append(", toDpValues=");
        String string2 = Arrays.toString(this.f768b);
        i.d(string2, "toString(this)");
        sb.append(string2);
        sb.append('}');
        return sb.toString();
    }
}
