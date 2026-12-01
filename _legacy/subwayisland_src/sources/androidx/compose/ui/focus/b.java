package androidx.compose.ui.focus;

import C.C0043w;
import E.d;
import H0.q;
import O.n;
import O.o;
import T.e;
import T.f;
import T.g;
import T.h;
import T.l;
import T.s;
import T.t;
import android.view.KeyEvent;
import java.util.ArrayList;
import p004b0.c;
import p023j.F;
import p023j.w;
import p024j0.AbstractC0174i;
import p024j0.C0190z;
import p024j0.InterfaceC0173h;
import p024j0.O;
import p024j0.l0;
import p027k0.C0219o;
import p027k0.C0221p;
import p030m.AbstractC0248g;

/* JADX INFO: loaded from: classes.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0219o f2165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f2166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0221p f2167c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f2169e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public w f2171h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f2168d = new s();
    public final t f = new t();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o f2170g = new FocusPropertiesElement(new l()).d(new O() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$2
        @Override // p024j0.O
        public final n e() {
            return this.f2161a.f2168d;
        }

        public final boolean equals(Object obj) {
            return obj == this;
        }

        @Override // p024j0.O
        public final /* bridge */ /* synthetic */ void f(n nVar) {
        }

        public final int hashCode() {
            return this.f2161a.f2168d.hashCode();
        }
    });

    public b(q qVar, C0219o c0219o, e eVar, C0221p c0221p) {
        this.f2165a = c0219o;
        this.f2166b = eVar;
        this.f2167c = c0221p;
        this.f2169e = new f(qVar, new e(0, this, b.class, "invalidateOwnerFocusState", "invalidateOwnerFocusState()V", 0, 1));
    }

    public final boolean a(int i2, boolean z2, boolean z3) {
        int iB;
        t tVar = this.f;
        g gVar = g.f1642g;
        try {
            if (tVar.f1670a) {
                t.a(tVar);
            }
            tVar.f1670a = true;
            ((d) tVar.f1672c).b(gVar);
            s sVar = this.f2168d;
            boolean zE = (z2 || !((iB = AbstractC0248g.b(T.d.u(sVar, i2))) == 1 || iB == 2 || iB == 3)) ? T.d.e(sVar, z2, true) : false;
            t.b(tVar);
            if (zE && z3) {
                this.f2166b.d();
            }
            return zE;
        } catch (Throwable th) {
            t.b(tVar);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0392  */
    /* JADX WARN: Code duplicated, block: B:102:0x0398  */
    /* JADX WARN: Code duplicated, block: B:105:0x039d  */
    /* JADX WARN: Code duplicated, block: B:107:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:110:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:112:0x03ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:115:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:117:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:119:0x03c5 A[ADDED_TO_REGION, LOOP:14: B:119:0x03c5->B:149:0x041a, LOOP_START, PHI: r5
  0x03c5: PHI (r5v33 O.n) = (r5v27 O.n), (r5v34 O.n) binds: [B:118:0x03c3, B:149:0x041a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:120:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:122:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:124:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:127:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:129:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:152:0x0423  */
    /* JADX WARN: Code duplicated, block: B:159:0x0433  */
    /* JADX WARN: Code duplicated, block: B:160:0x0439  */
    /* JADX WARN: Code duplicated, block: B:162:0x043f  */
    /* JADX WARN: Code duplicated, block: B:164:0x0445  */
    /* JADX WARN: Code duplicated, block: B:166:0x044d  */
    /* JADX WARN: Code duplicated, block: B:168:0x0459 A[ADDED_TO_REGION, LOOP:18: B:168:0x0459->B:198:0x04ae, LOOP_START, PHI: r1
  0x0459: PHI (r1v13 O.n) = (r1v7 O.n), (r1v14 O.n) binds: [B:167:0x0457, B:198:0x04ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:169:0x045b  */
    /* JADX WARN: Code duplicated, block: B:171:0x0461  */
    /* JADX WARN: Code duplicated, block: B:173:0x0465  */
    /* JADX WARN: Code duplicated, block: B:176:0x046b  */
    /* JADX WARN: Code duplicated, block: B:178:0x0471  */
    /* JADX WARN: Code duplicated, block: B:201:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:208:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:209:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:211:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:213:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:215:0x04de  */
    /* JADX WARN: Code duplicated, block: B:217:0x04ea A[ADDED_TO_REGION, LOOP:4: B:217:0x04ea->B:249:0x0548, LOOP_START, PHI: r0 r4
  0x04ea: PHI (r0v64 O.n) = (r0v18 O.n), (r0v65 O.n) binds: [B:216:0x04e8, B:249:0x0548] A[DONT_GENERATE, DONT_INLINE]
  0x04ea: PHI (r4v8 java.util.ArrayList) = (r4v6 java.util.ArrayList), (r4v9 java.util.ArrayList) binds: [B:216:0x04e8, B:249:0x0548] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:218:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:220:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:222:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:225:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:227:0x0505  */
    /* JADX WARN: Code duplicated, block: B:266:0x057d  */
    /* JADX WARN: Code duplicated, block: B:269:0x0584  */
    /* JADX WARN: Code duplicated, block: B:275:0x0592  */
    /* JADX WARN: Code duplicated, block: B:299:0x05df A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:301:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:303:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:308:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:331:0x0639  */
    /* JADX WARN: Code duplicated, block: B:333:0x0640  */
    /* JADX WARN: Code duplicated, block: B:337:0x064e A[LOOP:12: B:332:0x063e->B:337:0x064e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:338:0x0652 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:339:0x0654  */
    /* JADX WARN: Code duplicated, block: B:342:0x065b  */
    /* JADX WARN: Code duplicated, block: B:348:0x03a2 A[EDGE_INSN: B:348:0x03a2->B:108:0x03a2 BREAK  A[LOOP:2: B:99:0x0390->B:106:0x039e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:350:0x039e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:0x0548 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x04fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:376:0x0590 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:379:0x0588 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:391:0x05f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:393:0x05eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:404:0x064c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:405:0x042c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:407:0x042e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:408:0x042f A[EDGE_INSN: B:408:0x042f->B:157:0x042f BREAK  A[LOOP:13: B:116:0x03b7->B:410:0x03b7, LOOP_LABEL: LOOP:13: B:116:0x03b7->B:410:0x03b7], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:414:0x041a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:416:0x0415 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:427:0x04c0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:0x04c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:430:0x04c3 A[EDGE_INSN: B:430:0x04c3->B:206:0x04c3 BREAK  A[LOOP:17: B:165:0x044b->B:432:0x044b, LOOP_LABEL: LOOP:17: B:165:0x044b->B:432:0x044b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:436:0x04ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:439:0x04a9 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:465:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0381  */
    /* JADX WARN: Code duplicated, block: B:96:0x0387  */
    /* JADX WARN: Code duplicated, block: B:98:0x038d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v105 */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v19, types: [O.n] */
    /* JADX WARN: Type inference failed for: r0v20, types: [O.n] */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v44, types: [O.n] */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v46, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [O.n] */
    /* JADX WARN: Type inference failed for: r1v24, types: [O.n] */
    /* JADX WARN: Type inference failed for: r1v30, types: [O.n] */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v37, types: [E.d] */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18, types: [O.n] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20, types: [O.n] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31, types: [O.n] */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33, types: [O.n] */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42, types: [E.d] */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v47 */
    /* JADX WARN: Type inference failed for: r6v48 */
    /* JADX WARN: Type inference failed for: r6v49 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v50 */
    /* JADX WARN: Type inference failed for: r6v51 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v62 */
    /* JADX WARN: Type inference failed for: r6v63 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [E.d] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16, types: [E.d] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21, types: [E.d] */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34, types: [E.d] */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46, types: [E.d] */
    /* JADX WARN: Type inference failed for: r7v73 */
    /* JADX WARN: Type inference failed for: r7v74 */
    /* JADX WARN: Type inference failed for: r7v75 */
    /* JADX WARN: Type inference failed for: r7v76 */
    /* JADX WARN: Type inference failed for: r7v77 */
    /* JADX WARN: Type inference failed for: r7v78 */
    /* JADX WARN: Type inference failed for: r7v79 */
    /* JADX WARN: Type inference failed for: r7v80 */
    /* JADX WARN: Type inference failed for: r7v81 */
    /* JADX WARN: Type inference failed for: r7v82 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25, types: [E.d] */
    /* JADX WARN: Type inference failed for: r8v79 */
    /* JADX WARN: Type inference failed for: r8v80 */
    /* JADX WARN: Type inference failed for: r8v81 */
    public final boolean b(KeyEvent keyEvent, v1.a aVar) {
        b bVar;
        int iNumberOfTrailingZeros;
        s sVar;
        s sVarG;
        n nVar;
        n nVar2;
        C0190z c0190zL;
        ?? E2;
        InterfaceC0173h interfaceC0173h;
        n nVar3;
        C0043w c0043w;
        ?? r6;
        n nVar4;
        C0190z c0190zL2;
        ?? E3;
        InterfaceC0173h interfaceC0173h2;
        C0043w c0043w2;
        ?? r7;
        n nVar5;
        n nVar6;
        C0190z c0190zL3;
        ArrayList arrayList;
        KeyEvent keyEvent2;
        ?? E4;
        ?? r2;
        boolean z2;
        ?? E5;
        ?? r8;
        int size;
        int i2;
        int size2;
        C0043w c0043w3;
        n nVarE;
        d dVar;
        n nVar7;
        n nVar8;
        int i3;
        long j2;
        long j3;
        int iB;
        if (this.f2169e.a()) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
            return false;
        }
        long jC = p028k1.w.c(keyEvent.getKeyCode());
        int iE = c.E(keyEvent);
        if (!c.A(iE, 2)) {
            if (c.A(iE, 1)) {
                bVar = this;
                w wVar = bVar.f2171h;
                if (wVar == null || !wVar.a(jC)) {
                    return false;
                }
                w wVar2 = bVar.f2171h;
                if (wVar2 != null) {
                    int iHashCode = Long.hashCode(jC) * (-862048943);
                    int i4 = iHashCode ^ (iHashCode << 16);
                    int i5 = i4 & 127;
                    int i6 = wVar2.f3007c;
                    int i7 = (i4 >>> 7) & i6;
                    int i8 = 0;
                    loop23: while (true) {
                        long[] jArr = wVar2.f3005a;
                        int i9 = i7 >> 3;
                        int i10 = (i7 & 7) << 3;
                        long j4 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
                        long j5 = (((long) i5) * 72340172838076673L) ^ j4;
                        for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                            iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i7) & i6;
                            if (wVar2.f3006b[iNumberOfTrailingZeros] == jC) {
                                break loop23;
                            }
                        }
                        if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                            iNumberOfTrailingZeros = -1;
                            break;
                        }
                        i8 += 8;
                        i7 = (i7 + i8) & i6;
                    }
                    if (iNumberOfTrailingZeros >= 0) {
                        wVar2.f3008d--;
                        long[] jArr2 = wVar2.f3005a;
                        int i11 = wVar2.f3007c;
                        int i12 = iNumberOfTrailingZeros >> 3;
                        int i13 = (iNumberOfTrailingZeros & 7) << 3;
                        long j7 = (jArr2[i12] & (~(255 << i13))) | (254 << i13);
                        jArr2[i12] = j7;
                        jArr2[(((iNumberOfTrailingZeros - 7) & i11) + (i11 & 7)) >> 3] = j7;
                    }
                }
            }
            sVar = bVar.f2168d;
            sVarG = T.d.g(sVar);
            if (sVarG != null) {
                nVar7 = sVarG.f1546d;
                if (nVar7.f1557p) {
                    p000a.a.T("visitLocalDescendants called on an unattached node");
                    throw null;
                }
                if ((nVar7.f1548g & 9216) != 0) {
                    nVar3 = null;
                    for (nVar8 = nVar7.f1550i; nVar8 != null; nVar8 = nVar8.f1550i) {
                        i3 = nVar8.f;
                        if ((i3 & 9216) == 0) {
                            if ((i3 & 1024) != 0) {
                                break;
                            }
                            nVar3 = nVar8;
                        }
                    }
                } else {
                    nVar3 = null;
                }
                if (nVar3 == null) {
                    if (sVarG != null) {
                        nVar4 = sVarG.f1546d;
                        if (nVar4.f1557p) {
                            throw new IllegalStateException("visitAncestors called on an unattached node");
                        }
                        c0190zL2 = p000a.a.L(sVarG);
                        loop13: while (true) {
                            if (c0190zL2 != null) {
                                E3 = 0;
                                break;
                            }
                            if ((((n) c0190zL2.f3271z.f).f1548g & 8192) != 0) {
                                while (nVar4 != null) {
                                    if ((nVar4.f & 8192) != 0) {
                                        r7 = 0;
                                        E3 = nVar4;
                                        while (E3 != 0) {
                                            if (E3 instanceof p004b0.d) {
                                                break loop13;
                                            }
                                            if ((E3.f & 8192) == 0 && (E3 instanceof AbstractC0174i)) {
                                                n nVar9 = ((AbstractC0174i) E3).f3207r;
                                                ?? dVar2 = r7;
                                                ?? r9 = E3;
                                                int i14 = 0;
                                                while (nVar9 != null) {
                                                    if ((nVar9.f & 8192) != 0) {
                                                        i14++;
                                                        if (i14 == 1) {
                                                            dVar2 = dVar2;
                                                            r9 = nVar9;
                                                        } else {
                                                            if (dVar2 == 0) {
                                                                dVar2 = new d(new n[16]);
                                                            }
                                                            if (r9 != 0) {
                                                                dVar2.b(r9);
                                                                r9 = 0;
                                                            }
                                                            dVar2.b(nVar9);
                                                        }
                                                    }
                                                    nVar9 = nVar9.f1550i;
                                                    r9 = r9;
                                                    dVar2 = dVar2;
                                                }
                                                if (i14 == 1) {
                                                    E3 = r9;
                                                    r7 = dVar2;
                                                } else {
                                                    r7 = dVar2;
                                                }
                                            }
                                            E3 = p000a.a.e(r7);
                                        }
                                    }
                                    nVar4 = nVar4.f1549h;
                                }
                            }
                            c0190zL2 = c0190zL2.q();
                            nVar4 = (c0190zL2 != null || (c0043w2 = c0190zL2.f3271z) == null) ? null : (l0) c0043w2.f551e;
                        }
                        interfaceC0173h2 = (p004b0.d) E3;
                        if (interfaceC0173h2 != null) {
                            nVar3 = ((n) interfaceC0173h2).f1546d;
                        } else {
                            nVar = sVar.f1546d;
                            if (nVar.f1557p) {
                                throw new IllegalStateException("visitAncestors called on an unattached node");
                            }
                            nVar2 = nVar.f1549h;
                            c0190zL = p000a.a.L(sVar);
                            loop17: while (true) {
                                if (c0190zL != null) {
                                    E2 = 0;
                                    break;
                                }
                                if ((((n) c0190zL.f3271z.f).f1548g & 8192) != 0) {
                                    while (nVar2 != null) {
                                        if ((nVar2.f & 8192) != 0) {
                                            E2 = nVar2;
                                            r6 = 0;
                                            while (E2 != 0) {
                                                if (E2 instanceof p004b0.d) {
                                                    break loop17;
                                                }
                                                if ((E2.f & 8192) == 0 && (E2 instanceof AbstractC0174i)) {
                                                    n nVar10 = ((AbstractC0174i) E2).f3207r;
                                                    ?? dVar3 = r6;
                                                    ?? r10 = E2;
                                                    int i15 = 0;
                                                    while (nVar10 != null) {
                                                        if ((nVar10.f & 8192) != 0) {
                                                            i15++;
                                                            if (i15 == 1) {
                                                                dVar3 = dVar3;
                                                                r10 = nVar10;
                                                            } else {
                                                                if (dVar3 == 0) {
                                                                    dVar3 = new d(new n[16]);
                                                                }
                                                                if (r10 != 0) {
                                                                    dVar3.b(r10);
                                                                    r10 = 0;
                                                                }
                                                                dVar3.b(nVar10);
                                                            }
                                                        }
                                                        nVar10 = nVar10.f1550i;
                                                        r10 = r10;
                                                        dVar3 = dVar3;
                                                    }
                                                    if (i15 == 1) {
                                                        E2 = r10;
                                                        r6 = dVar3;
                                                    } else {
                                                        r6 = dVar3;
                                                    }
                                                }
                                                E2 = p000a.a.e(r6);
                                            }
                                        }
                                        nVar2 = nVar2.f1549h;
                                    }
                                }
                                c0190zL = c0190zL.q();
                                nVar2 = (c0190zL != null || (c0043w = c0190zL.f3271z) == null) ? null : (l0) c0043w.f551e;
                            }
                            interfaceC0173h = (p004b0.d) E2;
                            if (interfaceC0173h != null) {
                                nVar3 = ((n) interfaceC0173h).f1546d;
                            } else {
                                nVar3 = null;
                            }
                        }
                    } else {
                        nVar = sVar.f1546d;
                        if (nVar.f1557p) {
                            throw new IllegalStateException("visitAncestors called on an unattached node");
                        }
                        nVar2 = nVar.f1549h;
                        c0190zL = p000a.a.L(sVar);
                        loop17: while (true) {
                            if (c0190zL != null) {
                                E2 = 0;
                                break;
                            }
                            if ((((n) c0190zL.f3271z.f).f1548g & 8192) != 0) {
                                while (nVar2 != null) {
                                    if ((nVar2.f & 8192) != 0) {
                                        E2 = nVar2;
                                        r6 = 0;
                                        while (E2 != 0) {
                                            if (E2 instanceof p004b0.d) {
                                                break loop17;
                                                break loop17;
                                            }
                                            if ((E2.f & 8192) == 0) {
                                            }
                                            E2 = p000a.a.e(r6);
                                        }
                                    }
                                    nVar2 = nVar2.f1549h;
                                }
                            }
                            c0190zL = c0190zL.q();
                            if (c0190zL != null) {
                            }
                        }
                        interfaceC0173h = (p004b0.d) E2;
                        if (interfaceC0173h != null) {
                            nVar3 = ((n) interfaceC0173h).f1546d;
                        } else {
                            nVar3 = null;
                        }
                    }
                }
            } else if (sVarG != null) {
                nVar4 = sVarG.f1546d;
                if (nVar4.f1557p) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                c0190zL2 = p000a.a.L(sVarG);
                loop13: while (true) {
                    if (c0190zL2 != null) {
                        E3 = 0;
                        break;
                    }
                    if ((((n) c0190zL2.f3271z.f).f1548g & 8192) != 0) {
                        while (nVar4 != null) {
                            if ((nVar4.f & 8192) != 0) {
                                r7 = 0;
                                E3 = nVar4;
                                while (E3 != 0) {
                                    if (E3 instanceof p004b0.d) {
                                        break loop13;
                                        break loop13;
                                    }
                                    if ((E3.f & 8192) == 0) {
                                    }
                                    E3 = p000a.a.e(r7);
                                }
                            }
                            nVar4 = nVar4.f1549h;
                        }
                    }
                    c0190zL2 = c0190zL2.q();
                    if (c0190zL2 != null) {
                    }
                }
                interfaceC0173h2 = (p004b0.d) E3;
                if (interfaceC0173h2 != null) {
                    nVar3 = ((n) interfaceC0173h2).f1546d;
                } else {
                    nVar = sVar.f1546d;
                    if (nVar.f1557p) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    nVar2 = nVar.f1549h;
                    c0190zL = p000a.a.L(sVar);
                    loop17: while (true) {
                        if (c0190zL != null) {
                            E2 = 0;
                            break;
                        }
                        if ((((n) c0190zL.f3271z.f).f1548g & 8192) != 0) {
                            while (nVar2 != null) {
                                if ((nVar2.f & 8192) != 0) {
                                    E2 = nVar2;
                                    r6 = 0;
                                    while (E2 != 0) {
                                        if (E2 instanceof p004b0.d) {
                                            break loop17;
                                            break loop17;
                                        }
                                        if ((E2.f & 8192) == 0) {
                                        }
                                        E2 = p000a.a.e(r6);
                                    }
                                }
                                nVar2 = nVar2.f1549h;
                            }
                        }
                        c0190zL = c0190zL.q();
                        if (c0190zL != null) {
                        }
                    }
                    interfaceC0173h = (p004b0.d) E2;
                    if (interfaceC0173h != null) {
                        nVar3 = ((n) interfaceC0173h).f1546d;
                    } else {
                        nVar3 = null;
                    }
                }
            } else {
                nVar = sVar.f1546d;
                if (nVar.f1557p) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                nVar2 = nVar.f1549h;
                c0190zL = p000a.a.L(sVar);
                loop17: while (true) {
                    if (c0190zL != null) {
                        E2 = 0;
                        break;
                    }
                    if ((((n) c0190zL.f3271z.f).f1548g & 8192) != 0) {
                        while (nVar2 != null) {
                            if ((nVar2.f & 8192) != 0) {
                                E2 = nVar2;
                                r6 = 0;
                                while (E2 != 0) {
                                    if (E2 instanceof p004b0.d) {
                                        break loop17;
                                        break loop17;
                                    }
                                    if ((E2.f & 8192) == 0) {
                                    }
                                    E2 = p000a.a.e(r6);
                                }
                            }
                            nVar2 = nVar2.f1549h;
                        }
                    }
                    c0190zL = c0190zL.q();
                    if (c0190zL != null) {
                    }
                }
                interfaceC0173h = (p004b0.d) E2;
                if (interfaceC0173h != null) {
                    nVar3 = ((n) interfaceC0173h).f1546d;
                } else {
                    nVar3 = null;
                }
            }
            if (nVar3 != null) {
                return false;
            }
            nVar5 = nVar3.f1546d;
            if (nVar5.f1557p) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            nVar6 = nVar5.f1549h;
            c0190zL3 = p000a.a.L(nVar3);
            arrayList = null;
            while (c0190zL3 != null) {
                if ((((n) c0190zL3.f3271z.f).f1548g & 8192) != 0) {
                    while (nVar6 != null) {
                        if ((nVar6.f & 8192) != 0) {
                            nVarE = nVar6;
                            dVar = null;
                            while (nVarE != null) {
                                if (nVarE instanceof p004b0.d) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(nVarE);
                                } else if ((nVarE.f & 8192) == 0 && (nVarE instanceof AbstractC0174i)) {
                                    d dVar4 = dVar;
                                    n nVar11 = nVarE;
                                    int i16 = 0;
                                    for (n nVar12 = ((AbstractC0174i) nVarE).f3207r; nVar12 != null; nVar12 = nVar12.f1550i) {
                                        if ((nVar12.f & 8192) != 0) {
                                            i16++;
                                            if (i16 == 1) {
                                                nVar11 = nVar12;
                                            } else {
                                                if (dVar4 == null) {
                                                    dVar4 = new d(new n[16]);
                                                }
                                                if (nVar11 != null) {
                                                    dVar4.b(nVar11);
                                                    nVar11 = null;
                                                }
                                                dVar4.b(nVar12);
                                            }
                                        }
                                    }
                                    if (i16 == 1) {
                                        nVarE = nVar11;
                                        dVar = dVar4;
                                    } else {
                                        dVar = dVar4;
                                    }
                                }
                                nVarE = p000a.a.e(dVar);
                            }
                        }
                        nVar6 = nVar6.f1549h;
                    }
                }
                c0190zL3 = c0190zL3.q();
                nVar6 = (c0190zL3 != null || (c0043w3 = c0190zL3.f3271z) == null) ? null : (l0) c0043w3.f551e;
            }
            if (arrayList != null || (size2 = arrayList.size() - 1) < 0) {
                keyEvent2 = keyEvent;
            } else {
                while (true) {
                    int i17 = size2 - 1;
                    keyEvent2 = keyEvent;
                    if (((p004b0.d) arrayList.get(size2)).p(keyEvent2)) {
                        return true;
                    }
                    if (i17 < 0) {
                        break;
                    }
                    size2 = i17;
                }
            }
            E4 = nVar3.f1546d;
            r2 = 0;
            while (E4 != 0) {
                if (E4 instanceof p004b0.d) {
                    if (((p004b0.d) E4).p(keyEvent2)) {
                        return true;
                    }
                } else if ((E4.f & 8192) == 0 && (E4 instanceof AbstractC0174i)) {
                    n nVar13 = ((AbstractC0174i) E4).f3207r;
                    ?? dVar5 = r2;
                    int i18 = 0;
                    while (nVar13 != null) {
                        if ((nVar13.f & 8192) != 0) {
                            i18++;
                            if (i18 == 1) {
                                E4 = E4;
                                dVar5 = dVar5;
                                E4 = nVar13;
                            } else {
                                if (dVar5 == 0) {
                                    dVar5 = new d(new n[16]);
                                }
                                if (E4 != 0) {
                                    dVar5.b(E4);
                                    E4 = 0;
                                }
                                dVar5.b(nVar13);
                            }
                        } else {
                            E4 = E4;
                        }
                        nVar13 = nVar13.f1550i;
                        E4 = E4;
                        dVar5 = dVar5;
                    }
                    E4 = E4;
                    if (i18 == 1) {
                        r2 = dVar5;
                    } else {
                        r2 = dVar5;
                    }
                }
                E4 = p000a.a.e(r2);
            }
            if (((Boolean) aVar.d()).booleanValue()) {
                return true;
            }
            z2 = true;
            E5 = nVar3.f1546d;
            r8 = 0;
            while (E5 != 0) {
                if (E5 instanceof p004b0.d) {
                    if (((p004b0.d) E5).F(keyEvent2)) {
                        return z2;
                    }
                } else if ((E5.f & 8192) == 0 && (E5 instanceof AbstractC0174i)) {
                    n nVar14 = ((AbstractC0174i) E5).f3207r;
                    ?? dVar6 = r8;
                    ?? r11 = E5;
                    int i19 = 0;
                    while (nVar14 != null) {
                        if ((nVar14.f & 8192) != 0) {
                            i19++;
                            if (i19 == 1) {
                                dVar6 = dVar6;
                                r11 = nVar14;
                            } else {
                                if (dVar6 == 0) {
                                    dVar6 = new d(new n[16]);
                                }
                                if (r11 != 0) {
                                    dVar6.b(r11);
                                    r11 = 0;
                                }
                                dVar6.b(nVar14);
                            }
                        }
                        nVar14 = nVar14.f1550i;
                        r11 = r11;
                        dVar6 = dVar6;
                    }
                    z2 = true;
                    if (i19 == 1) {
                        E5 = r11;
                        r8 = dVar6;
                    } else {
                        r8 = dVar6;
                    }
                }
                E5 = p000a.a.e(r8);
                z2 = true;
            }
            if (arrayList != null) {
                return false;
            }
            size = arrayList.size();
            for (i2 = 0; i2 < size; i2++) {
                if (((p004b0.d) arrayList.get(i2)).F(keyEvent2)) {
                    return true;
                }
            }
            return false;
        }
        w wVar3 = this.f2171h;
        if (wVar3 == null) {
            wVar3 = new w(3);
            this.f2171h = wVar3;
        }
        w wVar4 = wVar3;
        int iHashCode2 = Long.hashCode(jC) * (-862048943);
        int i20 = iHashCode2 ^ (iHashCode2 << 16);
        int i21 = i20 >>> 7;
        int i22 = i20 & 127;
        int i23 = wVar4.f3007c;
        int i24 = i21 & i23;
        int i25 = 0;
        loop0: while (true) {
            long[] jArr3 = wVar4.f3005a;
            int i26 = i24 >> 3;
            int i27 = (i24 & 7) << 3;
            long j8 = (jArr3[i26] >>> i27) | ((jArr3[i26 + 1] << (64 - i27)) & ((-i27) >> 63));
            long j9 = i22;
            long j10 = j8 ^ (j9 * 72340172838076673L);
            for (long j11 = (j10 - 72340172838076673L) & (~j10) & (-9187201950435737472L); j11 != 0; j11 &= j11 - 1) {
                iB = (i24 + (Long.numberOfTrailingZeros(j11) >> 3)) & i23;
                if (wVar4.f3006b[iB] == jC) {
                    j2 = jC;
                    break loop0;
                }
            }
            if ((((~j8) << 6) & j8 & (-9187201950435737472L)) != 0) {
                int iB2 = wVar4.b(i21);
                long j12 = 128;
                if (wVar4.f3009e != 0 || ((wVar4.f3005a[iB2 >> 3] >> ((iB2 & 7) << 3)) & 255) == 254) {
                    j2 = jC;
                    j3 = j9;
                    iB = iB2;
                } else {
                    int i28 = wVar4.f3007c;
                    if (i28 <= 8 || Long.compareUnsigned(((long) wVar4.f3008d) * 32, ((long) i28) * 25) > 0) {
                        j2 = jC;
                        j3 = j9;
                        int iD = F.d(wVar4.f3007c);
                        long[] jArr4 = wVar4.f3005a;
                        long[] jArr5 = wVar4.f3006b;
                        int i29 = wVar4.f3007c;
                        wVar4.c(iD);
                        long[] jArr6 = wVar4.f3005a;
                        long[] jArr7 = wVar4.f3006b;
                        int i30 = wVar4.f3007c;
                        int i31 = 0;
                        while (i31 < i29) {
                            if (((jArr4[i31 >> 3] >> ((i31 & 7) << 3)) & 255) < 128) {
                                long j13 = jArr5[i31];
                                int iHashCode3 = Long.hashCode(j13) * (-862048943);
                                int i32 = iHashCode3 ^ (iHashCode3 << 16);
                                int iB3 = wVar4.b(i32 >>> 7);
                                long j14 = i32 & 127;
                                int i33 = iB3 >> 3;
                                int i34 = (iB3 & 7) << 3;
                                long j15 = (jArr6[i33] & (~(255 << i34))) | (j14 << i34);
                                jArr6[i33] = j15;
                                jArr6[(((iB3 - 7) & i30) + (i30 & 7)) >> 3] = j15;
                                jArr7[iB3] = j13;
                            }
                            i31++;
                            jArr4 = jArr4;
                            jArr5 = jArr5;
                        }
                    } else {
                        long[] jArr8 = wVar4.f3005a;
                        int i35 = wVar4.f3007c;
                        long[] jArr9 = wVar4.f3006b;
                        F.a(jArr8, i35);
                        int i36 = 0;
                        int iB4 = -1;
                        while (i36 != i35) {
                            int i37 = i36 >> 3;
                            int i38 = (i36 & 7) << 3;
                            long j16 = (jArr8[i37] >> i38) & 255;
                            if (j16 == j12) {
                                iB4 = i36;
                                i36++;
                            } else if (j16 != 254) {
                                i36++;
                            } else {
                                int iHashCode4 = Long.hashCode(jArr9[i36]) * (-862048943);
                                int i39 = iHashCode4 ^ (iHashCode4 << 16);
                                int i40 = i39 >>> 7;
                                int iB5 = wVar4.b(i40);
                                int i41 = i40 & i35;
                                if (((iB5 - i41) & i35) / 8 == ((i36 - i41) & i35) / 8) {
                                    jArr8[i37] = (jArr8[i37] & (~(255 << i38))) | (((long) (i39 & 127)) << i38);
                                    jArr8[jArr8.length - 1] = (jArr8[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i36++;
                                } else {
                                    int i42 = iB5 >> 3;
                                    long j17 = jArr8[i42];
                                    int i43 = (iB5 & 7) << 3;
                                    if (((j17 >> i43) & 255) == 128) {
                                        jArr8[i42] = ((~(255 << i43)) & j17) | (((long) (i39 & 127)) << i43);
                                        jArr8[i37] = (jArr8[i37] & (~(255 << i38))) | (128 << i38);
                                        jArr9[iB5] = jArr9[i36];
                                        jArr9[i36] = 0;
                                        iB4 = i36;
                                    } else {
                                        jArr8[i42] = (((long) (i39 & 127)) << i43) | (j17 & (~(255 << i43)));
                                        if (iB4 == -1) {
                                            iB4 = F.b(jArr8, i36 + 1, i35);
                                        }
                                        jArr9[iB4] = jArr9[iB5];
                                        jArr9[iB5] = jArr9[i36];
                                        jArr9[i36] = jArr9[iB4];
                                        i36--;
                                    }
                                    jArr8[jArr8.length - 1] = (jArr8[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i36++;
                                    jC = jC;
                                    j9 = j9;
                                }
                                j12 = 128;
                            }
                        }
                        j2 = jC;
                        j3 = j9;
                        wVar4.f3009e = F.c(wVar4.f3007c) - wVar4.f3008d;
                    }
                    iB = wVar4.b(i21);
                }
                wVar4.f3008d++;
                int i44 = wVar4.f3009e;
                long[] jArr10 = wVar4.f3005a;
                int i45 = iB >> 3;
                long j18 = jArr10[i45];
                int i46 = (iB & 7) << 3;
                wVar4.f3009e = i44 - (((j18 >> i46) & 255) == 128 ? 1 : 0);
                int i47 = wVar4.f3007c;
                long j19 = (j18 & (~(255 << i46))) | (j3 << i46);
                jArr10[i45] = j19;
                jArr10[(((iB - 7) & i47) + (i47 & 7)) >> 3] = j19;
                break;
            }
            i25 += 8;
            i24 = (i24 + i25) & i23;
        }
        wVar4.f3006b[iB] = j2;
        bVar = this;
        sVar = bVar.f2168d;
        sVarG = T.d.g(sVar);
        if (sVarG != null) {
            nVar7 = sVarG.f1546d;
            if (nVar7.f1557p) {
                p000a.a.T("visitLocalDescendants called on an unattached node");
                throw null;
            }
            if ((nVar7.f1548g & 9216) != 0) {
                nVar3 = null;
                while (nVar8 != null) {
                    i3 = nVar8.f;
                    if ((i3 & 9216) == 0) {
                        if ((i3 & 1024) != 0) {
                            break;
                            break;
                        }
                        nVar3 = nVar8;
                    }
                }
            } else {
                nVar3 = null;
            }
            if (nVar3 == null) {
                if (sVarG != null) {
                    nVar4 = sVarG.f1546d;
                    if (nVar4.f1557p) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    c0190zL2 = p000a.a.L(sVarG);
                    loop13: while (true) {
                        if (c0190zL2 != null) {
                            E3 = 0;
                            break;
                        }
                        if ((((n) c0190zL2.f3271z.f).f1548g & 8192) != 0) {
                            while (nVar4 != null) {
                                if ((nVar4.f & 8192) != 0) {
                                    r7 = 0;
                                    E3 = nVar4;
                                    while (E3 != 0) {
                                        if (E3 instanceof p004b0.d) {
                                            break loop13;
                                            break loop13;
                                        }
                                        if ((E3.f & 8192) == 0) {
                                        }
                                        E3 = p000a.a.e(r7);
                                    }
                                }
                                nVar4 = nVar4.f1549h;
                            }
                        }
                        c0190zL2 = c0190zL2.q();
                        if (c0190zL2 != null) {
                        }
                    }
                    interfaceC0173h2 = (p004b0.d) E3;
                    if (interfaceC0173h2 != null) {
                        nVar3 = ((n) interfaceC0173h2).f1546d;
                    } else {
                        nVar = sVar.f1546d;
                        if (nVar.f1557p) {
                            throw new IllegalStateException("visitAncestors called on an unattached node");
                        }
                        nVar2 = nVar.f1549h;
                        c0190zL = p000a.a.L(sVar);
                        loop17: while (true) {
                            if (c0190zL != null) {
                                E2 = 0;
                                break;
                            }
                            if ((((n) c0190zL.f3271z.f).f1548g & 8192) != 0) {
                                while (nVar2 != null) {
                                    if ((nVar2.f & 8192) != 0) {
                                        E2 = nVar2;
                                        r6 = 0;
                                        while (E2 != 0) {
                                            if (E2 instanceof p004b0.d) {
                                                break loop17;
                                                break loop17;
                                            }
                                            if ((E2.f & 8192) == 0) {
                                            }
                                            E2 = p000a.a.e(r6);
                                        }
                                    }
                                    nVar2 = nVar2.f1549h;
                                }
                            }
                            c0190zL = c0190zL.q();
                            if (c0190zL != null) {
                            }
                        }
                        interfaceC0173h = (p004b0.d) E2;
                        if (interfaceC0173h != null) {
                            nVar3 = ((n) interfaceC0173h).f1546d;
                        } else {
                            nVar3 = null;
                        }
                    }
                } else {
                    nVar = sVar.f1546d;
                    if (nVar.f1557p) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    nVar2 = nVar.f1549h;
                    c0190zL = p000a.a.L(sVar);
                    loop17: while (true) {
                        if (c0190zL != null) {
                            E2 = 0;
                            break;
                        }
                        if ((((n) c0190zL.f3271z.f).f1548g & 8192) != 0) {
                            while (nVar2 != null) {
                                if ((nVar2.f & 8192) != 0) {
                                    E2 = nVar2;
                                    r6 = 0;
                                    while (E2 != 0) {
                                        if (E2 instanceof p004b0.d) {
                                            break loop17;
                                            break loop17;
                                        }
                                        if ((E2.f & 8192) == 0) {
                                        }
                                        E2 = p000a.a.e(r6);
                                    }
                                }
                                nVar2 = nVar2.f1549h;
                            }
                        }
                        c0190zL = c0190zL.q();
                        if (c0190zL != null) {
                        }
                    }
                    interfaceC0173h = (p004b0.d) E2;
                    if (interfaceC0173h != null) {
                        nVar3 = ((n) interfaceC0173h).f1546d;
                    } else {
                        nVar3 = null;
                    }
                }
            }
        } else if (sVarG != null) {
            nVar4 = sVarG.f1546d;
            if (nVar4.f1557p) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            c0190zL2 = p000a.a.L(sVarG);
            loop13: while (true) {
                if (c0190zL2 != null) {
                    E3 = 0;
                    break;
                }
                if ((((n) c0190zL2.f3271z.f).f1548g & 8192) != 0) {
                    while (nVar4 != null) {
                        if ((nVar4.f & 8192) != 0) {
                            r7 = 0;
                            E3 = nVar4;
                            while (E3 != 0) {
                                if (E3 instanceof p004b0.d) {
                                    break loop13;
                                    break loop13;
                                }
                                if ((E3.f & 8192) == 0) {
                                }
                                E3 = p000a.a.e(r7);
                            }
                        }
                        nVar4 = nVar4.f1549h;
                    }
                }
                c0190zL2 = c0190zL2.q();
                if (c0190zL2 != null) {
                }
            }
            interfaceC0173h2 = (p004b0.d) E3;
            if (interfaceC0173h2 != null) {
                nVar3 = ((n) interfaceC0173h2).f1546d;
            } else {
                nVar = sVar.f1546d;
                if (nVar.f1557p) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                nVar2 = nVar.f1549h;
                c0190zL = p000a.a.L(sVar);
                loop17: while (true) {
                    if (c0190zL != null) {
                        E2 = 0;
                        break;
                    }
                    if ((((n) c0190zL.f3271z.f).f1548g & 8192) != 0) {
                        while (nVar2 != null) {
                            if ((nVar2.f & 8192) != 0) {
                                E2 = nVar2;
                                r6 = 0;
                                while (E2 != 0) {
                                    if (E2 instanceof p004b0.d) {
                                        break loop17;
                                        break loop17;
                                    }
                                    if ((E2.f & 8192) == 0) {
                                    }
                                    E2 = p000a.a.e(r6);
                                }
                            }
                            nVar2 = nVar2.f1549h;
                        }
                    }
                    c0190zL = c0190zL.q();
                    if (c0190zL != null) {
                    }
                }
                interfaceC0173h = (p004b0.d) E2;
                if (interfaceC0173h != null) {
                    nVar3 = ((n) interfaceC0173h).f1546d;
                } else {
                    nVar3 = null;
                }
            }
        } else {
            nVar = sVar.f1546d;
            if (nVar.f1557p) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            nVar2 = nVar.f1549h;
            c0190zL = p000a.a.L(sVar);
            loop17: while (true) {
                if (c0190zL != null) {
                    E2 = 0;
                    break;
                }
                if ((((n) c0190zL.f3271z.f).f1548g & 8192) != 0) {
                    while (nVar2 != null) {
                        if ((nVar2.f & 8192) != 0) {
                            E2 = nVar2;
                            r6 = 0;
                            while (E2 != 0) {
                                if (E2 instanceof p004b0.d) {
                                    break loop17;
                                    break loop17;
                                }
                                if ((E2.f & 8192) == 0) {
                                }
                                E2 = p000a.a.e(r6);
                            }
                        }
                        nVar2 = nVar2.f1549h;
                    }
                }
                c0190zL = c0190zL.q();
                if (c0190zL != null) {
                }
            }
            interfaceC0173h = (p004b0.d) E2;
            if (interfaceC0173h != null) {
                nVar3 = ((n) interfaceC0173h).f1546d;
            } else {
                nVar3 = null;
            }
        }
        if (nVar3 != null) {
            return false;
        }
        nVar5 = nVar3.f1546d;
        if (nVar5.f1557p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        nVar6 = nVar5.f1549h;
        c0190zL3 = p000a.a.L(nVar3);
        arrayList = null;
        while (c0190zL3 != null) {
            if ((((n) c0190zL3.f3271z.f).f1548g & 8192) != 0) {
                while (nVar6 != null) {
                    if ((nVar6.f & 8192) != 0) {
                        nVarE = nVar6;
                        dVar = null;
                        while (nVarE != null) {
                            if (nVarE instanceof p004b0.d) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(nVarE);
                            } else if ((nVarE.f & 8192) == 0) {
                            }
                            nVarE = p000a.a.e(dVar);
                        }
                    }
                    nVar6 = nVar6.f1549h;
                }
            }
            c0190zL3 = c0190zL3.q();
            if (c0190zL3 != null) {
            }
        }
        if (arrayList != null) {
            keyEvent2 = keyEvent;
        } else {
            keyEvent2 = keyEvent;
        }
        E4 = nVar3.f1546d;
        r2 = 0;
        while (E4 != 0) {
            if (E4 instanceof p004b0.d) {
                if (((p004b0.d) E4).p(keyEvent2)) {
                    return true;
                }
            } else if ((E4.f & 8192) == 0) {
            }
            E4 = p000a.a.e(r2);
        }
        if (((Boolean) aVar.d()).booleanValue()) {
            return true;
        }
        z2 = true;
        E5 = nVar3.f1546d;
        r8 = 0;
        while (E5 != 0) {
            if (E5 instanceof p004b0.d) {
                if (((p004b0.d) E5).F(keyEvent2)) {
                    return z2;
                }
            } else if ((E5.f & 8192) == 0) {
            }
            E5 = p000a.a.e(r8);
            z2 = true;
        }
        if (arrayList != null) {
            return false;
        }
        size = arrayList.size();
        while (i2 < size) {
            if (((p004b0.d) arrayList.get(i2)).F(keyEvent2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0070 A[PHI: r11
  0x0070: PHI (r11v16 T.o) = (r11v13 T.o), (r11v20 T.o) binds: [B:43:0x0090, B:28:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, v1.c] */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.Object, v1.c] */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [E.d] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [E.d] */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.getSVar()" because "result" is null
        	at jadx.core.dex.visitors.PrepareForCodeGen.removeInstructions(PrepareForCodeGen.java:118)
        	at jadx.core.dex.visitors.PrepareForCodeGen.visit(PrepareForCodeGen.java:85)
        */
    public final java.lang.Boolean c(int r19, U.d r20, v1.c r21) {
        /*
            Method dump skipped, instruction units count: 572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.b.c(int, U.d, v1.c):java.lang.Boolean");
    }
}
