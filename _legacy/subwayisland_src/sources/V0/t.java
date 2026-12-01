package V0;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f1835d = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P0.b f1837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f1838c = 0;

    public t(P0.b bVar, int i2) {
        this.f1837b = bVar;
        this.f1836a = i2;
    }

    public final int a(int i2) {
        W0.a aVarC = c();
        int iA = aVarC.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = aVarC.f1923b;
        int i3 = iA + aVarC.f1922a;
        return byteBuffer.getInt((i2 * 4) + byteBuffer.getInt(i3) + i3 + 4);
    }

    public final int b() {
        W0.a aVarC = c();
        int iA = aVarC.a(16);
        if (iA == 0) {
            return 0;
        }
        int i2 = iA + aVarC.f1922a;
        return aVarC.f1923b.getInt(aVarC.f1923b.getInt(i2) + i2);
    }

    public final W0.a c() {
        ThreadLocal threadLocal = f1835d;
        W0.a aVar = (W0.a) threadLocal.get();
        if (aVar == null) {
            aVar = new W0.a();
            threadLocal.set(aVar);
        }
        W0.b bVar = (W0.b) this.f1837b.f1567e;
        int iA = bVar.a(6);
        if (iA != 0) {
            int i2 = iA + bVar.f1922a;
            int i3 = (this.f1836a * 4) + bVar.f1923b.getInt(i2) + i2 + 4;
            int i4 = bVar.f1923b.getInt(i3) + i3;
            ByteBuffer byteBuffer = bVar.f1923b;
            aVar.f1923b = byteBuffer;
            if (byteBuffer != null) {
                aVar.f1922a = i4;
                int i5 = i4 - byteBuffer.getInt(i4);
                aVar.f1924c = i5;
                aVar.f1925d = aVar.f1923b.getShort(i5);
            } else {
                aVar.f1922a = 0;
                aVar.f1924c = 0;
                aVar.f1925d = 0;
            }
        }
        return aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        W0.a aVarC = c();
        int iA = aVarC.a(4);
        sb.append(Integer.toHexString(iA != 0 ? aVarC.f1923b.getInt(iA + aVarC.f1922a) : 0));
        sb.append(", codepoints:");
        int iB = b();
        for (int i2 = 0; i2 < iB; i2++) {
            sb.append(Integer.toHexString(a(i2)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
