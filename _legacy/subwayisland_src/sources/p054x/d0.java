package p054x;

import A0.c;
import C.C0;
import C.C0005c0;
import C.C0006d;
import C.C0029o0;
import I1.i;
import L.k;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import p018h0.j;
import p023j.m;
import p023j.v;
import p028k1.q;
import p032m1.a;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements b0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final i f5276l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5278b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v f5279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicLong f5280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0352y f5281e;
    public c f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Q f5282g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0350w f5283h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0352y f5284i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C0352y f5285j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0029o0 f5286k;

    static {
        c0 c0Var = c0.f5269e;
        M m2 = M.f5211h;
        i iVar = k.f1363a;
        f5276l = new i(c0Var, 2, m2);
    }

    public d0(long j2) {
        v vVar = m.f2970a;
        this.f5279c = new v();
        this.f5280d = new AtomicLong(j2);
        v vVar2 = m.f2970a;
        w1.i.c(vVar2, "null cannot be cast to non-null type androidx.collection.LongObjectMap<V of androidx.collection.LongObjectMapKt.emptyLongObjectMap>");
        this.f5286k = C0006d.E(vVar2, C0005c0.f448i);
    }

    public final v a() {
        return (v) this.f5286k.getValue();
    }

    public final boolean b(j jVar, long j2, long j3, C0345q c0345q, boolean z2) {
        Q q2 = this.f5282g;
        if (q2 == null) {
            return true;
        }
        W w2 = q2.f5224e;
        long jA = W.a(w2, jVar, j2);
        long jA2 = W.a(w2, jVar, j3);
        w2.l(z2);
        return w2.o(jA, jA2, false, c0345q);
    }

    public final ArrayList c(j jVar) {
        boolean z2 = this.f5277a;
        ArrayList arrayList = this.f5278b;
        if (!z2) {
            q.c0(arrayList, new a(1, new C0(12, jVar)));
            this.f5277a = true;
        }
        return arrayList;
    }

    public final void d(C0341m c0341m) {
        int iNumberOfTrailingZeros;
        long j2 = c0341m.f5317a;
        v vVar = this.f5279c;
        if (vVar.b(j2)) {
            this.f5278b.remove(c0341m);
            long j3 = c0341m.f5317a;
            int iHashCode = Long.hashCode(j3) * (-862048943);
            int i2 = iHashCode ^ (iHashCode << 16);
            int i3 = i2 & 127;
            int i4 = vVar.f3003d;
            int i5 = (i2 >>> 7) & i4;
            int i6 = 0;
            loop0: while (true) {
                long[] jArr = vVar.f3000a;
                int i7 = i5 >> 3;
                int i8 = (i5 & 7) << 3;
                long j4 = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
                long j5 = (((long) i3) * 72340172838076673L) ^ j4;
                for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i5) & i4;
                    if (vVar.f3001b[iNumberOfTrailingZeros] == j3) {
                        break loop0;
                    }
                }
                if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                    iNumberOfTrailingZeros = -1;
                    break;
                } else {
                    i6 += 8;
                    i5 = (i5 + i6) & i4;
                }
            }
            if (iNumberOfTrailingZeros >= 0) {
                vVar.f3004e--;
                long[] jArr2 = vVar.f3000a;
                int i9 = vVar.f3003d;
                int i10 = iNumberOfTrailingZeros >> 3;
                int i11 = (iNumberOfTrailingZeros & 7) << 3;
                long j7 = (jArr2[i10] & (~(255 << i11))) | (254 << i11);
                jArr2[i10] = j7;
                jArr2[(((iNumberOfTrailingZeros - 7) & i9) + (i9 & 7)) >> 3] = j7;
                Object[] objArr = vVar.f3002c;
                Object obj = objArr[iNumberOfTrailingZeros];
                objArr[iNumberOfTrailingZeros] = null;
            }
            C0352y c0352y = this.f5285j;
            if (c0352y != null) {
                c0352y.j(Long.valueOf(j3));
            }
        }
    }
}
