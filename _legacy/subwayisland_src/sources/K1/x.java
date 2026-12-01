package K1;

import F1.J;
import F1.K;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1342b = AtomicIntegerFieldUpdater.newUpdater(x.class, "_size");
    private volatile int _size;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public J[] f1343a;

    public final void a(J j2) {
        j2.c((K) this);
        J[] jArr = this.f1343a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f1342b;
        if (jArr == null) {
            jArr = new J[4];
            this.f1343a = jArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= jArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(jArr, atomicIntegerFieldUpdater.get(this) * 2);
            w1.i.d(objArrCopyOf, "copyOf(this, newSize)");
            jArr = (J[]) objArrCopyOf;
            this.f1343a = jArr;
        }
        int i2 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i2 + 1);
        jArr[i2] = j2;
        j2.f778e = i2;
        c(i2);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075 A[LOOP:0: B:9:0x003a->B:21:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007a A[EDGE_INSN: B:24:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[EDGE_INSN: B:25:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    public final J b(int i2) {
        int i3;
        int i4;
        Object[] objArr;
        int i5;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.f1343a;
        w1.i.b(objArr2);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f1342b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i2 < atomicIntegerFieldUpdater.get(this)) {
            d(i2, atomicIntegerFieldUpdater.get(this));
            int i6 = (i2 - 1) / 2;
            if (i2 > 0) {
                J j2 = objArr2[i2];
                w1.i.b(j2);
                Object obj2 = objArr2[i6];
                w1.i.b(obj2);
                if (j2.compareTo(obj2) < 0) {
                    d(i2, i6);
                    c(i6);
                } else {
                    while (true) {
                        i3 = i2 * 2;
                        i4 = i3 + 1;
                        if (i4 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        objArr = this.f1343a;
                        w1.i.b(objArr);
                        i5 = i3 + 2;
                        if (i5 < atomicIntegerFieldUpdater.get(this)) {
                            comparable3 = objArr[i5];
                            w1.i.b(comparable3);
                            obj = objArr[i4];
                            w1.i.b(obj);
                            if (comparable3.compareTo(obj) >= 0) {
                                i5 = i4;
                            }
                        } else {
                            i5 = i4;
                        }
                        comparable = objArr[i2];
                        w1.i.b(comparable);
                        comparable2 = objArr[i5];
                        w1.i.b(comparable2);
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        d(i2, i5);
                        i2 = i5;
                    }
                }
            } else {
                while (true) {
                    i3 = i2 * 2;
                    i4 = i3 + 1;
                    if (i4 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                        break;
                    }
                    objArr = this.f1343a;
                    w1.i.b(objArr);
                    i5 = i3 + 2;
                    if (i5 < atomicIntegerFieldUpdater.get(this)) {
                        comparable3 = objArr[i5];
                        w1.i.b(comparable3);
                        obj = objArr[i4];
                        w1.i.b(obj);
                        if (comparable3.compareTo(obj) >= 0) {
                            i5 = i4;
                        }
                    } else {
                        i5 = i4;
                    }
                    comparable = objArr[i2];
                    w1.i.b(comparable);
                    comparable2 = objArr[i5];
                    w1.i.b(comparable2);
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    d(i2, i5);
                    i2 = i5;
                }
            }
        }
        J j3 = objArr2[atomicIntegerFieldUpdater.get(this)];
        w1.i.b(j3);
        j3.c(null);
        j3.f778e = -1;
        objArr2[atomicIntegerFieldUpdater.get(this)] = null;
        return j3;
    }

    public final void c(int i2) {
        while (i2 > 0) {
            J[] jArr = this.f1343a;
            w1.i.b(jArr);
            int i3 = (i2 - 1) / 2;
            J j2 = jArr[i3];
            w1.i.b(j2);
            J j3 = jArr[i2];
            w1.i.b(j3);
            if (j2.compareTo(j3) <= 0) {
                return;
            }
            d(i2, i3);
            i2 = i3;
        }
    }

    public final void d(int i2, int i3) {
        J[] jArr = this.f1343a;
        w1.i.b(jArr);
        J j2 = jArr[i3];
        w1.i.b(j2);
        J j3 = jArr[i2];
        w1.i.b(j3);
        jArr[i2] = j2;
        jArr[i3] = j3;
        j2.f778e = i2;
        j3.f778e = i3;
    }
}
