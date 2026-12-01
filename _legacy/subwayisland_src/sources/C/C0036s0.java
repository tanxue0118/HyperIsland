package C;

import java.util.ArrayList;

/* JADX INFO: renamed from: C.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0036s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p023j.s f539e;
    public final p025j1.j f;

    public C0036s0(int i2, ArrayList arrayList) {
        this.f535a = arrayList;
        this.f536b = i2;
        if (!(i2 >= 0)) {
            C0006d.M("Invalid start index");
            throw null;
        }
        this.f538d = new ArrayList();
        p023j.s sVar = new p023j.s();
        int size = arrayList.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            X x2 = (X) this.f535a.get(i4);
            int i5 = x2.f429c;
            int i6 = x2.f430d;
            sVar.h(i5, new Q(i4, i3, i6));
            i3 += i6;
        }
        this.f539e = sVar;
        this.f = p028k1.w.G(new C0034r0(0, this));
    }

    public final boolean a(int i2, int i3) {
        int i4;
        p023j.s sVar = this.f539e;
        Q q2 = (Q) sVar.e(i2);
        if (q2 == null) {
            return false;
        }
        int i5 = q2.f398b;
        int i6 = i3 - q2.f399c;
        q2.f399c = i3;
        if (i6 == 0) {
            return true;
        }
        Object[] objArr = sVar.f2987c;
        long[] jArr = sVar.f2985a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i7 = 0;
        while (true) {
            long j2 = jArr[i7];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i8 = 8 - ((~(i7 - length)) >>> 31);
                for (int i9 = 0; i9 < i8; i9++) {
                    if ((255 & j2) < 128) {
                        Q q3 = (Q) objArr[(i7 << 3) + i9];
                        if (q3.f398b >= i5 && !q3.equals(q2) && (i4 = q3.f398b + i6) >= 0) {
                            q3.f398b = i4;
                        }
                    }
                    j2 >>= 8;
                }
                if (i8 != 8) {
                    return true;
                }
            }
            if (i7 == length) {
                return true;
            }
            i7++;
        }
    }
}
