package D;

import C.C0043w;
import C.O0;

/* JADX INFO: loaded from: classes.dex */
public abstract class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f599b;

    public A(int i2, int i3) {
        this.f598a = i2;
        this.f599b = i3;
    }

    public abstract void a(B b2, A0.o oVar, O0 o2, C0043w c0043w);

    public String b(int i2) {
        return "IntParameter(" + i2 + ')';
    }

    public String c(int i2) {
        return "ObjectParameter(" + i2 + ')';
    }

    public final String toString() {
        String strB = w1.u.a(getClass()).b();
        return strB == null ? "" : strB;
    }

    public /* synthetic */ A(int i2, int i3, int i4) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3);
    }
}
