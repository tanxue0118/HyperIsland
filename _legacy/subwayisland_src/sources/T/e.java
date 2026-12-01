package T;

import android.os.Build;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import p023j.D;
import p024j0.AbstractC0174i;
import p027k0.C0234w;
import p054x.W;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e extends w1.g implements v1.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f1636l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i2, Object obj, Class cls, String str, String str2, int i3, int i4) {
        super(i2, obj, cls, str, str2, i3);
        this.f1636l = i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // v1.a
    public final Object d() {
        f fVar;
        D d2;
        D d3;
        Object[] objArr;
        long[] jArr;
        Object[] objArr2;
        long[] jArr2;
        E.d dVar;
        f fVar2;
        D d4;
        D d5;
        Object[] objArr3;
        long[] jArr3;
        Object[] objArr4;
        long[] jArr4;
        int i2;
        E.d dVar2;
        Object[] objArr5;
        long[] jArr5;
        switch (this.f1636l) {
            case 0:
                f fVar3 = (f) this.f5148e;
                D d6 = fVar3.f1641e;
                Object[] objArr6 = d6.f2939b;
                long[] jArr6 = d6.f2938a;
                int length = jArr6.length - 2;
                char c2 = 7;
                long j2 = -9187201950435737472L;
                D d7 = fVar3.f1639c;
                int i3 = 8;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j3 = jArr6[i4];
                        if ((((~j3) << c2) & j3 & j2) != j2) {
                            int i5 = 8 - ((~(i4 - length)) >>> 31);
                            int i6 = 0;
                            while (i6 < i5) {
                                if ((j3 & 255) < 128) {
                                    O.n nVar = (O.n) ((m) objArr6[(i4 << 3) + i6]);
                                    O.n nVarE = nVar.f1546d;
                                    if (nVarE.f1557p) {
                                        E.d dVar3 = null;
                                        while (nVarE != null) {
                                            if (nVarE instanceof s) {
                                                d7.a((s) nVarE);
                                            } else {
                                                if ((nVarE.f & 1024) != 0 && (nVarE instanceof AbstractC0174i)) {
                                                    O.n nVar2 = ((AbstractC0174i) nVarE).f3207r;
                                                    objArr5 = objArr6;
                                                    int i7 = 0;
                                                    while (nVar2 != null) {
                                                        long[] jArr7 = jArr6;
                                                        if ((nVar2.f & 1024) != 0) {
                                                            i7++;
                                                            if (i7 == 1) {
                                                                nVarE = nVar2;
                                                            } else {
                                                                if (dVar3 == null) {
                                                                    dVar3 = new E.d(new O.n[16]);
                                                                }
                                                                if (nVarE != null) {
                                                                    dVar3.b(nVarE);
                                                                    nVarE = null;
                                                                }
                                                                dVar3.b(nVar2);
                                                                i7 = i7;
                                                            }
                                                        }
                                                        nVar2 = nVar2.f1550i;
                                                        jArr6 = jArr7;
                                                    }
                                                    jArr5 = jArr6;
                                                    if (i7 == 1) {
                                                    }
                                                    objArr6 = objArr5;
                                                    jArr6 = jArr5;
                                                }
                                                nVarE = p000a.a.e(dVar3);
                                                objArr6 = objArr5;
                                                jArr6 = jArr5;
                                            }
                                            objArr5 = objArr6;
                                            jArr5 = jArr6;
                                            nVarE = p000a.a.e(dVar3);
                                            objArr6 = objArr5;
                                            jArr6 = jArr5;
                                        }
                                        objArr4 = objArr6;
                                        jArr4 = jArr6;
                                        O.n nVar3 = nVar.f1546d;
                                        if (!nVar3.f1557p) {
                                            throw new IllegalStateException("visitChildren called on an unattached node");
                                        }
                                        E.d dVar4 = new E.d(new O.n[16]);
                                        O.n nVar4 = nVar3.f1550i;
                                        if (nVar4 == null) {
                                            p000a.a.d(dVar4, nVar3);
                                        } else {
                                            dVar4.b(nVar4);
                                        }
                                        while (dVar4.k()) {
                                            O.n nVarE2 = (O.n) dVar4.m(dVar4.f - 1);
                                            if ((nVarE2.f1548g & 1024) == 0) {
                                                p000a.a.d(dVar4, nVarE2);
                                            } else {
                                                while (nVarE2 != null) {
                                                    if ((nVarE2.f & 1024) != 0) {
                                                        E.d dVar5 = null;
                                                        while (nVarE2 != null) {
                                                            if (nVarE2 instanceof s) {
                                                                d7.a((s) nVarE2);
                                                            } else {
                                                                if ((nVarE2.f & 1024) != 0 && (nVarE2 instanceof AbstractC0174i)) {
                                                                    O.n nVar5 = ((AbstractC0174i) nVarE2).f3207r;
                                                                    int i8 = 0;
                                                                    while (nVar5 != null) {
                                                                        if ((nVar5.f & 1024) != 0) {
                                                                            i8++;
                                                                            if (i8 == 1) {
                                                                                dVar4 = dVar4;
                                                                                nVarE2 = nVar5;
                                                                            } else {
                                                                                if (dVar5 == null) {
                                                                                    dVar5 = new E.d(new O.n[16]);
                                                                                }
                                                                                if (nVarE2 != null) {
                                                                                    dVar5.b(nVarE2);
                                                                                    nVarE2 = null;
                                                                                }
                                                                                dVar5.b(nVar5);
                                                                            }
                                                                        } else {
                                                                            dVar4 = dVar4;
                                                                        }
                                                                        nVar5 = nVar5.f1550i;
                                                                        dVar4 = dVar4;
                                                                    }
                                                                    dVar2 = dVar4;
                                                                    if (i8 == 1) {
                                                                    }
                                                                    dVar4 = dVar2;
                                                                }
                                                                nVarE2 = p000a.a.e(dVar5);
                                                                dVar4 = dVar2;
                                                            }
                                                            dVar2 = dVar4;
                                                            nVarE2 = p000a.a.e(dVar5);
                                                            dVar4 = dVar2;
                                                        }
                                                    }
                                                    nVarE2 = nVarE2.f1550i;
                                                    dVar4 = dVar4;
                                                }
                                            }
                                        }
                                    } else {
                                        objArr4 = objArr6;
                                        jArr4 = jArr6;
                                    }
                                    i2 = 8;
                                } else {
                                    objArr4 = objArr6;
                                    jArr4 = jArr6;
                                    i2 = i3;
                                }
                                j3 >>= i2;
                                i6++;
                                i3 = i2;
                                objArr6 = objArr4;
                                jArr6 = jArr4;
                                break;
                            }
                            objArr3 = objArr6;
                            jArr3 = jArr6;
                            if (i5 == i3) {
                            }
                        } else {
                            objArr3 = objArr6;
                            jArr3 = jArr6;
                        }
                        if (i4 != length) {
                            i4++;
                            objArr6 = objArr3;
                            jArr6 = jArr3;
                            c2 = 7;
                            i3 = 8;
                            j2 = -9187201950435737472L;
                        }
                    }
                }
                d6.b();
                D d8 = fVar3.f1640d;
                Object[] objArr7 = d8.f2939b;
                long[] jArr8 = d8.f2938a;
                int length2 = jArr8.length - 2;
                D d9 = fVar3.f;
                if (length2 >= 0) {
                    int i9 = 0;
                    while (true) {
                        long j4 = jArr8[i9];
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i10 = 8 - ((~(i9 - length2)) >>> 31);
                            int i11 = 0;
                            while (i11 < i10) {
                                if ((j4 & 255) < 128) {
                                    c cVar = (c) objArr7[(i9 << 3) + i11];
                                    O.n nVar6 = (O.n) cVar;
                                    objArr2 = objArr7;
                                    O.n nVar7 = nVar6.f1546d;
                                    jArr2 = jArr8;
                                    boolean z2 = nVar7.f1557p;
                                    r rVar = r.f;
                                    if (z2) {
                                        boolean z3 = false;
                                        O.n nVarE3 = nVar7;
                                        boolean z4 = true;
                                        s sVar = null;
                                        E.d dVar6 = null;
                                        while (nVarE3 != null) {
                                            r rVar2 = rVar;
                                            if (nVarE3 instanceof s) {
                                                s sVar2 = (s) nVarE3;
                                                if (sVar != null) {
                                                    z3 = true;
                                                }
                                                if (d7.c(sVar2)) {
                                                    d9.a(sVar2);
                                                    z4 = false;
                                                }
                                                fVar2 = fVar3;
                                                d4 = d6;
                                                d5 = d8;
                                                sVar = sVar2;
                                            } else if ((nVarE3.f & 1024) == 0 || !(nVarE3 instanceof AbstractC0174i)) {
                                                fVar2 = fVar3;
                                                d4 = d6;
                                                d5 = d8;
                                            } else {
                                                O.n nVar8 = ((AbstractC0174i) nVarE3).f3207r;
                                                d4 = d6;
                                                int i12 = 0;
                                                while (nVar8 != null) {
                                                    f fVar4 = fVar3;
                                                    if ((nVar8.f & 1024) != 0) {
                                                        i12++;
                                                        if (i12 == 1) {
                                                            d8 = d8;
                                                            nVarE3 = nVar8;
                                                        } else {
                                                            E.d dVar7 = dVar6 == null ? new E.d(new O.n[16]) : dVar6;
                                                            if (nVarE3 != null) {
                                                                dVar7.b(nVarE3);
                                                                nVarE3 = null;
                                                            }
                                                            dVar7.b(nVar8);
                                                            dVar6 = dVar7;
                                                            i12 = i12;
                                                        }
                                                    } else {
                                                        d8 = d8;
                                                    }
                                                    nVar8 = nVar8.f1550i;
                                                    fVar3 = fVar4;
                                                    d8 = d8;
                                                }
                                                fVar2 = fVar3;
                                                d5 = d8;
                                                if (i12 == 1) {
                                                }
                                                rVar = rVar2;
                                                d6 = d4;
                                                fVar3 = fVar2;
                                                d8 = d5;
                                            }
                                            nVarE3 = p000a.a.e(dVar6);
                                            rVar = rVar2;
                                            d6 = d4;
                                            fVar3 = fVar2;
                                            d8 = d5;
                                        }
                                        fVar3 = fVar3;
                                        d6 = d6;
                                        d8 = d8;
                                        r rVar3 = rVar;
                                        O.n nVar9 = nVar6.f1546d;
                                        if (!nVar9.f1557p) {
                                            throw new IllegalStateException("visitChildren called on an unattached node");
                                        }
                                        E.d dVar8 = new E.d(new O.n[16]);
                                        O.n nVar10 = nVar9.f1550i;
                                        if (nVar10 == null) {
                                            p000a.a.d(dVar8, nVar9);
                                        } else {
                                            dVar8.b(nVar10);
                                        }
                                        while (dVar8.k()) {
                                            O.n nVarE4 = (O.n) dVar8.m(dVar8.f - 1);
                                            if ((nVarE4.f1548g & 1024) == 0) {
                                                p000a.a.d(dVar8, nVarE4);
                                            } else {
                                                while (true) {
                                                    if (nVarE4 != null) {
                                                        if ((nVarE4.f & 1024) != 0) {
                                                            E.d dVar9 = null;
                                                            while (nVarE4 != null) {
                                                                if (nVarE4 instanceof s) {
                                                                    s sVar3 = (s) nVarE4;
                                                                    if (sVar != null) {
                                                                        z3 = true;
                                                                    }
                                                                    if (d7.c(sVar3)) {
                                                                        d9.a(sVar3);
                                                                        z4 = false;
                                                                    }
                                                                    sVar = sVar3;
                                                                } else {
                                                                    if ((nVarE4.f & 1024) != 0 && (nVarE4 instanceof AbstractC0174i)) {
                                                                        O.n nVar11 = ((AbstractC0174i) nVarE4).f3207r;
                                                                        int i13 = 0;
                                                                        while (nVar11 != null) {
                                                                            if ((nVar11.f & 1024) != 0) {
                                                                                i13++;
                                                                                if (i13 == 1) {
                                                                                    nVarE4 = nVar11;
                                                                                } else {
                                                                                    if (dVar9 == null) {
                                                                                        dVar9 = new E.d(new O.n[16]);
                                                                                    }
                                                                                    if (nVarE4 != null) {
                                                                                        dVar9.b(nVarE4);
                                                                                        nVarE4 = null;
                                                                                    }
                                                                                    dVar9.b(nVar11);
                                                                                }
                                                                                nVar11 = nVar11.f1550i;
                                                                                dVar8 = dVar8;
                                                                            }
                                                                            nVar11 = nVar11.f1550i;
                                                                            dVar8 = dVar8;
                                                                        }
                                                                        dVar = dVar8;
                                                                        if (i13 == 1) {
                                                                        }
                                                                        dVar8 = dVar;
                                                                    }
                                                                    nVarE4 = p000a.a.e(dVar9);
                                                                    dVar8 = dVar;
                                                                }
                                                                dVar = dVar8;
                                                                nVarE4 = p000a.a.e(dVar9);
                                                                dVar8 = dVar;
                                                            }
                                                        } else {
                                                            nVarE4 = nVarE4.f1550i;
                                                            dVar8 = dVar8;
                                                        }
                                                    }
                                                }
                                            }
                                            dVar8 = dVar8;
                                        }
                                        if (z4) {
                                            cVar.H(z3 ? d.o(cVar) : sVar != null ? sVar.x0() : rVar3);
                                        }
                                    } else {
                                        cVar.H(rVar);
                                    }
                                    j4 >>= 8;
                                    i11++;
                                    objArr7 = objArr2;
                                    jArr8 = jArr2;
                                    d6 = d6;
                                    fVar3 = fVar3;
                                    d8 = d8;
                                } else {
                                    objArr2 = objArr7;
                                    jArr2 = jArr8;
                                }
                                j4 >>= 8;
                                i11++;
                                objArr7 = objArr2;
                                jArr8 = jArr2;
                                d6 = d6;
                                fVar3 = fVar3;
                                d8 = d8;
                            }
                            fVar = fVar3;
                            d2 = d6;
                            d3 = d8;
                            objArr = objArr7;
                            jArr = jArr8;
                            if (i10 == 8) {
                            }
                        } else {
                            fVar = fVar3;
                            d2 = d6;
                            d3 = d8;
                            objArr = objArr7;
                            jArr = jArr8;
                        }
                        if (i9 != length2) {
                            i9++;
                            objArr7 = objArr;
                            jArr8 = jArr;
                            d6 = d2;
                            fVar3 = fVar;
                            d8 = d3;
                        }
                    }
                } else {
                    fVar = fVar3;
                    d2 = d6;
                    d3 = d8;
                }
                d3.b();
                Object[] objArr8 = d7.f2939b;
                long[] jArr9 = d7.f2938a;
                int length3 = jArr9.length - 2;
                if (length3 >= 0) {
                    int i14 = 0;
                    while (true) {
                        long j5 = jArr9[i14];
                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i15 = 8 - ((~(i14 - length3)) >>> 31);
                            for (int i16 = 0; i16 < i15; i16++) {
                                if ((j5 & 255) < 128) {
                                    s sVar4 = (s) objArr8[(i14 << 3) + i16];
                                    if (sVar4.f1557p) {
                                        r rVarX0 = sVar4.x0();
                                        sVar4.A0();
                                        if (rVarX0 != sVar4.x0() || d9.c(sVar4)) {
                                            d.A(sVar4);
                                        }
                                    }
                                }
                                j5 >>= 8;
                            }
                            if (i15 == 8) {
                            }
                        }
                        if (i14 != length3) {
                            i14++;
                        }
                    }
                }
                d7.b();
                d9.b();
                fVar.f1638b.d();
                if (!d2.g()) {
                    p000a.a.T("Unprocessed FocusProperties nodes");
                    throw null;
                }
                if (!d3.g()) {
                    p000a.a.T("Unprocessed FocusEvent nodes");
                    throw null;
                }
                if (d7.g()) {
                    return p025j1.l.f3281a;
                }
                p000a.a.T("Unprocessed FocusTarget nodes");
                throw null;
            case 1:
                androidx.compose.ui.focus.b bVar = (androidx.compose.ui.focus.b) this.f5148e;
                if (bVar.f2168d.x0() == r.f) {
                    bVar.f2166b.d();
                }
                return p025j1.l.f3281a;
            case 2:
                View view = (View) this.f5148e;
                if (Build.VERSION.SDK_INT >= 30) {
                    p034n0.g.a(view, 1);
                }
                ContentCaptureSession contentCaptureSessionA = p034n0.f.a(view);
                if (contentCaptureSessionA == null) {
                    return null;
                }
                return new p034n0.d(contentCaptureSessionA, view);
            case 3:
                C0234w c0234w = (C0234w) this.f5148e;
                if (c0234w.isFocused() || c0234w.hasFocus()) {
                    c0234w.clearFocus();
                }
                return p025j1.l.f3281a;
            case 4:
                W w2 = (W) this.f5148e;
                w2.b();
                w2.i();
                return p025j1.l.f3281a;
            default:
                ((W) this.f5148e).k();
                return p025j1.l.f3281a;
        }
    }
}
