package A0;

import C.AbstractC0002b;
import C.C0006d;
import C.C0034r0;
import T.t;
import V0.p;
import V0.s;
import android.text.TextPaint;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import p023j.F;
import p023j.v;
import p023j.z;
import p024j0.C0190z;
import p027k0.C0234w;

/* JADX INFO: loaded from: classes.dex */
public final class o implements L.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f40a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f41b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f42c;

    public /* synthetic */ o(Object obj, Object obj2, Object obj3) {
        this.f40a = obj;
        this.f41b = obj2;
        this.f42c = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b4  */
    public void a(long j2, List list, boolean z2) {
        long[] jArr;
        long[] jArr2;
        int i2;
        p010d0.g gVar;
        Object objE;
        Object obj;
        p010d0.h hVar = (p010d0.h) this.f41b;
        v vVar = (v) this.f42c;
        int i3 = 0;
        vVar.f3004e = 0;
        long[] jArr3 = vVar.f3000a;
        char c2 = 7;
        if (jArr3 != F.f2944a) {
            p028k1.k.g0(jArr3);
            long[] jArr4 = vVar.f3000a;
            int i4 = vVar.f3003d;
            int i5 = i4 >> 3;
            long j3 = 255 << ((i4 & 7) << 3);
            jArr4[i5] = (jArr4[i5] & (~j3)) | j3;
        }
        p028k1.k.f0(vVar.f3002c, 0, vVar.f3003d);
        vVar.f = F.c(vVar.f3003d) - vVar.f3004e;
        int size = list.size();
        p010d0.h hVar2 = hVar;
        int i6 = 0;
        boolean z3 = true;
        while (i6 < size) {
            O.n nVar = (O.n) list.get(i6);
            if (z3) {
                E.d dVar = hVar2.f2444a;
                int i7 = dVar.f;
                if (i7 <= 0) {
                    obj = null;
                    break;
                }
                Object[] objArr = dVar.f706d;
                int i8 = i3;
                while (true) {
                    obj = objArr[i8];
                    if (w1.i.a(((p010d0.g) obj).f2437b, nVar)) {
                        break;
                    }
                    int i9 = i8 + 1;
                    if (i9 >= i7) {
                        obj = null;
                        break;
                    }
                    i8 = i9;
                }
                gVar = (p010d0.g) obj;
                if (gVar != null) {
                    gVar.f2442h = true;
                    gVar.f2438c.a(j2);
                    Object objE2 = vVar.e(j2);
                    if (objE2 == null) {
                        objE2 = new z();
                        int iC = vVar.c(j2);
                        vVar.f3001b[iC] = j2;
                        vVar.f3002c[iC] = objE2;
                    }
                    ((z) objE2).a(gVar);
                } else {
                    z3 = false;
                    gVar = new p010d0.g(nVar);
                    gVar.f2438c.a(j2);
                    objE = vVar.e(j2);
                    if (objE == null) {
                        objE = new z();
                        int iC2 = vVar.c(j2);
                        vVar.f3001b[iC2] = j2;
                        vVar.f3002c[iC2] = objE;
                    }
                    ((z) objE).a(gVar);
                    hVar2.f2444a.b(gVar);
                }
            } else {
                gVar = new p010d0.g(nVar);
                gVar.f2438c.a(j2);
                objE = vVar.e(j2);
                if (objE == null) {
                    objE = new z();
                    int iC3 = vVar.c(j2);
                    vVar.f3001b[iC3] = j2;
                    vVar.f3002c[iC3] = objE;
                }
                ((z) objE).a(gVar);
                hVar2.f2444a.b(gVar);
            }
            hVar2 = gVar;
            i6++;
            i3 = 0;
        }
        if (!z2) {
            return;
        }
        long[] jArr5 = vVar.f3001b;
        Object[] objArr2 = vVar.f3002c;
        long[] jArr6 = vVar.f3000a;
        int length = jArr6.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j4 = jArr6[i10];
            if ((((~j4) << c2) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8;
                int i12 = 8 - ((~(i10 - length)) >>> 31);
                int i13 = 0;
                while (i13 < i12) {
                    if ((j4 & 255) < 128) {
                        int i14 = (i10 << 3) + i13;
                        long j5 = jArr5[i14];
                        z zVar = (z) objArr2[i14];
                        E.d dVar2 = hVar.f2444a;
                        int i15 = dVar2.f;
                        if (i15 > 0) {
                            Object[] objArr3 = dVar2.f706d;
                            int i16 = 0;
                            while (true) {
                                jArr2 = jArr6;
                                ((p010d0.g) objArr3[i16]).i(j5, zVar);
                                int i17 = i16 + 1;
                                if (i17 >= i15) {
                                    break;
                                }
                                i16 = i17;
                                jArr6 = jArr2;
                            }
                        } else {
                            jArr2 = jArr6;
                        }
                        i2 = 8;
                    } else {
                        jArr2 = jArr6;
                        i2 = i11;
                    }
                    j4 >>= i2;
                    i13++;
                    i11 = i2;
                    jArr6 = jArr2;
                }
                jArr = jArr6;
                if (i12 != i11) {
                    return;
                }
            } else {
                jArr = jArr6;
            }
            if (i10 == length) {
                return;
            }
            i10++;
            jArr6 = jArr;
            c2 = 7;
        }
    }

    public void b() {
        ((ArrayList) this.f41b).clear();
        this.f42c = (C0190z) this.f40a;
        C0190z c0190z = (C0190z) this.f40a;
        I1.i iVar = c0190z.f3253h;
        int i2 = ((E.d) iVar.f1145e).f;
        while (true) {
            i2--;
            E.d dVar = (E.d) iVar.f1145e;
            if (-1 >= i2) {
                dVar.g();
                ((C0034r0) iVar.f).d();
                return;
            }
            c0190z.D((C0190z) dVar.f706d[i2]);
        }
    }

    public boolean c(t tVar, boolean z2) {
        boolean z3;
        boolean z4;
        p010d0.h hVar = (p010d0.h) this.f41b;
        if (!hVar.a((p023j.o) tVar.f1671b, (p018h0.j) this.f40a, tVar, z2)) {
            return false;
        }
        E.d dVar = hVar.f2444a;
        int i2 = dVar.f;
        if (i2 > 0) {
            Object[] objArr = dVar.f706d;
            int i3 = 0;
            z3 = false;
            do {
                z3 = ((p010d0.g) objArr[i3]).h(tVar, z2) || z3;
                i3++;
            } while (i3 < i2);
        } else {
            z3 = false;
        }
        int i4 = dVar.f;
        if (i4 > 0) {
            Object[] objArr2 = dVar.f706d;
            int i5 = 0;
            z4 = false;
            do {
                z4 = ((p010d0.g) objArr2[i5]).g(tVar) || z4;
                i5++;
            } while (i5 < i4);
        } else {
            z4 = false;
        }
        hVar.c(tVar);
        return z4 || z3;
    }

    public void d(Object obj) {
        ((ArrayList) this.f41b).add(this.f42c);
        this.f42c = obj;
    }

    public Object e() {
        long id = Thread.currentThread().getId();
        if (id == AbstractC0002b.f441a) {
            return this.f41b;
        }
        K.e eVar = (K.e) ((AtomicReference) this.f40a).get();
        int iA = eVar.a(id);
        if (iA >= 0) {
            return eVar.f1297c[iA];
        }
        return null;
    }

    public V.o f() {
        return ((X.b) this.f42c).f1930d.f1928c;
    }

    public E0.b g() {
        return ((X.b) this.f42c).f1930d.f1926a;
    }

    public E0.j h() {
        return ((X.b) this.f42c).f1930d.f1927b;
    }

    public long i() {
        return ((X.b) this.f42c).f1930d.f1929d;
    }

    public boolean j(CharSequence charSequence, int i2, int i3, V0.t tVar) {
        if ((tVar.f1838c & 3) == 0) {
            V0.c cVar = (V0.c) this.f42c;
            W0.a aVarC = tVar.c();
            int iA = aVarC.a(8);
            if (iA != 0) {
                aVarC.f1923b.getShort(iA + aVarC.f1922a);
            }
            cVar.getClass();
            ThreadLocal threadLocal = V0.c.f1789b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i2 < i3) {
                sb.append(charSequence.charAt(i2));
                i2++;
            }
            TextPaint textPaint = cVar.f1790a;
            String string = sb.toString();
            int i4 = M0.b.f1460a;
            boolean zA = M0.a.a(textPaint, string);
            int i5 = tVar.f1838c & 4;
            tVar.f1838c = zA ? i5 | 2 : i5 | 1;
        }
        return (tVar.f1838c & 3) == 2;
    }

    public boolean k() {
        o oVar;
        return ((p055x0.t) this.f40a).f5386d != this.f42c || ((oVar = (o) this.f41b) != null && oVar.k());
    }

    public void l() {
        C0234w c0234w = ((C0190z) this.f40a).f3257l;
        if (c0234w != null) {
            c0234w.u();
        }
    }

    public Object m(CharSequence charSequence, int i2, int i3, int i4, boolean z2, V0.n nVar) {
        int i5;
        char c2;
        p pVar = new p((s) ((P0.b) this.f41b).f1568g);
        int iCodePointAt = Character.codePointAt(charSequence, i2);
        boolean zC = true;
        int i6 = 0;
        int iCharCount = i2;
        loop0: while (true) {
            i5 = iCharCount;
            while (true) {
                if (iCharCount < i3 && i6 < i4 && zC) {
                    SparseArray sparseArray = ((s) pVar.f).f1833a;
                    s sVar = sparseArray == null ? null : (s) sparseArray.get(iCodePointAt);
                    if (pVar.f1817b == 2) {
                        if (sVar != null) {
                            pVar.f = sVar;
                            pVar.f1819d++;
                        } else {
                            if (iCodePointAt == 65038) {
                                pVar.d();
                            } else if (iCodePointAt != 65039) {
                                s sVar2 = (s) pVar.f;
                                if (sVar2.f1834b != null) {
                                    if (pVar.f1819d != 1) {
                                        pVar.f1821g = sVar2;
                                        pVar.d();
                                    } else if (pVar.e()) {
                                        pVar.f1821g = (s) pVar.f;
                                        pVar.d();
                                    } else {
                                        pVar.d();
                                    }
                                    c2 = 3;
                                } else {
                                    pVar.d();
                                }
                            }
                            c2 = 1;
                        }
                        c2 = 2;
                    } else if (sVar == null) {
                        pVar.d();
                        c2 = 1;
                    } else {
                        pVar.f1817b = 2;
                        pVar.f = sVar;
                        pVar.f1819d = 1;
                        c2 = 2;
                    }
                    pVar.f1818c = iCodePointAt;
                    if (c2 == 1) {
                        iCharCount = Character.charCount(Character.codePointAt(charSequence, i5)) + i5;
                        if (iCharCount >= i3) {
                            break;
                        }
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        break;
                    }
                    if (c2 == 2) {
                        int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                        if (iCharCount2 < i3) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                        }
                        iCharCount = iCharCount2;
                    } else if (c2 == 3) {
                        if (!z2 && j(charSequence, i5, iCharCount, ((s) pVar.f1821g).f1834b)) {
                            break;
                        }
                        zC = nVar.c(charSequence, i5, iCharCount, ((s) pVar.f1821g).f1834b);
                        i6++;
                        break;
                    }
                } else {
                    break loop0;
                }
            }
        }
        if (pVar.f1817b == 2 && ((s) pVar.f).f1834b != null && ((pVar.f1819d > 1 || pVar.e()) && i6 < i4 && zC && (z2 || !j(charSequence, i5, iCharCount, ((s) pVar.f).f1834b)))) {
            nVar.c(charSequence, i5, iCharCount, ((s) pVar.f).f1834b);
        }
        return nVar.a();
    }

    public void n(Object obj) {
        long id = Thread.currentThread().getId();
        if (id == AbstractC0002b.f441a) {
            this.f41b = obj;
            return;
        }
        synchronized (this.f42c) {
            K.e eVar = (K.e) ((AtomicReference) this.f40a).get();
            int iA = eVar.a(id);
            if (iA < 0) {
                ((AtomicReference) this.f40a).set(eVar.b(id, obj));
            } else {
                eVar.f1297c[iA] = obj;
            }
        }
    }

    public void o(V.o oVar) {
        ((X.b) this.f42c).f1930d.f1928c = oVar;
    }

    public void p(E0.b bVar) {
        ((X.b) this.f42c).f1930d.f1926a = bVar;
    }

    public void q(E0.j jVar) {
        ((X.b) this.f42c).f1930d.f1927b = jVar;
    }

    public void r(long j2) {
        ((X.b) this.f42c).f1930d.f1929d = j2;
    }

    public void s() {
        L.e eVar = (L.e) this.f40a;
        LinkedHashMap linkedHashMap = eVar.f1358b;
        String str = (String) this.f41b;
        List list = (List) linkedHashMap.remove(str);
        if (list != null) {
            list.remove((w1.j) this.f42c);
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        eVar.f1358b.put(str, list);
    }

    public void t() {
        ArrayList arrayList = (ArrayList) this.f41b;
        if (arrayList.isEmpty()) {
            C0006d.N("empty stack");
            throw null;
        }
        this.f42c = arrayList.remove(arrayList.size() - 1);
    }

    public o(int i2) {
        switch (i2) {
            case 2:
                this.f40a = new AtomicReference(K.f.f1298a);
                this.f42c = new Object();
                break;
            case 10:
                this.f42c = new n(0, false);
                break;
            default:
                this.f40a = new WeakHashMap();
                this.f41b = new WeakHashMap();
                this.f42c = new WeakHashMap();
                break;
        }
    }

    public o(p055x0.t tVar, o oVar) {
        this.f40a = tVar;
        this.f41b = oVar;
        this.f42c = tVar.f5386d;
    }
}
