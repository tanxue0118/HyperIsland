package p042r;

import C.AbstractC0026n;
import E0.e;
import E0.j;
import p018h0.p;

/* JADX INFO: renamed from: r.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0316e implements InterfaceC0315d, InterfaceC0318g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4627b;

    public C0316e(float f) {
        this.f4626a = f;
        this.f4627b = f;
    }

    @Override // p042r.InterfaceC0315d, p042r.InterfaceC0318g
    public final float a() {
        return this.f4627b;
    }

    @Override // p042r.InterfaceC0315d
    public final void b(p pVar, int i2, int[] iArr, j jVar, int[] iArr2) {
        int i3;
        int iMin;
        if (iArr.length == 0) {
            return;
        }
        int iL = pVar.l(this.f4626a);
        boolean z2 = jVar == j.f733e;
        C0312a c0312a = AbstractC0320i.f4629a;
        if (z2) {
            i3 = 0;
            iMin = 0;
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i4 = iArr[length];
                int iMin2 = Math.min(i3, i2 - i4);
                iArr2[length] = iMin2;
                iMin = Math.min(iL, (i2 - iMin2) - i4);
                i3 = iArr2[length] + i4 + iMin;
            }
        } else {
            int length2 = iArr.length;
            int i5 = 0;
            i3 = 0;
            iMin = 0;
            int i6 = 0;
            while (i5 < length2) {
                int i7 = iArr[i5];
                int iMin3 = Math.min(i3, i2 - i7);
                iArr2[i6] = iMin3;
                int iMin4 = Math.min(iL, (i2 - iMin3) - i7);
                int i8 = iArr2[i6] + i7 + iMin4;
                i5++;
                i6++;
                iMin = iMin4;
                i3 = i8;
            }
        }
        int i9 = i3 - iMin;
        if (i9 < i2) {
            int iRound = Math.round((1 + (jVar != j.f732d ? (-1.0f) * (-1) : -1.0f)) * ((i2 - i9) / 2.0f));
            int length3 = iArr2.length;
            for (int i10 = 0; i10 < length3; i10++) {
                iArr2[i10] = iArr2[i10] + iRound;
            }
        }
    }

    @Override // p042r.InterfaceC0318g
    public final void c(int i2, p pVar, int[] iArr, int[] iArr2) {
        b(pVar, i2, iArr, j.f732d, iArr2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0316e)) {
            return false;
        }
        if (!e.a(this.f4626a, ((C0316e) obj).f4626a)) {
            return false;
        }
        Object obj2 = C0319h.f4628e;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return C0319h.f4628e.hashCode() + AbstractC0026n.c(Float.hashCode(this.f4626a) * 31, 31, true);
    }

    public final String toString() {
        return "Arrangement#spacedAligned(" + ((Object) e.b(this.f4626a)) + ", " + C0319h.f4628e + ')';
    }
}
