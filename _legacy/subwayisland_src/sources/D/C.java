package D;

import C.C0006d;
import C.C0043w;
import C.O0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class C extends p000a.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f605b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f607d;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f609g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f610h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public A[] f604a = new A[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f606c = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f608e = new Object[16];

    public static final int Z(C c2, int i2) {
        c2.getClass();
        if (i2 == 0) {
            return 0;
        }
        return (-1) >>> (32 - i2);
    }

    public final void a0() {
        this.f605b = 0;
        this.f607d = 0;
        p028k1.k.f0(this.f608e, 0, this.f);
        this.f = 0;
    }

    public final void b0(A0.o oVar, O0 o2, C0043w c0043w) {
        C c2;
        int i2;
        if (d0()) {
            B b2 = new B(this);
            do {
                c2 = b2.f603d;
                A a2 = c2.f604a[b2.f600a];
                w1.i.b(a2);
                a2.a(b2, oVar, o2, c0043w);
                int i3 = b2.f600a;
                if (i3 >= c2.f605b) {
                    break;
                }
                A a3 = c2.f604a[i3];
                w1.i.b(a3);
                b2.f601b += a3.f598a;
                b2.f602c += a3.f599b;
                i2 = b2.f600a + 1;
                b2.f600a = i2;
            } while (i2 < c2.f605b);
        }
        a0();
    }

    public final boolean c0() {
        return this.f605b == 0;
    }

    public final boolean d0() {
        return this.f605b != 0;
    }

    public final A e0() {
        A a2 = this.f604a[this.f605b - 1];
        w1.i.b(a2);
        return a2;
    }

    public final void f0(A a2) {
        int i2 = a2.f598a;
        int i3 = a2.f599b;
        if (i2 == 0 && i3 == 0) {
            g0(a2);
            return;
        }
        C0006d.M("Cannot push " + a2 + " without arguments because it expects " + i2 + " ints and " + i3 + " objects.");
        throw null;
    }

    public final void g0(A a2) {
        this.f609g = 0;
        this.f610h = 0;
        int i2 = this.f605b;
        A[] aArr = this.f604a;
        if (i2 == aArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(aArr, i2 + (i2 > 1024 ? 1024 : i2));
            w1.i.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f604a = (A[]) objArrCopyOf;
        }
        int i3 = this.f607d + a2.f598a;
        int[] iArr = this.f606c;
        int length = iArr.length;
        if (i3 > length) {
            int i4 = length + (length > 1024 ? 1024 : length);
            if (i4 >= i3) {
                i3 = i4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i3);
            w1.i.d(iArrCopyOf, "copyOf(this, newSize)");
            this.f606c = iArrCopyOf;
        }
        int i5 = this.f;
        int i6 = a2.f599b;
        int i7 = i5 + i6;
        Object[] objArr = this.f608e;
        int length2 = objArr.length;
        if (i7 > length2) {
            int i8 = length2 + (length2 <= 1024 ? length2 : 1024);
            if (i8 >= i7) {
                i7 = i8;
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, i7);
            w1.i.d(objArrCopyOf2, "copyOf(this, newSize)");
            this.f608e = objArrCopyOf2;
        }
        A[] aArr2 = this.f604a;
        int i9 = this.f605b;
        this.f605b = i9 + 1;
        aArr2[i9] = a2;
        this.f607d += a2.f598a;
        this.f += i6;
    }
}
