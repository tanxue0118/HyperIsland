package M;

import C.C0006d;
import C.C0032q;
import C.G;
import C.J;
import C.L;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import p024j0.I;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v1.c f1434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p023j.y f1436c;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1442j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1437d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final A0.i f1438e = new A0.i(4);
    public final p023j.A f = new p023j.A();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p023j.D f1439g = new p023j.D();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final E.d f1440h = new E.d(new L[16]);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0032q f1441i = new C0032q(1, this);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final A0.i f1443k = new A0.i(4);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f1444l = new HashMap();

    public v(v1.c cVar) {
        this.f1434a = cVar;
    }

    public final void a(Object obj, G g2, v1.a aVar) {
        long[] jArr;
        int i2;
        Object obj2 = this.f1435b;
        p023j.y yVar = this.f1436c;
        int i3 = this.f1437d;
        this.f1435b = obj;
        this.f1436c = (p023j.y) this.f.e(obj);
        if (this.f1437d == -1) {
            this.f1437d = p.k().d();
        }
        C0032q c0032q = this.f1441i;
        E.d dVarX = C0006d.x();
        try {
            dVarX.b(c0032q);
            u.d(aVar, g2);
            dVarX.m(dVarX.f - 1);
            Object obj3 = this.f1435b;
            w1.i.b(obj3);
            int i4 = this.f1437d;
            p023j.y yVar2 = this.f1436c;
            if (yVar2 != null) {
                long[] jArr2 = yVar2.f3015a;
                int length = jArr2.length - 2;
                if (length >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j2 = jArr2[i5];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i6 = 8;
                            int i7 = 8 - ((~(i5 - length)) >>> 31);
                            int i8 = 0;
                            while (i8 < i7) {
                                if ((j2 & 255) < 128) {
                                    int i9 = (i5 << 3) + i8;
                                    Object obj4 = yVar2.f3016b[i9];
                                    boolean z2 = yVar2.f3017c[i9] != i4;
                                    if (z2) {
                                        d(obj3, obj4);
                                    }
                                    if (z2) {
                                        yVar2.e(i9);
                                    }
                                    i2 = 8;
                                } else {
                                    i2 = i6;
                                }
                                j2 >>= i2;
                                i8++;
                                i6 = i2;
                                jArr2 = jArr2;
                            }
                            jArr = jArr2;
                            if (i7 != i6) {
                                break;
                            }
                        } else {
                            jArr = jArr2;
                        }
                        if (i5 == length) {
                            break;
                        }
                        i5++;
                        jArr2 = jArr;
                    }
                }
            }
            this.f1435b = obj2;
            this.f1436c = yVar;
            this.f1437d = i3;
        } catch (Throwable th) {
            dVarX.m(dVarX.f - 1);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x02ea A[DONT_INVERT, PHI: r22
  0x02ea: PHI (r22v39 boolean) = (r22v38 boolean), (r22v40 boolean) binds: [B:107:0x02ba, B:116:0x02e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:118:0x02ec A[LOOP:6: B:106:0x02ac->B:118:0x02ec, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:214:0x056f A[DONT_INVERT, PHI: r22
  0x056f: PHI (r22v11 boolean) = (r22v10 boolean), (r22v12 boolean) binds: [B:204:0x053f, B:213:0x056d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:215:0x0571 A[LOOP:20: B:203:0x0531->B:215:0x0571, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:237:0x05e2 A[DONT_INVERT, PHI: r22
  0x05e2: PHI (r22v5 boolean) = (r22v4 boolean), (r22v6 boolean) binds: [B:227:0x05b2, B:236:0x05e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:238:0x05e4 A[LOOP:18: B:226:0x05a4->B:238:0x05e4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:297:0x02f4 A[EDGE_INSN: B:297:0x02f4->B:120:0x02f4 BREAK  A[LOOP:6: B:106:0x02ac->B:118:0x02ec], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x0291 A[EDGE_INSN: B:302:0x0291->B:99:0x0291 BREAK  A[LOOP:8: B:83:0x0233->B:95:0x0273], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:316:0x05ec A[EDGE_INSN: B:316:0x05ec->B:240:0x05ec BREAK  A[LOOP:18: B:226:0x05a4->B:238:0x05e4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:0x0587 A[EDGE_INSN: B:329:0x0587->B:219:0x0587 BREAK  A[LOOP:20: B:203:0x0531->B:215:0x0571], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0271 A[DONT_INVERT, PHI: r22
  0x0271: PHI (r22v45 boolean) = (r22v44 boolean), (r22v46 boolean) binds: [B:84:0x0241, B:93:0x026f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:95:0x0273 A[LOOP:8: B:83:0x0233->B:95:0x0273, LOOP_END] */
    public final boolean b(Set set) {
        boolean z2;
        Iterator it;
        Object obj;
        A0.i iVar;
        A0.i iVar2;
        char c2;
        Object objE;
        char c3;
        A0.i iVar3;
        long[] jArr;
        Object[] objArr;
        Iterator it2;
        A0.i iVar4;
        long[] jArr2;
        A0.i iVar5;
        Object[] objArr2;
        int i2;
        char c4;
        A0.i iVar6;
        Object[] objArr3;
        p023j.y yVar;
        long[] jArr3;
        HashMap map;
        String str;
        A0.i iVar7;
        Object[] objArr4;
        int i3;
        long[] jArr4;
        HashMap map2;
        String str2;
        int i4;
        int i5;
        int i6;
        int i7;
        long j2;
        A0.i iVar8;
        Object[] objArr5;
        char c5;
        Object objE2;
        char c6;
        HashMap map3;
        long[] jArr5;
        Object[] objArr6;
        int i8;
        long[] jArr6;
        Object[] objArr7;
        String str3;
        int i9;
        int i10;
        long j3;
        char c7;
        HashMap map4 = this.f1444l;
        boolean z3 = set instanceof E.f;
        String str4 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>";
        E.d dVar = this.f1440h;
        char c8 = 7;
        A0.i iVar9 = this.f1443k;
        A0.i iVar10 = this.f1438e;
        p023j.D d2 = this.f1439g;
        if (z3) {
            p023j.D d3 = ((E.f) set).f717d;
            Object[] objArr8 = d3.f2939b;
            long[] jArr7 = d3.f2938a;
            int length = jArr7.length - 2;
            if (length >= 0) {
                A0.i iVar11 = iVar9;
                int i11 = 0;
                z2 = false;
                while (true) {
                    long j4 = jArr7[i11];
                    if ((((~j4) << c8) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i12 = 8 - ((~(i11 - length)) >>> 31);
                        int i13 = 0;
                        while (i13 < i12) {
                            if ((j4 & 255) < 128) {
                                Object obj2 = objArr8[(i11 << 3) + i13];
                                if (obj2 instanceof A) {
                                    jArr4 = jArr7;
                                    if (!((A) obj2).e(2)) {
                                    }
                                    j4 = j2 >> 8;
                                    i13 = i7 + 1;
                                    length = i4;
                                    map4 = map2;
                                    objArr8 = objArr5;
                                    jArr7 = jArr4;
                                    iVar11 = iVar8;
                                    i11 = i5;
                                    i12 = i6;
                                    str4 = str2;
                                } else {
                                    jArr4 = jArr7;
                                }
                                A0.i iVar12 = iVar11;
                                if (!((p023j.A) iVar12.f33e).b(obj2) || (objE2 = ((p023j.A) iVar12.f33e).e(obj2)) == null) {
                                    map2 = map4;
                                    objArr5 = objArr8;
                                    str2 = str4;
                                    i4 = length;
                                    i5 = i11;
                                    iVar8 = iVar12;
                                    i6 = i12;
                                    i7 = i13;
                                    j2 = j4;
                                } else {
                                    objArr5 = objArr8;
                                    if (objE2 instanceof p023j.D) {
                                        p023j.D d4 = (p023j.D) objE2;
                                        Object[] objArr9 = d4.f2939b;
                                        long[] jArr8 = d4.f2938a;
                                        int length2 = jArr8.length - 2;
                                        if (length2 >= 0) {
                                            i4 = length;
                                            i5 = i11;
                                            iVar8 = iVar12;
                                            int i14 = 0;
                                            while (true) {
                                                long j5 = jArr8[i14];
                                                i6 = i12;
                                                i7 = i13;
                                                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i15 = 8 - ((~(i14 - length2)) >>> 31);
                                                    int i16 = 0;
                                                    while (i16 < i15) {
                                                        if ((j5 & 255) < 128) {
                                                            jArr6 = jArr8;
                                                            L l2 = (L) objArr9[(i14 << 3) + i16];
                                                            w1.i.c(l2, str4);
                                                            objArr7 = objArr9;
                                                            str3 = str4;
                                                            if (w1.i.a(l2.h().f, map4.get(l2))) {
                                                                map4 = map4;
                                                                i9 = i14;
                                                                i10 = i15;
                                                                j3 = j4;
                                                                dVar.b(l2);
                                                            } else {
                                                                Object objE3 = ((p023j.A) iVar10.f33e).e(l2);
                                                                if (objE3 != null) {
                                                                    if (objE3 instanceof p023j.D) {
                                                                        p023j.D d5 = (p023j.D) objE3;
                                                                        Object[] objArr10 = d5.f2939b;
                                                                        long[] jArr9 = d5.f2938a;
                                                                        int length3 = jArr9.length - 2;
                                                                        if (length3 >= 0) {
                                                                            i10 = i15;
                                                                            j3 = j4;
                                                                            int i17 = 0;
                                                                            int i18 = i14;
                                                                            while (true) {
                                                                                long j6 = jArr9[i17];
                                                                                long[] jArr10 = jArr9;
                                                                                map4 = map4;
                                                                                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                                    int i19 = 8 - ((~(i17 - length3)) >>> 31);
                                                                                    int i20 = 0;
                                                                                    while (i20 < i19) {
                                                                                        if ((j6 & 255) < 128) {
                                                                                            d2.a(objArr10[(i17 << 3) + i20]);
                                                                                            c7 = '\b';
                                                                                            z2 = true;
                                                                                        } else {
                                                                                            c7 = '\b';
                                                                                        }
                                                                                        j6 >>= c7;
                                                                                        i20++;
                                                                                        i18 = i18;
                                                                                    }
                                                                                    i9 = i18;
                                                                                    if (i19 != 8) {
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    i9 = i18;
                                                                                }
                                                                                if (i17 == length3) {
                                                                                    break;
                                                                                }
                                                                                i17++;
                                                                                map4 = map4;
                                                                                jArr9 = jArr10;
                                                                                i18 = i9;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        map4 = map4;
                                                                        i9 = i14;
                                                                        i10 = i15;
                                                                        j3 = j4;
                                                                        d2.a(objE3);
                                                                        z2 = true;
                                                                    }
                                                                }
                                                            }
                                                            j5 >>= 8;
                                                            i16++;
                                                            objArr9 = objArr7;
                                                            jArr8 = jArr6;
                                                            str4 = str3;
                                                            j4 = j3;
                                                            i15 = i10;
                                                            map4 = map4;
                                                            i14 = i9;
                                                        } else {
                                                            jArr6 = jArr8;
                                                            objArr7 = objArr9;
                                                            str3 = str4;
                                                        }
                                                        i9 = i14;
                                                        i10 = i15;
                                                        j3 = j4;
                                                        j5 >>= 8;
                                                        i16++;
                                                        objArr9 = objArr7;
                                                        jArr8 = jArr6;
                                                        str4 = str3;
                                                        j4 = j3;
                                                        i15 = i10;
                                                        map4 = map4;
                                                        i14 = i9;
                                                    }
                                                    jArr5 = jArr8;
                                                    map3 = map4;
                                                    objArr6 = objArr9;
                                                    str2 = str4;
                                                    int i21 = i14;
                                                    j2 = j4;
                                                    if (i15 != 8) {
                                                        break;
                                                    }
                                                    i8 = i21;
                                                } else {
                                                    jArr5 = jArr8;
                                                    map3 = map4;
                                                    objArr6 = objArr9;
                                                    str2 = str4;
                                                    j2 = j4;
                                                    i8 = i14;
                                                }
                                                if (i8 == length2) {
                                                    break;
                                                }
                                                i14 = i8 + 1;
                                                i12 = i6;
                                                i13 = i7;
                                                objArr9 = objArr6;
                                                jArr8 = jArr5;
                                                str4 = str2;
                                                j4 = j2;
                                                map4 = map3;
                                            }
                                        } else {
                                            map3 = map4;
                                            str2 = str4;
                                            i4 = length;
                                            i5 = i11;
                                            iVar8 = iVar12;
                                            i6 = i12;
                                            i7 = i13;
                                            j2 = j4;
                                        }
                                        map2 = map3;
                                    } else {
                                        str2 = str4;
                                        i4 = length;
                                        i5 = i11;
                                        iVar8 = iVar12;
                                        i6 = i12;
                                        i7 = i13;
                                        j2 = j4;
                                        L l3 = (L) objE2;
                                        map2 = map4;
                                        if (w1.i.a(l3.h().f, map2.get(l3))) {
                                            dVar.b(l3);
                                        } else {
                                            Object objE4 = ((p023j.A) iVar10.f33e).e(l3);
                                            if (objE4 != null) {
                                                if (objE4 instanceof p023j.D) {
                                                    p023j.D d6 = (p023j.D) objE4;
                                                    Object[] objArr11 = d6.f2939b;
                                                    long[] jArr11 = d6.f2938a;
                                                    int length4 = jArr11.length - 2;
                                                    if (length4 >= 0) {
                                                        int i22 = 0;
                                                        while (true) {
                                                            long j7 = jArr11[i22];
                                                            if ((((~j7) << 7) & j7 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                if (i22 != length4) {
                                                                    break;
                                                                    break;
                                                                }
                                                                i22++;
                                                            } else {
                                                                int i23 = 8 - ((~(i22 - length4)) >>> 31);
                                                                for (int i24 = 0; i24 < i23; i24++) {
                                                                    if ((j7 & 255) < 128) {
                                                                        d2.a(objArr11[(i22 << 3) + i24]);
                                                                        c6 = '\b';
                                                                        z2 = true;
                                                                    } else {
                                                                        c6 = '\b';
                                                                    }
                                                                    j7 >>= c6;
                                                                }
                                                                if (i23 != 8) {
                                                                    break;
                                                                }
                                                                if (i22 != length4) {
                                                                    break;
                                                                }
                                                                i22++;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    d2.a(objE4);
                                                    z2 = true;
                                                }
                                            }
                                        }
                                    }
                                }
                                Object objE5 = ((p023j.A) iVar10.f33e).e(obj2);
                                if (objE5 != null) {
                                    if (objE5 instanceof p023j.D) {
                                        p023j.D d7 = (p023j.D) objE5;
                                        Object[] objArr12 = d7.f2939b;
                                        long[] jArr12 = d7.f2938a;
                                        int length5 = jArr12.length - 2;
                                        if (length5 >= 0) {
                                            int i25 = 0;
                                            while (true) {
                                                long j8 = jArr12[i25];
                                                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                    if (i25 != length5) {
                                                        break;
                                                        break;
                                                    }
                                                    i25++;
                                                } else {
                                                    int i26 = 8 - ((~(i25 - length5)) >>> 31);
                                                    for (int i27 = 0; i27 < i26; i27++) {
                                                        if ((j8 & 255) < 128) {
                                                            d2.a(objArr12[(i25 << 3) + i27]);
                                                            c5 = '\b';
                                                            z2 = true;
                                                        } else {
                                                            c5 = '\b';
                                                        }
                                                        j8 >>= c5;
                                                    }
                                                    if (i26 != 8) {
                                                        break;
                                                    }
                                                    if (i25 != length5) {
                                                        break;
                                                    }
                                                    i25++;
                                                }
                                            }
                                        }
                                    } else {
                                        d2.a(objE5);
                                        z2 = true;
                                    }
                                }
                                j4 = j2 >> 8;
                                i13 = i7 + 1;
                                length = i4;
                                map4 = map2;
                                objArr8 = objArr5;
                                jArr7 = jArr4;
                                iVar11 = iVar8;
                                i11 = i5;
                                i12 = i6;
                                str4 = str2;
                            } else {
                                jArr4 = jArr7;
                            }
                            map2 = map4;
                            str2 = str4;
                            i4 = length;
                            i5 = i11;
                            i6 = i12;
                            i7 = i13;
                            j2 = j4;
                            iVar8 = iVar11;
                            objArr5 = objArr8;
                            j4 = j2 >> 8;
                            i13 = i7 + 1;
                            length = i4;
                            map4 = map2;
                            objArr8 = objArr5;
                            jArr7 = jArr4;
                            iVar11 = iVar8;
                            i11 = i5;
                            i12 = i6;
                            str4 = str2;
                        }
                        jArr3 = jArr7;
                        map = map4;
                        str = str4;
                        int i28 = length;
                        int i29 = i11;
                        iVar7 = iVar11;
                        objArr4 = objArr8;
                        if (i12 != 8) {
                            break;
                        }
                        length = i28;
                        i3 = i29;
                    } else {
                        jArr3 = jArr7;
                        map = map4;
                        str = str4;
                        iVar7 = iVar11;
                        objArr4 = objArr8;
                        i3 = i11;
                    }
                    if (i3 == length) {
                        break;
                    }
                    i11 = i3 + 1;
                    map4 = map;
                    objArr8 = objArr4;
                    jArr7 = jArr3;
                    iVar11 = iVar7;
                    str4 = str;
                    c8 = 7;
                }
            } else {
                z2 = false;
            }
        } else {
            A0.i iVar13 = iVar9;
            Iterator it3 = set.iterator();
            z2 = false;
            while (it3.hasNext()) {
                Object next = it3.next();
                if (!(next instanceof A) || ((A) next).e(2)) {
                    A0.i iVar14 = iVar13;
                    if (!((p023j.A) iVar14.f33e).b(next) || (objE = ((p023j.A) iVar14.f33e).e(next)) == null) {
                        it = it3;
                        obj = next;
                        iVar = iVar14;
                        iVar2 = iVar10;
                    } else if (objE instanceof p023j.D) {
                        p023j.D d8 = (p023j.D) objE;
                        Object[] objArr13 = d8.f2939b;
                        long[] jArr13 = d8.f2938a;
                        int length6 = jArr13.length - 2;
                        if (length6 >= 0) {
                            int i30 = 0;
                            while (true) {
                                long j9 = jArr13[i30];
                                if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i31 = 8 - ((~(i30 - length6)) >>> 31);
                                    int i32 = 0;
                                    while (i32 < i31) {
                                        if ((j9 & 255) < 128) {
                                            L l4 = (L) objArr13[(i30 << 3) + i32];
                                            it2 = it3;
                                            w1.i.c(l4, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
                                            iVar4 = iVar14;
                                            if (w1.i.a(l4.h().f, map4.get(l4))) {
                                                next = next;
                                                jArr2 = jArr13;
                                                iVar5 = iVar10;
                                                objArr2 = objArr13;
                                                i2 = length6;
                                                dVar.b(l4);
                                            } else {
                                                Object objE6 = ((p023j.A) iVar10.f33e).e(l4);
                                                if (objE6 != null) {
                                                    if (objE6 instanceof p023j.D) {
                                                        p023j.D d9 = (p023j.D) objE6;
                                                        Object[] objArr14 = d9.f2939b;
                                                        long[] jArr14 = d9.f2938a;
                                                        int length7 = jArr14.length - 2;
                                                        if (length7 >= 0) {
                                                            jArr2 = jArr13;
                                                            objArr2 = objArr13;
                                                            i2 = length6;
                                                            int i33 = 0;
                                                            while (true) {
                                                                long j10 = jArr14[i33];
                                                                long[] jArr15 = jArr14;
                                                                next = next;
                                                                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                    int i34 = 8 - ((~(i33 - length7)) >>> 31);
                                                                    int i35 = 0;
                                                                    while (i35 < i34) {
                                                                        if ((j10 & 255) < 128) {
                                                                            d2.a(objArr14[(i33 << 3) + i35]);
                                                                            c4 = '\b';
                                                                            z2 = true;
                                                                        } else {
                                                                            c4 = '\b';
                                                                        }
                                                                        j10 >>= c4;
                                                                        i35++;
                                                                        iVar10 = iVar10;
                                                                    }
                                                                    iVar5 = iVar10;
                                                                    if (i34 != 8) {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    iVar5 = iVar10;
                                                                }
                                                                if (i33 == length7) {
                                                                    break;
                                                                }
                                                                i33++;
                                                                next = next;
                                                                jArr14 = jArr15;
                                                                iVar10 = iVar5;
                                                            }
                                                        }
                                                    } else {
                                                        next = next;
                                                        jArr2 = jArr13;
                                                        iVar5 = iVar10;
                                                        objArr2 = objArr13;
                                                        i2 = length6;
                                                        d2.a(objE6);
                                                        z2 = true;
                                                    }
                                                }
                                            }
                                            j9 >>= 8;
                                            i32++;
                                            it3 = it2;
                                            iVar14 = iVar4;
                                            jArr13 = jArr2;
                                            objArr13 = objArr2;
                                            length6 = i2;
                                            next = next;
                                            iVar10 = iVar5;
                                        } else {
                                            it2 = it3;
                                            iVar4 = iVar14;
                                        }
                                        jArr2 = jArr13;
                                        iVar5 = iVar10;
                                        objArr2 = objArr13;
                                        i2 = length6;
                                        j9 >>= 8;
                                        i32++;
                                        it3 = it2;
                                        iVar14 = iVar4;
                                        jArr13 = jArr2;
                                        objArr13 = objArr2;
                                        length6 = i2;
                                        next = next;
                                        iVar10 = iVar5;
                                    }
                                    it = it3;
                                    obj = next;
                                    iVar = iVar14;
                                    jArr = jArr13;
                                    iVar3 = iVar10;
                                    objArr = objArr13;
                                    int i36 = length6;
                                    if (i31 != 8) {
                                        break;
                                    }
                                    length6 = i36;
                                } else {
                                    it = it3;
                                    obj = next;
                                    iVar = iVar14;
                                    jArr = jArr13;
                                    iVar3 = iVar10;
                                    objArr = objArr13;
                                }
                                if (i30 == length6) {
                                    break;
                                }
                                i30++;
                                it3 = it;
                                iVar14 = iVar;
                                jArr13 = jArr;
                                objArr13 = objArr;
                                next = obj;
                                iVar10 = iVar3;
                            }
                        } else {
                            it = it3;
                            obj = next;
                            iVar = iVar14;
                            iVar3 = iVar10;
                        }
                        iVar2 = iVar3;
                    } else {
                        it = it3;
                        obj = next;
                        iVar = iVar14;
                        A0.i iVar15 = iVar10;
                        L l5 = (L) objE;
                        if (w1.i.a(l5.h().f, map4.get(l5))) {
                            iVar2 = iVar15;
                            dVar.b(l5);
                        } else {
                            iVar2 = iVar15;
                            Object objE7 = ((p023j.A) iVar2.f33e).e(l5);
                            if (objE7 != null) {
                                if (objE7 instanceof p023j.D) {
                                    p023j.D d10 = (p023j.D) objE7;
                                    Object[] objArr15 = d10.f2939b;
                                    long[] jArr16 = d10.f2938a;
                                    int length8 = jArr16.length - 2;
                                    if (length8 >= 0) {
                                        int i37 = 0;
                                        while (true) {
                                            long j11 = jArr16[i37];
                                            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                if (i37 != length8) {
                                                    break;
                                                    break;
                                                }
                                                i37++;
                                            } else {
                                                int i38 = 8 - ((~(i37 - length8)) >>> 31);
                                                for (int i39 = 0; i39 < i38; i39++) {
                                                    if ((j11 & 255) < 128) {
                                                        d2.a(objArr15[(i37 << 3) + i39]);
                                                        c3 = '\b';
                                                        z2 = true;
                                                    } else {
                                                        c3 = '\b';
                                                    }
                                                    j11 >>= c3;
                                                }
                                                if (i38 != 8) {
                                                    break;
                                                }
                                                if (i37 != length8) {
                                                    break;
                                                }
                                                i37++;
                                            }
                                        }
                                    }
                                } else {
                                    d2.a(objE7);
                                    z2 = true;
                                }
                            }
                        }
                    }
                    Object objE8 = ((p023j.A) iVar2.f33e).e(obj);
                    if (objE8 != null) {
                        if (objE8 instanceof p023j.D) {
                            p023j.D d11 = (p023j.D) objE8;
                            Object[] objArr16 = d11.f2939b;
                            long[] jArr17 = d11.f2938a;
                            int length9 = jArr17.length - 2;
                            if (length9 >= 0) {
                                int i40 = 0;
                                while (true) {
                                    long j12 = jArr17[i40];
                                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i40 != length9) {
                                            break;
                                            break;
                                        }
                                        i40++;
                                    } else {
                                        int i41 = 8 - ((~(i40 - length9)) >>> 31);
                                        for (int i42 = 0; i42 < i41; i42++) {
                                            if ((j12 & 255) < 128) {
                                                d2.a(objArr16[(i40 << 3) + i42]);
                                                c2 = '\b';
                                                z2 = true;
                                            } else {
                                                c2 = '\b';
                                            }
                                            j12 >>= c2;
                                        }
                                        if (i41 != 8) {
                                            break;
                                        }
                                        if (i40 != length9) {
                                            break;
                                        }
                                        i40++;
                                    }
                                }
                            }
                        } else {
                            d2.a(objE8);
                            z2 = true;
                        }
                    }
                } else {
                    it = it3;
                    iVar2 = iVar10;
                    iVar = iVar13;
                }
                iVar10 = iVar2;
                iVar13 = iVar;
                it3 = it;
            }
        }
        A0.i iVar16 = iVar10;
        if (dVar.k()) {
            int i43 = dVar.f;
            if (i43 > 0) {
                Object[] objArr17 = dVar.f706d;
                int i44 = 0;
                while (true) {
                    L l6 = (L) objArr17[i44];
                    int iD = p.k().d();
                    Object objE9 = ((p023j.A) iVar16.f33e).e(l6);
                    if (objE9 != null) {
                        boolean z4 = objE9 instanceof p023j.D;
                        p023j.A a2 = this.f;
                        if (z4) {
                            p023j.D d12 = (p023j.D) objE9;
                            Object[] objArr18 = d12.f2939b;
                            long[] jArr18 = d12.f2938a;
                            int length10 = jArr18.length - 2;
                            if (length10 >= 0) {
                                int i45 = 0;
                                while (true) {
                                    long j13 = jArr18[i45];
                                    int i46 = i45;
                                    if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i47 = 8 - ((~(i46 - length10)) >>> 31);
                                        int i48 = 0;
                                        while (i48 < i47) {
                                            if ((j13 & 255) < 128) {
                                                Object obj3 = objArr18[(i46 << 3) + i48];
                                                p023j.y yVar2 = (p023j.y) a2.e(obj3);
                                                if (yVar2 == null) {
                                                    yVar = new p023j.y();
                                                    a2.i(obj3, yVar);
                                                } else {
                                                    yVar = yVar2;
                                                }
                                                c(l6, iD, obj3, yVar);
                                            }
                                            j13 >>= 8;
                                            i48++;
                                            objArr17 = objArr17;
                                            iVar16 = iVar16;
                                        }
                                        iVar6 = iVar16;
                                        objArr3 = objArr17;
                                        if (i47 != 8) {
                                            break;
                                        }
                                    } else {
                                        iVar6 = iVar16;
                                        objArr3 = objArr17;
                                    }
                                    if (i46 == length10) {
                                        break;
                                    }
                                    i45 = i46 + 1;
                                    objArr17 = objArr3;
                                    iVar16 = iVar6;
                                }
                            } else {
                                iVar6 = iVar16;
                                objArr3 = objArr17;
                            }
                        } else {
                            iVar6 = iVar16;
                            objArr3 = objArr17;
                            p023j.y yVar3 = (p023j.y) a2.e(objE9);
                            if (yVar3 == null) {
                                yVar3 = new p023j.y();
                                a2.i(objE9, yVar3);
                            }
                            c(l6, iD, objE9, yVar3);
                        }
                    } else {
                        iVar6 = iVar16;
                        objArr3 = objArr17;
                    }
                    i44++;
                    if (i44 >= i43) {
                        break;
                    }
                    objArr17 = objArr3;
                    iVar16 = iVar6;
                }
            }
            dVar.g();
        }
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x008c A[LOOP:0: B:15:0x0047->B:28:0x008c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x008f A[EDGE_INSN: B:37:0x008f->B:29:0x008f BREAK  A[LOOP:0: B:15:0x0047->B:28:0x008c], SYNTHETIC] */
    public final void c(Object obj, int i2, Object obj2, p023j.y yVar) {
        int i3;
        if (this.f1442j > 0) {
            return;
        }
        int iB = yVar.b(obj);
        if (iB < 0) {
            iB = ~iB;
            i3 = -1;
        } else {
            i3 = yVar.f3017c[iB];
        }
        yVar.f3016b[iB] = obj;
        yVar.f3017c[iB] = i2;
        if ((obj instanceof L) && i3 != i2) {
            J jH = ((L) obj).h();
            this.f1444l.put(obj, jH.f);
            p023j.y yVar2 = jH.f336e;
            A0.i iVar = this.f1443k;
            iVar.z(obj);
            Object[] objArr = yVar2.f3016b;
            long[] jArr = yVar2.f3015a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j2 = jArr[i4];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i4 != length) {
                            break;
                            break;
                        }
                        i4++;
                    } else {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        for (int i6 = 0; i6 < i5; i6++) {
                            if ((j2 & 255) < 128) {
                                z zVar = (z) objArr[(i4 << 3) + i6];
                                if (zVar instanceof A) {
                                    ((A) zVar).f(2);
                                }
                                iVar.n(zVar, obj);
                            }
                            j2 >>= 8;
                        }
                        if (i5 != 8) {
                            break;
                        } else if (i4 != length) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
            }
        }
        if (i3 == -1) {
            if (obj instanceof A) {
                ((A) obj).f(2);
            }
            this.f1438e.n(obj, obj2);
        }
    }

    public final void d(Object obj, Object obj2) {
        A0.i iVar = this.f1438e;
        iVar.y(obj2, obj);
        if (!(obj2 instanceof L) || ((p023j.A) iVar.f33e).b(obj2)) {
            return;
        }
        this.f1443k.z(obj2);
        this.f1444l.remove(obj2);
    }

    public final void e() {
        I i2;
        long[] jArr;
        int i3;
        I i4;
        long[] jArr2;
        int i5;
        int i6;
        int i7;
        char c2;
        long j2;
        int i8;
        I i9 = I.f3103j;
        p023j.A a2 = this.f;
        long[] jArr3 = a2.f2920a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j3 = jArr3[i10];
            char c3 = 7;
            long j4 = -9187201950435737472L;
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8;
                int i12 = 8 - ((~(i10 - length)) >>> 31);
                int i13 = 0;
                while (i13 < i12) {
                    if ((j3 & 255) < 128) {
                        int i14 = (i10 << 3) + i13;
                        Object obj = a2.f2921b[i14];
                        p023j.y yVar = (p023j.y) a2.f2922c[i14];
                        Boolean bool = (Boolean) i9.j(obj);
                        if (bool.booleanValue()) {
                            Object[] objArr = yVar.f3016b;
                            int[] iArr = yVar.f3017c;
                            long[] jArr4 = yVar.f3015a;
                            int length2 = jArr4.length - 2;
                            i4 = i9;
                            jArr2 = jArr3;
                            i5 = length;
                            if (length2 >= 0) {
                                int i15 = 0;
                                while (true) {
                                    long j5 = jArr4[i15];
                                    i7 = i12;
                                    long[] jArr5 = jArr4;
                                    c2 = 7;
                                    j2 = -9187201950435737472L;
                                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i16 = 8 - ((~(i15 - length2)) >>> 31);
                                        int i17 = 0;
                                        while (i17 < i16) {
                                            if ((j5 & 255) < 128) {
                                                int i18 = (i15 << 3) + i17;
                                                Object obj2 = objArr[i18];
                                                int i19 = iArr[i18];
                                                d(obj, obj2);
                                            }
                                            j5 >>= 8;
                                            i17++;
                                            i10 = i10;
                                        }
                                        i6 = i10;
                                        if (i16 != 8) {
                                            break;
                                        }
                                    } else {
                                        i6 = i10;
                                    }
                                    if (i15 == length2) {
                                        break;
                                    }
                                    i15++;
                                    i12 = i7;
                                    jArr4 = jArr5;
                                    i10 = i6;
                                }
                            } else {
                                i6 = i10;
                                i7 = i12;
                                j2 = -9187201950435737472L;
                                c2 = 7;
                            }
                        } else {
                            i4 = i9;
                            jArr2 = jArr3;
                            i5 = length;
                            i6 = i10;
                            i7 = i12;
                            c2 = c3;
                            j2 = j4;
                        }
                        if (bool.booleanValue()) {
                            a2.h(i14);
                        }
                        i8 = 8;
                    } else {
                        i4 = i9;
                        jArr2 = jArr3;
                        i5 = length;
                        i6 = i10;
                        i7 = i12;
                        c2 = c3;
                        j2 = j4;
                        i8 = i11;
                    }
                    j3 >>= i8;
                    i13++;
                    i11 = i8;
                    j4 = j2;
                    c3 = c2;
                    i9 = i4;
                    jArr3 = jArr2;
                    length = i5;
                    i12 = i7;
                    i10 = i6;
                }
                i2 = i9;
                jArr = jArr3;
                int i20 = length;
                int i21 = i10;
                if (i12 != i11) {
                    return;
                }
                length = i20;
                i3 = i21;
            } else {
                i2 = i9;
                jArr = jArr3;
                i3 = i10;
            }
            if (i3 == length) {
                return;
            }
            i10 = i3 + 1;
            i9 = i2;
            jArr3 = jArr;
        }
    }
}
