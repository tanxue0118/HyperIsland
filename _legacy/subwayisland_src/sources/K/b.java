package K;

import p028k1.w;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1288a;

    public b(int i2) {
        this.f1288a = i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRef(element = ");
        sb.append(this.f1288a);
        sb.append(")@");
        int iHashCode = hashCode();
        w.o(16);
        String string = Integer.toString(iHashCode, 16);
        i.d(string, "toString(this, checkRadix(radix))");
        sb.append(string);
        return sb.toString();
    }
}
