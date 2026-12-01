package p050v;

import C.AbstractC0026n;
import C.C0;
import C.C0005c0;
import C.C0006d;
import C.C0012g;
import C.C0024m;
import C.C0034r0;
import C.C0046x0;
import C.C0047y;
import C.InterfaceC0038t0;
import C.r;
import L.k;
import O.l;
import O.o;
import V0.u;
import android.text.Spanned;
import androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.TextStringSimpleElement;
import java.text.BreakIterator;
import p010d0.C0123a;
import p024j0.C0169d;
import p024j0.C0170e;
import p024j0.C0175j;
import p024j0.InterfaceC0171f;
import p027k0.AbstractC0214l0;
import p033n.AbstractC0278w;
import p045s0.C0325e;
import p045s0.F;
import p052w.h;
import p054x.W;
import p054x.b0;
import p054x.e0;
import p054x.h0;
import p054x.i0;
import p055x0.d;
import v1.a;
import v1.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f4972a = new f(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0123a f4973b = new C0123a(1008);

    /* JADX WARN: Code duplicated, block: B:131:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00af  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:91:0x0101  */
    /* JADX WARN: Code duplicated, block: B:92:0x0103  */
    /* JADX WARN: Code duplicated, block: B:94:0x0107 A[ADDED_TO_REGION] */
    public static final void a(String str, o oVar, F f, c cVar, int i2, boolean z2, int i3, int i4, A0.i iVar, r rVar, int i5, int i6) {
        int i7;
        c cVar2;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z3;
        int i12;
        int i13;
        int i14;
        A0.i iVar2;
        c cVar3;
        int i15;
        boolean z4;
        int i16;
        boolean z5;
        h hVar;
        int i17;
        o oVarD;
        int i18;
        int i19;
        C0046x0 c0046x0S;
        int i20;
        r rVar2 = rVar;
        rVar2.R(-1186827822);
        if ((i5 & 6) == 0) {
            i7 = (rVar2.f(str) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= rVar2.f(oVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i7 |= rVar2.f(f) ? 256 : 128;
        }
        int i21 = i6 & 8;
        if (i21 == 0) {
            if ((i5 & 3072) == 0) {
                cVar2 = cVar;
                i7 |= rVar2.h(cVar2) ? 2048 : 1024;
            }
            i8 = 16 & i6;
            if (i8 != 0) {
                if ((i5 & 24576) == 0) {
                    i9 = i2;
                    if (rVar2.d(i9)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i7 |= i10;
                }
                i11 = 32 & i6;
                if (i11 != 0) {
                    if ((196608 & i5) == 0) {
                        z3 = z2;
                        if (rVar2.g(z3)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i7 |= i12;
                    }
                    if ((i5 & 1572864) == 0) {
                        if (rVar2.d(i3)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i7 |= i20;
                    }
                    i13 = 128 & i6;
                    if (i13 != 0) {
                        i7 |= 12582912;
                    } else if ((i5 & 12582912) == 0) {
                        if (rVar2.d(i4)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i7 |= i14;
                    }
                    if (((i7 | 100663296) & 38347923) == 38347922 || !rVar.y()) {
                        iVar2 = null;
                        if (i21 != 0) {
                            cVar3 = null;
                        } else {
                            cVar3 = cVar2;
                        }
                        if (i8 != 0) {
                            i15 = 1;
                        } else {
                            i15 = i9;
                        }
                        if (i11 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i13 != 0) {
                            i16 = 1;
                        } else {
                            i16 = i4;
                        }
                        if (i16 > 0 || i3 <= 0) {
                            throw new IllegalArgumentException(("both minLines " + i16 + " and maxLines " + i3 + " must be greater than zero").toString());
                        }
                        if (i16 > i3) {
                            throw new IllegalArgumentException(AbstractC0026n.g("minLines ", i16, " must be less than or equal to maxLines ", i3).toString());
                        }
                        b0 b0Var = (b0) rVar2.k(e0.f5289a);
                        if (b0Var != null) {
                            rVar2.Q(-1589202404);
                            long j2 = ((h0) rVar2.k(i0.f5307a)).f5305b;
                            Object[] objArr = {b0Var};
                            C0 c2 = new C0(10, b0Var);
                            b bVar = b.f;
                            I1.i iVar3 = k.f1363a;
                            I1.i iVar4 = new I1.i(c2, 2, bVar);
                            boolean zH = rVar2.h(b0Var);
                            Object objH = rVar.H();
                            C0005c0 c0005c0 = C0024m.f475a;
                            if (zH || objH == c0005c0) {
                                objH = new C0034r0(18, b0Var);
                                rVar2.Y(objH);
                            }
                            z5 = false;
                            long jLongValue = ((Number) p004b0.c.N(objArr, iVar4, (a) objH, rVar, 0, 4)).longValue();
                            boolean zE = rVar2.e(jLongValue) | rVar2.f(b0Var) | rVar2.e(j2);
                            Object objH2 = rVar.H();
                            if (zE || objH2 == c0005c0) {
                                objH2 = new h(jLongValue, b0Var, j2);
                                rVar2.Y(objH2);
                            }
                            hVar = (h) objH2;
                            rVar2.q(false);
                        } else {
                            z5 = false;
                            rVar2.Q(-1588686502);
                            rVar2.q(false);
                            hVar = null;
                        }
                        if (hVar == null && cVar3 == null) {
                            rVar2.Q(-1587866335);
                            i17 = i16;
                            oVarD = androidx.compose.ui.graphics.a.a(oVar, 0.0f, 0.0f, null, false, 131071).d(new TextStringSimpleElement(str, f, (d) rVar2.k(AbstractC0214l0.f3543i), i15, z4, i3, i16, null));
                            rVar2.q(z5);
                            rVar2 = rVar2;
                        } else {
                            i17 = i16;
                            rVar2.Q(-1588564052);
                            o oVarA = androidx.compose.ui.graphics.a.a(oVar, 0.0f, 0.0f, null, false, 131071);
                            C0325e c0325e = new C0325e(str, null, null, null);
                            d dVar = (d) rVar2.k(AbstractC0214l0.f3543i);
                            if (hVar == null) {
                                oVarD = oVarA.d(l.f1545a).d(new TextAnnotatedStringElement(c0325e, f, dVar, cVar3, i15, z4, i3, i17, null));
                            } else {
                                oVarD = oVarA.d(hVar.f5089i).d(new SelectableTextAnnotatedStringElement(c0325e, f, dVar, cVar3, i15, z4, i3, i17, hVar, null));
                            }
                            rVar2.q(z5);
                        }
                        d dVar2 = d.f4966a;
                        int i22 = rVar2.f507N;
                        o oVarD2 = O.a.d(rVar2, oVarD);
                        InterfaceC0038t0 interfaceC0038t0M = rVar.m();
                        InterfaceC0171f.f3196c.getClass();
                        C0175j c0175j = C0170e.f3192b;
                        rVar.S();
                        if (rVar2.f506M) {
                            rVar2.l(c0175j);
                        } else {
                            rVar.b0();
                        }
                        C0006d.L(rVar2, dVar2, C0170e.f3195e);
                        C0006d.L(rVar2, interfaceC0038t0M, C0170e.f3194d);
                        C0006d.L(rVar2, oVarD2, C0170e.f3193c);
                        C0169d c0169d = C0170e.f;
                        if (rVar2.f506M || !w1.i.a(rVar.H(), Integer.valueOf(i22))) {
                            AbstractC0026n.k(i22, rVar2, i22, c0169d);
                        }
                        rVar2.q(true);
                        i18 = i17;
                        cVar2 = cVar3;
                        i19 = i15;
                        z3 = z4;
                    } else {
                        rVar.L();
                        i18 = i4;
                        iVar2 = iVar;
                        i19 = i9;
                    }
                    c0046x0S = rVar.s();
                    if (c0046x0S != null) {
                        c0046x0S.f578d = new a(str, oVar, f, cVar2, i19, z3, i3, i18, iVar2, i5, i6);
                    }
                }
                i7 |= 196608;
                z3 = z2;
                if ((i5 & 1572864) == 0) {
                    if (rVar2.d(i3)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i7 |= i20;
                }
                i13 = 128 & i6;
                if (i13 != 0) {
                    i7 |= 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (rVar2.d(i4)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i7 |= i14;
                }
                if (((i7 | 100663296) & 38347923) == 38347922) {
                    iVar2 = null;
                    if (i21 != 0) {
                        cVar3 = null;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i8 != 0) {
                        i15 = 1;
                    } else {
                        i15 = i9;
                    }
                    if (i11 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i13 != 0) {
                        i16 = 1;
                    } else {
                        i16 = i4;
                    }
                    if (i16 > 0) {
                    }
                    throw new IllegalArgumentException(("both minLines " + i16 + " and maxLines " + i3 + " must be greater than zero").toString());
                }
                iVar2 = null;
                if (i21 != 0) {
                    cVar3 = null;
                } else {
                    cVar3 = cVar2;
                }
                if (i8 != 0) {
                    i15 = 1;
                } else {
                    i15 = i9;
                }
                if (i11 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i13 != 0) {
                    i16 = 1;
                } else {
                    i16 = i4;
                }
                if (i16 > 0) {
                }
                throw new IllegalArgumentException(("both minLines " + i16 + " and maxLines " + i3 + " must be greater than zero").toString());
                c0046x0S = rVar.s();
                if (c0046x0S != null) {
                    c0046x0S.f578d = new a(str, oVar, f, cVar2, i19, z3, i3, i18, iVar2, i5, i6);
                }
            }
            i7 |= 24576;
            i9 = i2;
            i11 = 32 & i6;
            if (i11 != 0) {
                if ((196608 & i5) == 0) {
                    z3 = z2;
                    if (rVar2.g(z3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i7 |= i12;
                }
                if ((i5 & 1572864) == 0) {
                    if (rVar2.d(i3)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i7 |= i20;
                }
                i13 = 128 & i6;
                if (i13 != 0) {
                    i7 |= 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (rVar2.d(i4)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i7 |= i14;
                }
                if (((i7 | 100663296) & 38347923) == 38347922) {
                    iVar2 = null;
                    if (i21 != 0) {
                        cVar3 = null;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i8 != 0) {
                        i15 = 1;
                    } else {
                        i15 = i9;
                    }
                    if (i11 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i13 != 0) {
                        i16 = 1;
                    } else {
                        i16 = i4;
                    }
                    if (i16 > 0) {
                    }
                    throw new IllegalArgumentException(("both minLines " + i16 + " and maxLines " + i3 + " must be greater than zero").toString());
                }
                iVar2 = null;
                if (i21 != 0) {
                    cVar3 = null;
                } else {
                    cVar3 = cVar2;
                }
                if (i8 != 0) {
                    i15 = 1;
                } else {
                    i15 = i9;
                }
                if (i11 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i13 != 0) {
                    i16 = 1;
                } else {
                    i16 = i4;
                }
                if (i16 > 0) {
                }
                throw new IllegalArgumentException(("both minLines " + i16 + " and maxLines " + i3 + " must be greater than zero").toString());
                c0046x0S = rVar.s();
                if (c0046x0S != null) {
                    c0046x0S.f578d = new a(str, oVar, f, cVar2, i19, z3, i3, i18, iVar2, i5, i6);
                }
            }
            i7 |= 196608;
            z3 = z2;
            if ((i5 & 1572864) == 0) {
                if (rVar2.d(i3)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i7 |= i20;
            }
            i13 = 128 & i6;
            if (i13 != 0) {
                i7 |= 12582912;
            } else if ((i5 & 12582912) == 0) {
                if (rVar2.d(i4)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i7 |= i14;
            }
            if (((i7 | 100663296) & 38347923) == 38347922) {
                iVar2 = null;
                if (i21 != 0) {
                    cVar3 = null;
                } else {
                    cVar3 = cVar2;
                }
                if (i8 != 0) {
                    i15 = 1;
                } else {
                    i15 = i9;
                }
                if (i11 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i13 != 0) {
                    i16 = 1;
                } else {
                    i16 = i4;
                }
                if (i16 > 0) {
                }
                throw new IllegalArgumentException(("both minLines " + i16 + " and maxLines " + i3 + " must be greater than zero").toString());
            }
            iVar2 = null;
            if (i21 != 0) {
                cVar3 = null;
            } else {
                cVar3 = cVar2;
            }
            if (i8 != 0) {
                i15 = 1;
            } else {
                i15 = i9;
            }
            if (i11 != 0) {
                z4 = true;
            } else {
                z4 = z3;
            }
            if (i13 != 0) {
                i16 = 1;
            } else {
                i16 = i4;
            }
            if (i16 > 0) {
            }
            throw new IllegalArgumentException(("both minLines " + i16 + " and maxLines " + i3 + " must be greater than zero").toString());
            c0046x0S = rVar.s();
            if (c0046x0S != null) {
                c0046x0S.f578d = new a(str, oVar, f, cVar2, i19, z3, i3, i18, iVar2, i5, i6);
            }
        }
        i7 |= 3072;
        cVar2 = cVar;
        i8 = 16 & i6;
        if (i8 != 0) {
            if ((i5 & 24576) == 0) {
                i9 = i2;
                if (rVar2.d(i9)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i7 |= i10;
            }
            i11 = 32 & i6;
            if (i11 != 0) {
                if ((196608 & i5) == 0) {
                    z3 = z2;
                    if (rVar2.g(z3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i7 |= i12;
                }
                if ((i5 & 1572864) == 0) {
                    if (rVar2.d(i3)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i7 |= i20;
                }
                i13 = 128 & i6;
                if (i13 != 0) {
                    i7 |= 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (rVar2.d(i4)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i7 |= i14;
                }
                if (((i7 | 100663296) & 38347923) == 38347922) {
                    iVar2 = null;
                    if (i21 != 0) {
                        cVar3 = null;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i8 != 0) {
                        i15 = 1;
                    } else {
                        i15 = i9;
                    }
                    if (i11 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i13 != 0) {
                        i16 = 1;
                    } else {
                        i16 = i4;
                    }
                    if (i16 > 0) {
                    }
                    throw new IllegalArgumentException(("both minLines " + i16 + " and maxLines " + i3 + " must be greater than zero").toString());
                }
                iVar2 = null;
                if (i21 != 0) {
                    cVar3 = null;
                } else {
                    cVar3 = cVar2;
                }
                if (i8 != 0) {
                    i15 = 1;
                } else {
                    i15 = i9;
                }
                if (i11 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i13 != 0) {
                    i16 = 1;
                } else {
                    i16 = i4;
                }
                if (i16 > 0) {
                }
                throw new IllegalArgumentException(("both minLines " + i16 + " and maxLines " + i3 + " must be greater than zero").toString());
                c0046x0S = rVar.s();
                if (c0046x0S != null) {
                    c0046x0S.f578d = new a(str, oVar, f, cVar2, i19, z3, i3, i18, iVar2, i5, i6);
                }
            }
            i7 |= 196608;
            z3 = z2;
            if ((i5 & 1572864) == 0) {
                if (rVar2.d(i3)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i7 |= i20;
            }
            i13 = 128 & i6;
            if (i13 != 0) {
                i7 |= 12582912;
            } else if ((i5 & 12582912) == 0) {
                if (rVar2.d(i4)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i7 |= i14;
            }
            if (((i7 | 100663296) & 38347923) == 38347922) {
                iVar2 = null;
                if (i21 != 0) {
                    cVar3 = null;
                } else {
                    cVar3 = cVar2;
                }
                if (i8 != 0) {
                    i15 = 1;
                } else {
                    i15 = i9;
                }
                if (i11 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i13 != 0) {
                    i16 = 1;
                } else {
                    i16 = i4;
                }
                if (i16 > 0) {
                }
                throw new IllegalArgumentException(("both minLines " + i16 + " and maxLines " + i3 + " must be greater than zero").toString());
            }
            iVar2 = null;
            if (i21 != 0) {
                cVar3 = null;
            } else {
                cVar3 = cVar2;
            }
            if (i8 != 0) {
                i15 = 1;
            } else {
                i15 = i9;
            }
            if (i11 != 0) {
                z4 = true;
            } else {
                z4 = z3;
            }
            if (i13 != 0) {
                i16 = 1;
            } else {
                i16 = i4;
            }
            if (i16 > 0) {
            }
            throw new IllegalArgumentException(("both minLines " + i16 + " and maxLines " + i3 + " must be greater than zero").toString());
            c0046x0S = rVar.s();
            if (c0046x0S != null) {
                c0046x0S.f578d = new a(str, oVar, f, cVar2, i19, z3, i3, i18, iVar2, i5, i6);
            }
        }
        i7 |= 24576;
        i9 = i2;
        i11 = 32 & i6;
        if (i11 != 0) {
            if ((196608 & i5) == 0) {
                z3 = z2;
                if (rVar2.g(z3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i7 |= i12;
            }
            if ((i5 & 1572864) == 0) {
                if (rVar2.d(i3)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i7 |= i20;
            }
            i13 = 128 & i6;
            if (i13 != 0) {
                i7 |= 12582912;
            } else if ((i5 & 12582912) == 0) {
                if (rVar2.d(i4)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i7 |= i14;
            }
            if (((i7 | 100663296) & 38347923) == 38347922) {
                iVar2 = null;
                if (i21 != 0) {
                    cVar3 = null;
                } else {
                    cVar3 = cVar2;
                }
                if (i8 != 0) {
                    i15 = 1;
                } else {
                    i15 = i9;
                }
                if (i11 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i13 != 0) {
                    i16 = 1;
                } else {
                    i16 = i4;
                }
                if (i16 > 0) {
                }
                throw new IllegalArgumentException(("both minLines " + i16 + " and maxLines " + i3 + " must be greater than zero").toString());
            }
            iVar2 = null;
            if (i21 != 0) {
                cVar3 = null;
            } else {
                cVar3 = cVar2;
            }
            if (i8 != 0) {
                i15 = 1;
            } else {
                i15 = i9;
            }
            if (i11 != 0) {
                z4 = true;
            } else {
                z4 = z3;
            }
            if (i13 != 0) {
                i16 = 1;
            } else {
                i16 = i4;
            }
            if (i16 > 0) {
            }
            throw new IllegalArgumentException(("both minLines " + i16 + " and maxLines " + i3 + " must be greater than zero").toString());
            c0046x0S = rVar.s();
            if (c0046x0S != null) {
                c0046x0S.f578d = new a(str, oVar, f, cVar2, i19, z3, i3, i18, iVar2, i5, i6);
            }
        }
        i7 |= 196608;
        z3 = z2;
        if ((i5 & 1572864) == 0) {
            if (rVar2.d(i3)) {
                i20 = 1048576;
            } else {
                i20 = 524288;
            }
            i7 |= i20;
        }
        i13 = 128 & i6;
        if (i13 != 0) {
            i7 |= 12582912;
        } else if ((i5 & 12582912) == 0) {
            if (rVar2.d(i4)) {
                i14 = 8388608;
            } else {
                i14 = 4194304;
            }
            i7 |= i14;
        }
        if (((i7 | 100663296) & 38347923) == 38347922) {
            iVar2 = null;
            if (i21 != 0) {
                cVar3 = null;
            } else {
                cVar3 = cVar2;
            }
            if (i8 != 0) {
                i15 = 1;
            } else {
                i15 = i9;
            }
            if (i11 != 0) {
                z4 = true;
            } else {
                z4 = z3;
            }
            if (i13 != 0) {
                i16 = 1;
            } else {
                i16 = i4;
            }
            if (i16 > 0) {
            }
            throw new IllegalArgumentException(("both minLines " + i16 + " and maxLines " + i3 + " must be greater than zero").toString());
        }
        iVar2 = null;
        if (i21 != 0) {
            cVar3 = null;
        } else {
            cVar3 = cVar2;
        }
        if (i8 != 0) {
            i15 = 1;
        } else {
            i15 = i9;
        }
        if (i11 != 0) {
            z4 = true;
        } else {
            z4 = z3;
        }
        if (i13 != 0) {
            i16 = 1;
        } else {
            i16 = i4;
        }
        if (i16 > 0) {
        }
        throw new IllegalArgumentException(("both minLines " + i16 + " and maxLines " + i3 + " must be greater than zero").toString());
        c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new a(str, oVar, f, cVar2, i19, z3, i3, i18, iVar2, i5, i6);
        }
    }

    public static final void b(W w2, K.a aVar, r rVar, int i2) {
        int i3;
        rVar.R(605522716);
        if ((i2 & 6) == 0) {
            i3 = (rVar.h(w2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.h(aVar) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && rVar.y()) {
            rVar.L();
        } else {
            Object objH = rVar.H();
            C0005c0 c0005c0 = C0024m.f475a;
            if (objH == c0005c0) {
                objH = new p036o.o();
                rVar.Y(objH);
            }
            p036o.o oVar = (p036o.o) objH;
            Object objH2 = rVar.H();
            if (objH2 == c0005c0) {
                objH2 = new C0034r0(19, oVar);
                rVar.Y(objH2);
            }
            AbstractC0278w.c(oVar, (a) objH2, new C0012g(oVar, 23, w2), null, false, aVar, rVar, ((i3 << 12) & 458752) | 54);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new C0047y(i2, 6, w2, aVar);
        }
    }

    public static final int c(float f) {
        return Math.round((float) Math.ceil(f));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017  */
    /* JADX WARN: Code duplicated, block: B:23:0x0046  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final int d(String str, int i2) {
        V0.h hVarA;
        int spanEnd;
        Integer num = null;
        if (V0.h.f1798k != null) {
            hVarA = V0.h.a();
            if (hVarA.b() != 1) {
                hVarA = null;
            }
        } else {
            hVarA = null;
        }
        if (hVarA != null) {
            A0.o oVar = hVarA.f1803e.f1793b;
            oVar.getClass();
            if (i2 < 0 || i2 >= str.length()) {
                spanEnd = -1;
            } else if (str instanceof Spanned) {
                Spanned spanned = (Spanned) str;
                u[] uVarArr = (u[]) spanned.getSpans(i2, i2 + 1, u.class);
                if (uVarArr.length > 0) {
                    spanEnd = spanned.getSpanEnd(uVarArr[0]);
                } else {
                    spanEnd = ((V0.o) oVar.m(str, Math.max(0, i2 - 16), Math.min(str.length(), i2 + 16), Integer.MAX_VALUE, true, new V0.o(i2))).f;
                }
            } else {
                spanEnd = ((V0.o) oVar.m(str, Math.max(0, i2 - 16), Math.min(str.length(), i2 + 16), Integer.MAX_VALUE, true, new V0.o(i2))).f;
            }
            Integer numValueOf = Integer.valueOf(spanEnd);
            if (spanEnd != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.following(i2);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017  */
    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final int e(String str, int i2) {
        V0.h hVarA;
        int spanStart;
        Integer num = null;
        if (V0.h.f1798k != null) {
            hVarA = V0.h.a();
            if (hVarA.b() != 1) {
                hVarA = null;
            }
        } else {
            hVarA = null;
        }
        if (hVarA != null) {
            int iMax = Math.max(0, i2 - 1);
            A0.o oVar = hVarA.f1803e.f1793b;
            oVar.getClass();
            if (iMax < 0 || iMax >= str.length()) {
                spanStart = -1;
            } else if (str instanceof Spanned) {
                Spanned spanned = (Spanned) str;
                u[] uVarArr = (u[]) spanned.getSpans(iMax, iMax + 1, u.class);
                if (uVarArr.length > 0) {
                    spanStart = spanned.getSpanStart(uVarArr[0]);
                } else {
                    spanStart = ((V0.o) oVar.m(str, Math.max(0, iMax - 16), Math.min(str.length(), iMax + 16), Integer.MAX_VALUE, true, new V0.o(iMax))).f1815e;
                }
            } else {
                spanStart = ((V0.o) oVar.m(str, Math.max(0, iMax - 16), Math.min(str.length(), iMax + 16), Integer.MAX_VALUE, true, new V0.o(iMax))).f1815e;
            }
            Integer numValueOf = Integer.valueOf(spanStart);
            if (spanStart != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i2);
    }
}
