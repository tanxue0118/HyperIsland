package p056y;

import A0.o;
import F1.AbstractC0077y;
import F1.C0064k;
import U.c;
import U.f;
import V.q;
import X.b;
import java.lang.reflect.InvocationTargetException;
import p000a.a;
import p023j.A;
import p024j0.B;
import p025j1.l;
import p030m.C0245d;
import p040q.i;
import p040q.k;
import p058z.n;

/* JADX INFO: renamed from: y.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0357d extends w {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final A f5418A;

    public C0357d(i iVar, boolean z2, float f, A0.i iVar2, n nVar) {
        super(iVar, z2, f, iVar2, nVar);
        this.f5418A = new A();
    }

    @Override // O.n
    public final void p0() {
        this.f5418A.a();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0074 A[LOOP:0: B:5:0x0012->B:27:0x0074, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0077 A[EDGE_INSN: B:35:0x0077->B:28:0x0077 BREAK  A[LOOP:0: B:5:0x0012->B:27:0x0074], SYNTHETIC] */
    @Override // p056y.w
    public final void v0(k kVar, long j2, float f) throws IllegalAccessException, InvocationTargetException {
        int i2;
        Object objD0;
        A a2 = this.f5418A;
        Object[] objArr = a2.f2921b;
        Object[] objArr2 = a2.f2922c;
        long[] jArr = a2.f2920a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j3 = jArr[i3];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8;
                    int i5 = 8 - ((~(i3 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((255 & j3) < 128) {
                            int i7 = (i3 << 3) + i6;
                            Object obj = objArr[i7];
                            p pVar = (p) objArr2[i7];
                            pVar.f5456k.setValue(Boolean.TRUE);
                            l lVar = l.f3281a;
                            do {
                                C0064k c0064k = pVar.f5454i;
                                objD0 = c0064k.d0(c0064k.Q(), lVar);
                                if (objD0 == AbstractC0077y.f848d || objD0 == AbstractC0077y.f849e) {
                                    break;
                                }
                            } while (objD0 == AbstractC0077y.f);
                            i2 = 8;
                        } else {
                            i2 = i4;
                        }
                        j3 >>= i2;
                        i6++;
                        i4 = i2;
                    }
                    if (i5 != i4) {
                        break;
                    } else if (i3 != length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        boolean z2 = this.f5473r;
        p pVar2 = new p(z2 ? new c(kVar.f4505a) : null, f, z2);
        a2.i(kVar, pVar2);
        AbstractC0077y.o(k0(), null, 0, new C0356c(pVar2, this, kVar, null), 3);
        a.x(this);
    }

    @Override // p056y.w
    public final void w0(B b2) {
        float f;
        long[] jArr;
        Object[] objArr;
        Object[] objArr2;
        int i2;
        float f2;
        int i3;
        C0357d c0357d = this;
        float f3 = ((h) c0357d.f5476u.d()).f5430d;
        if (f3 == 0.0f) {
            return;
        }
        A a2 = c0357d.f5418A;
        Object[] objArr3 = a2.f2921b;
        Object[] objArr4 = a2.f2922c;
        long[] jArr2 = a2.f2920a;
        int length = jArr2.length - 2;
        if (length < 0) {
            return;
        }
        int i4 = 0;
        while (true) {
            long j2 = jArr2[i4];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8;
                int i6 = 8 - ((~(i4 - length)) >>> 31);
                int i7 = 0;
                while (i7 < i6) {
                    if ((255 & j2) < 128) {
                        int i8 = (i4 << 3) + i7;
                        Object obj = objArr3[i8];
                        p pVar = (p) objArr4[i8];
                        long jB = q.b(f3, c0357d.f5475t.v());
                        Float f4 = pVar.f5450d;
                        b bVar = b2.f3029d;
                        if (f4 == null) {
                            long jA = bVar.a();
                            float f5 = q.f5457a;
                            pVar.f5450d = Float.valueOf(Math.max(f.d(jA), f.b(jA)) * 0.3f);
                        }
                        if (pVar.f5447a == null) {
                            f2 = f3;
                            pVar.f5447a = new c(bVar.O());
                        } else {
                            f2 = f3;
                        }
                        if (pVar.f5451e == null) {
                            pVar.f5451e = new c(a.b(f.d(bVar.a()) / 2.0f, f.b(bVar.a()) / 2.0f));
                        }
                        float fFloatValue = (!((Boolean) pVar.f5456k.getValue()).booleanValue() || ((Boolean) pVar.f5455j.getValue()).booleanValue()) ? ((Number) pVar.f.c()).floatValue() : 1.0f;
                        Float f6 = pVar.f5450d;
                        w1.i.b(f6);
                        float fFloatValue2 = f6.floatValue();
                        float fFloatValue3 = ((Number) pVar.f5452g.c()).floatValue();
                        float f7 = 1;
                        float f8 = (fFloatValue3 * pVar.f5448b) + ((f7 - fFloatValue3) * fFloatValue2);
                        c cVar = pVar.f5447a;
                        w1.i.b(cVar);
                        float fD = c.d(cVar.f1681a);
                        c cVar2 = pVar.f5451e;
                        w1.i.b(cVar2);
                        float fD2 = c.d(cVar2.f1681a);
                        C0245d c0245d = pVar.f5453h;
                        float fFloatValue4 = ((Number) c0245d.c()).floatValue();
                        float f9 = (fFloatValue4 * fD2) + ((f7 - fFloatValue4) * fD);
                        c cVar3 = pVar.f5447a;
                        w1.i.b(cVar3);
                        float fE = c.e(cVar3.f1681a);
                        c cVar4 = pVar.f5451e;
                        w1.i.b(cVar4);
                        float fE2 = c.e(cVar4.f1681a);
                        float fFloatValue5 = ((Number) c0245d.c()).floatValue();
                        long jB2 = a.b(f9, (fFloatValue5 * fE2) + ((f7 - fFloatValue5) * fE));
                        long jB3 = q.b(q.d(jB) * fFloatValue, jB);
                        if (pVar.f5449c) {
                            float fD3 = f.d(bVar.a());
                            float fB = f.b(bVar.a());
                            o oVar = bVar.f1931e;
                            long jI = oVar.i();
                            oVar.f().i();
                            try {
                                ((o) ((A0.i) oVar.f40a).f33e).f().n(0.0f, 0.0f, fD3, fB, 1);
                                b2.S(jB3, f8, (124 & 4) != 0 ? b2.O() : jB2, 1.0f, X.f.f1934b, null, 3);
                                oVar.f().a();
                                oVar.r(jI);
                            } catch (Throwable th) {
                                oVar.f().a();
                                oVar.r(jI);
                                throw th;
                            }
                        } else {
                            b2.S(jB3, f8, (124 & 4) != 0 ? b2.O() : jB2, 1.0f, X.f.f1934b, null, 3);
                        }
                        i3 = 8;
                    } else {
                        f2 = f3;
                        jArr2 = jArr2;
                        i3 = i5;
                    }
                    j2 >>= i3;
                    i7++;
                    i5 = i3;
                    jArr2 = jArr2;
                    i4 = i4;
                    f3 = f2;
                    objArr3 = objArr3;
                    objArr4 = objArr4;
                    i6 = i6;
                    c0357d = this;
                }
                f = f3;
                jArr = jArr2;
                objArr = objArr3;
                objArr2 = objArr4;
                int i9 = i4;
                if (i6 != i5) {
                    return;
                } else {
                    i2 = i9;
                }
            } else {
                f = f3;
                jArr = jArr2;
                objArr = objArr3;
                objArr2 = objArr4;
                i2 = i4;
            }
            if (i2 == length) {
                return;
            }
            i4 = i2 + 1;
            c0357d = this;
            jArr2 = jArr;
            f3 = f;
            objArr3 = objArr;
            objArr4 = objArr2;
        }
    }

    @Override // p056y.w
    public final void y0(k kVar) throws IllegalAccessException, InvocationTargetException {
        Object objD0;
        p pVar = (p) this.f5418A.e(kVar);
        if (pVar != null) {
            pVar.f5456k.setValue(Boolean.TRUE);
            l lVar = l.f3281a;
            do {
                C0064k c0064k = pVar.f5454i;
                objD0 = c0064k.d0(c0064k.Q(), lVar);
                if (objD0 == AbstractC0077y.f848d || objD0 == AbstractC0077y.f849e) {
                    return;
                }
            } while (objD0 == AbstractC0077y.f);
        }
    }
}
