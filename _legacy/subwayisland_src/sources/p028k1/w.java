package p028k1;

import C.AbstractC0026n;
import C.AbstractC0040u0;
import C.C0006d;
import D.C;
import E0.c;
import O.n;
import O.o;
import U.a;
import U.e;
import V.I;
import V.q;
import V0.r;
import W0.b;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import p010d0.C0126d;
import p010d0.s;
import p018h0.j;
import p024j0.InterfaceC0172g;
import p024j0.InterfaceC0173h;
import p024j0.K;
import p024j0.X;
import p025j1.d;
import p025j1.f;
import p025j1.k;
import p025j1.m;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {
    public static final j A(j jVar) {
        j jVar2;
        j jVarK = jVar.K();
        while (true) {
            j jVar3 = jVarK;
            jVar2 = jVar;
            jVar = jVar3;
            if (jVar == null) {
                break;
            }
            jVarK = jVar.K();
        }
        X x2 = jVar2 instanceof X ? (X) jVar2 : null;
        if (x2 == null) {
            return jVar2;
        }
        X x3 = x2.f3170q;
        while (true) {
            X x4 = x3;
            X x5 = x2;
            x2 = x4;
            if (x2 == null) {
                return x5;
            }
            x3 = x2.f3170q;
        }
    }

    public static final int B(int[] iArr) {
        return Math.min(iArr[2] - iArr[0], iArr[3] - iArr[1]);
    }

    public static Object C(HashMap map, Object obj) {
        i.e(map, "<this>");
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static final boolean D(e eVar) {
        float fB = a.b(eVar.f1691e);
        long j2 = eVar.f1691e;
        if (fB == a.c(j2)) {
            float fB2 = a.b(j2);
            long j3 = eVar.f;
            if (fB2 == a.b(j3) && a.b(j2) == a.c(j3)) {
                float fB3 = a.b(j2);
                long j4 = eVar.f1692g;
                if (fB3 == a.b(j4) && a.b(j2) == a.c(j4)) {
                    float fB4 = a.b(j2);
                    long j5 = eVar.f1693h;
                    if (fB4 == a.b(j5) && a.b(j2) == a.c(j5)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean E(char c2) {
        return Character.isWhitespace(c2) || Character.isSpaceChar(c2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static d F(v1.a aVar) {
        k kVar = k.f3280a;
        m mVar = new m();
        mVar.f3282d = (w1.j) aVar;
        mVar.f3283e = kVar;
        return mVar;
    }

    public static p025j1.j G(v1.a aVar) {
        i.e(aVar, "initializer");
        return new p025j1.j(aVar);
    }

    public static int H(int i2) {
        if (i2 < 0) {
            return i2;
        }
        if (i2 < 3) {
            return i2 + 1;
        }
        if (i2 < 1073741824) {
            return (int) ((i2 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map I(f fVar) {
        i.e(fVar, "pair");
        Map mapSingletonMap = Collections.singletonMap(fVar.f3275d, fVar.f3276e);
        i.d(mapSingletonMap, "singletonMap(...)");
        return mapSingletonMap;
    }

    public static MappedByteBuffer J(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static final long K(float f, long j2) {
        return (Float.isNaN(f) || f >= 1.0f) ? j2 : q.b(q.d(j2) * f, j2);
    }

    public static final void L(float[] fArr, float[] fArr2, int i2, float[] fArr3) {
        if (i2 == 0) {
            p000a.a.S("At least one point must be provided");
            throw null;
        }
        int i3 = 2 >= i2 ? i2 - 1 : 2;
        int i4 = i3 + 1;
        float[][] fArr4 = new float[i4][];
        for (int i5 = 0; i5 < i4; i5++) {
            fArr4[i5] = new float[i2];
        }
        for (int i6 = 0; i6 < i2; i6++) {
            fArr4[0][i6] = 1.0f;
            for (int i7 = 1; i7 < i4; i7++) {
                fArr4[i7][i6] = fArr4[i7 - 1][i6] * fArr[i6];
            }
        }
        float[][] fArr5 = new float[i4][];
        for (int i8 = 0; i8 < i4; i8++) {
            fArr5[i8] = new float[i2];
        }
        float[][] fArr6 = new float[i4][];
        for (int i9 = 0; i9 < i4; i9++) {
            fArr6[i9] = new float[i4];
        }
        int i10 = 0;
        while (i10 < i4) {
            float[] fArr7 = fArr5[i10];
            float[] fArr8 = fArr4[i10];
            i.e(fArr8, "<this>");
            i.e(fArr7, "destination");
            System.arraycopy(fArr8, 0, fArr7, 0, i2);
            for (int i11 = 0; i11 < i10; i11++) {
                float[] fArr9 = fArr5[i11];
                float fV = v(fArr7, fArr9);
                for (int i12 = 0; i12 < i2; i12++) {
                    fArr7[i12] = fArr7[i12] - (fArr9[i12] * fV);
                }
            }
            float fSqrt = (float) Math.sqrt(v(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f = 1.0f / fSqrt;
            for (int i13 = 0; i13 < i2; i13++) {
                fArr7[i13] = fArr7[i13] * f;
            }
            float[] fArr10 = fArr6[i10];
            int i14 = 0;
            while (i14 < i4) {
                fArr10[i14] = i14 < i10 ? 0.0f : v(fArr7, fArr4[i14]);
                i14++;
            }
            i10++;
        }
        for (int i15 = i3; -1 < i15; i15--) {
            float fV2 = v(fArr5[i15], fArr2);
            float[] fArr11 = fArr6[i15];
            int i16 = i15 + 1;
            if (i16 <= i3) {
                int i17 = i3;
                while (true) {
                    fV2 -= fArr11[i17] * fArr3[i17];
                    if (i17 != i16) {
                        i17--;
                    }
                }
            }
            fArr3[i15] = fV2 / fArr11[i15];
        }
    }

    public static b M(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j2;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i2 = byteBufferDuplicate.getShort() & 65535;
        if (i2 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                j2 = -1;
                break;
            }
            int i4 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j2 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i4) {
                break;
            }
            i3++;
        }
        if (j2 != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j2 - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j3 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (int i5 = 0; i5 < j3; i5++) {
                int i6 = byteBufferDuplicate.getInt();
                long j4 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i6 || 1701669481 == i6) {
                    byteBufferDuplicate.position((int) (j4 + j2));
                    b bVar = new b();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    bVar.f1923b = byteBufferDuplicate;
                    bVar.f1922a = iPosition;
                    int i7 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    bVar.f1924c = i7;
                    bVar.f1925d = bVar.f1923b.getShort(i7);
                    return bVar;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    public static int N(float f) {
        if (Float.isNaN(f)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f);
    }

    public static final void O(C c2, int i2, int i3) {
        int i4 = 1 << i2;
        int i5 = c2.f609g;
        if ((i5 & i4) == 0) {
            c2.f609g = i4 | i5;
            c2.f606c[(c2.f607d - c2.e0().f598a) + i2] = i3;
        } else {
            C0006d.N("Already pushed argument " + c2.e0().b(i2));
            throw null;
        }
    }

    public static final void P(C c2, int i2, Object obj) {
        int i3 = 1 << i2;
        int i4 = c2.f610h;
        if ((i4 & i3) == 0) {
            c2.f610h = i3 | i4;
            c2.f608e[(c2.f - c2.e0().f599b) + i2] = obj;
        } else {
            C0006d.N("Already pushed argument " + c2.e0().c(i2));
            throw null;
        }
    }

    public static final long Q(long j2) {
        return p000a.a.c((int) (j2 >> 32), (int) (j2 & 4294967295L));
    }

    public static final String R(float f) {
        if (Float.isNaN(f)) {
            return "NaN";
        }
        if (Float.isInfinite(f)) {
            return f < 0.0f ? "-Infinity" : "Infinity";
        }
        int iMax = Math.max(1, 0);
        float fPow = (float) Math.pow(10.0f, iMax);
        float f2 = f * fPow;
        int i2 = (int) f2;
        if (f2 - i2 >= 0.5f) {
            i2++;
        }
        float f3 = i2 / fPow;
        return iMax > 0 ? String.valueOf(f3) : String.valueOf((int) f3);
    }

    public static c a() {
        return new c(1.0f, 1.0f);
    }

    public static final long b(int i2, int i3) {
        return (((long) i3) & 4294967295L) | (((long) i2) << 32);
    }

    public static final long c(int i2) {
        long j2 = (((long) i2) << 32) | (((long) 0) & 4294967295L);
        int i3 = p004b0.a.f2345n;
        return j2;
    }

    public static final int d(K k2, p018h0.f fVar) {
        K kE0 = k2.e0();
        if (kE0 == null) {
            p000a.a.T("Child of " + k2 + " cannot be null when calculating alignment line");
            throw null;
        }
        if (k2.l0().b().containsKey(fVar)) {
            Integer num = (Integer) k2.l0().b().get(fVar);
            if (num != null) {
                return num.intValue();
            }
            return Integer.MIN_VALUE;
        }
        int iA0 = kE0.a0(fVar);
        if (iA0 == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        kE0.f3114j = true;
        k2.f3115k = true;
        k2.p0();
        kE0.f3114j = false;
        k2.f3115k = false;
        return iA0 + ((int) (fVar instanceof p018h0.f ? kE0.n0() & 4294967295L : kE0.n0() >> 32));
    }

    public static final void e(int i2, List list) {
        int size = list.size();
        if (i2 < 0 || i2 >= size) {
            throw new IndexOutOfBoundsException("Index " + i2 + " is out of bounds. The list has " + size + " elements.");
        }
    }

    public static final void f(List list, int i2, int i3) {
        int size = list.size();
        if (i2 > i3) {
            throw new IllegalArgumentException("Indices are out of order. fromIndex (" + i2 + ") is greater than toIndex (" + i3 + ").");
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException(AbstractC0026n.f("fromIndex (", i2, ") is less than 0."));
        }
        if (i3 <= size) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i3 + ") is more than than the list size (" + size + ')');
    }

    public static final n g(InterfaceC0173h interfaceC0173h, int i2) {
        n nVar = ((n) interfaceC0173h).f1546d.f1550i;
        if (nVar == null || (nVar.f1548g & i2) == 0) {
            return null;
        }
        while (nVar != null) {
            int i3 = nVar.f;
            if ((i3 & 2) != 0) {
                return null;
            }
            if ((i3 & i2) != 0) {
                return nVar;
            }
            nVar = nVar.f1550i;
        }
        return null;
    }

    public static final boolean h(Object[] objArr, int i2, int i3, List list) {
        if (i3 != list.size()) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!i.a(objArr[i2 + i4], list.get(i4))) {
                return false;
            }
        }
        return true;
    }

    public static final String i(Object[] objArr, int i2, int i3, g gVar) {
        StringBuilder sb = new StringBuilder((i3 * 3) + 2);
        sb.append("[");
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i2 + i4];
            if (obj == gVar) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        String string = sb.toString();
        i.d(string, "toString(...)");
        return string;
    }

    public static final void j(p012e0.c cVar, s sVar) {
        boolean zA = p010d0.q.a(sVar);
        p012e0.b bVar = cVar.f2520b;
        p012e0.b bVar2 = cVar.f2519a;
        if (zA) {
            p012e0.a[] aVarArr = bVar2.f2515d;
            k.f0(aVarArr, 0, aVarArr.length);
            bVar2.f2516e = 0;
            p012e0.a[] aVarArr2 = bVar.f2515d;
            k.f0(aVarArr2, 0, aVarArr2.length);
            bVar.f2516e = 0;
            cVar.f2521c = 0L;
        }
        boolean zC = p010d0.q.c(sVar);
        long j2 = sVar.f2461b;
        if (!zC) {
            List list = sVar.f2469k;
            if (list == null) {
                list = t.f3712d;
            }
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0126d c0126d = (C0126d) list.get(i2);
                long j3 = c0126d.f2428a;
                long j4 = c0126d.f2430c;
                bVar2.a(U.c.d(j4), j3);
                bVar.a(U.c.e(j4), j3);
            }
            long j5 = sVar.f2470l;
            bVar2.a(U.c.d(j5), j2);
            bVar.a(U.c.e(j5), j2);
        }
        if (p010d0.q.c(sVar) && j2 - cVar.f2521c > 40) {
            p012e0.a[] aVarArr3 = bVar2.f2515d;
            k.f0(aVarArr3, 0, aVarArr3.length);
            bVar2.f2516e = 0;
            p012e0.a[] aVarArr4 = bVar.f2515d;
            k.f0(aVarArr4, 0, aVarArr4.length);
            bVar.f2516e = 0;
            cVar.f2521c = 0L;
        }
        cVar.f2521c = j2;
    }

    public static final U.d k(j jVar) {
        j jVarK = jVar.K();
        return jVarK != null ? jVarK.N(jVar, true) : new U.d(0.0f, 0.0f, (int) (jVar.m() >> 32), (int) (jVar.m() & 4294967295L));
    }

    public static final U.d l(j jVar) {
        j jVarA = A(jVar);
        float fM = (int) (jVarA.m() >> 32);
        float fM2 = (int) (jVarA.m() & 4294967295L);
        U.d dVarN = A(jVar).N(jVar, true);
        float f = dVarN.f1683a;
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > fM) {
            f = fM;
        }
        float f2 = dVarN.f1684b;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 > fM2) {
            f2 = fM2;
        }
        float f3 = dVarN.f1685c;
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        if (f3 <= fM) {
            fM = f3;
        }
        float f4 = dVarN.f1686d;
        float f5 = f4 >= 0.0f ? f4 : 0.0f;
        if (f5 <= fM2) {
            fM2 = f5;
        }
        if (f == fM || f2 == fM2) {
            return U.d.f1682e;
        }
        long jZ = jVarA.z(p000a.a.b(f, f2));
        long jZ2 = jVarA.z(p000a.a.b(fM, f2));
        long jZ3 = jVarA.z(p000a.a.b(fM, fM2));
        long jZ4 = jVarA.z(p000a.a.b(f, fM2));
        float fD = U.c.d(jZ);
        float fD2 = U.c.d(jZ2);
        float fD3 = U.c.d(jZ4);
        float fD4 = U.c.d(jZ3);
        float fMin = Math.min(fD, Math.min(fD2, Math.min(fD3, fD4)));
        float fMax = Math.max(fD, Math.max(fD2, Math.max(fD3, fD4)));
        float fE = U.c.e(jZ);
        float fE2 = U.c.e(jZ2);
        float fE3 = U.c.e(jZ4);
        float fE4 = U.c.e(jZ3);
        return new U.d(fMin, Math.min(fE, Math.min(fE2, Math.min(fE3, fE4))), fMax, Math.max(fE, Math.max(fE2, Math.max(fE3, fE4))));
    }

    public static final void m(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException(AbstractC0026n.g("index: ", i2, ", size: ", i3));
        }
    }

    public static final void n(int i2, int i3) {
        if (i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException(AbstractC0026n.g("index: ", i2, ", size: ", i3));
        }
    }

    public static void o(int i2) {
        if (2 > i2 || i2 >= 37) {
            throw new IllegalArgumentException("radix " + i2 + " was not in valid range " + new B1.d(2, 36, 1));
        }
    }

    public static void p(int i2, int i3, int i4) {
        if (i2 >= 0 && i3 <= i4) {
            if (i2 > i3) {
                throw new IllegalArgumentException(AbstractC0026n.g("fromIndex: ", i2, " > toIndex: ", i3));
            }
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i2 + ", toIndex: " + i3 + ", size: " + i4);
    }

    public static final void q(int i2, int i3, int i4) {
        if (i2 >= 0 && i3 <= i4) {
            if (i2 > i3) {
                throw new IllegalArgumentException(AbstractC0026n.g("fromIndex: ", i2, " > toIndex: ", i3));
            }
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i2 + ", toIndex: " + i3 + ", size: " + i4);
    }

    public static final o r(o oVar, I i2) {
        return androidx.compose.ui.graphics.a.a(oVar, 0.0f, 0.0f, i2, true, 124927);
    }

    public static final int s(long j2, long j3) {
        boolean z2 = ((int) (j2 & 4294967295L)) != 0;
        if (z2 != (((int) (4294967295L & j3)) != 0)) {
            return z2 ? -1 : 1;
        }
        return (int) Math.signum(Float.intBitsToFloat((int) (j2 >> 32)) - Float.intBitsToFloat((int) (j3 >> 32)));
    }

    public static r t(Context context) {
        ProviderInfo providerInfo;
        P0.b bVar;
        ApplicationInfo applicationInfo;
        PackageManager packageManager = context.getPackageManager();
        p000a.a.j(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            bVar = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArr = packageManager.getPackageInfo(str2, 64).signatures;
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArr) {
                    arrayList.add(signature.toByteArray());
                }
                bVar = new P0.b(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e2) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e2);
                bVar = null;
            }
        }
        if (bVar == null) {
            return null;
        }
        return new r(new V0.q(context, bVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object u(InterfaceC0172g interfaceC0172g, AbstractC0040u0 abstractC0040u0) {
        if (!((n) interfaceC0172g).f1546d.f1557p) {
            p000a.a.T("Cannot read CompositionLocal because the Modifier node is not currently attached.");
            throw null;
        }
        K.d dVar = (K.d) p000a.a.L(interfaceC0172g).f3269x;
        dVar.getClass();
        return C0006d.F(dVar, abstractC0040u0);
    }

    public static final float v(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f = 0.0f;
        for (int i2 = 0; i2 < length; i2++) {
            f += fArr[i2] * fArr2[i2];
        }
        return f;
    }

    public static final boolean w(char c2, char c3, boolean z2) {
        if (c2 == c3) {
            return true;
        }
        if (!z2) {
            return false;
        }
        char upperCase = Character.toUpperCase(c2);
        char upperCase2 = Character.toUpperCase(c3);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static final boolean x(int i2, int i3) {
        return i2 == i3;
    }

    public static final boolean y(int i2, int i3) {
        return i2 == i3;
    }

    public static String z(List list, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb.append(((Character) obj).charValue());
            } else {
                sb.append((CharSequence) String.valueOf(obj));
            }
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }
}
