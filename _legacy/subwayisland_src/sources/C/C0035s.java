package C;

import java.util.Comparator;
import p024j0.C0190z;

/* JADX INFO: renamed from: C.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0035s implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f534a;

    public /* synthetic */ C0035s(int i2) {
        this.f534a = i2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f534a) {
            case 0:
                return w1.i.f(((V) obj).f420b, ((V) obj2).f420b);
            case 1:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i2 = 0; i2 < bArr.length; i2++) {
                    byte b2 = bArr[i2];
                    byte b3 = bArr2[i2];
                    if (b2 != b3) {
                        return b2 - b3;
                    }
                }
                return 0;
            case 2:
                C0190z c0190z = (C0190z) obj;
                C0190z c0190z2 = (C0190z) obj2;
                float f = c0190z.f3239A.f3096q.f3055A;
                float f2 = c0190z2.f3239A.f3096q.f3055A;
                return f == f2 ? w1.i.f(c0190z.r(), c0190z2.r()) : Float.compare(f, f2);
            case 3:
                return ((Number) p027k0.I.f.g(obj, obj2)).intValue();
            default:
                p025j1.f fVar = (p025j1.f) obj;
                p025j1.f fVar2 = (p025j1.f) obj2;
                return (((Number) fVar.f3276e).intValue() - ((Number) fVar.f3275d).intValue()) - (((Number) fVar2.f3276e).intValue() - ((Number) fVar2.f3275d).intValue());
        }
    }
}
