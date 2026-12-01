package I0;

import C.AbstractC0026n;
import C.C0005c0;
import C.C0006d;
import C.C0012g;
import C.C0024m;
import C.C0030p;
import C.C0046x0;
import C.D;
import C.InterfaceC0017i0;
import C.InterfaceC0038t0;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.util.UUID;
import p024j0.C0169d;
import p024j0.C0170e;
import p024j0.InterfaceC0171f;
import p027k0.AbstractC0214l0;
import p027k0.X;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final D f1074a = new D(C0005c0.f448i, C0079a.f);

    /* JADX WARN: Code duplicated, block: B:101:0x023a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0248  */
    /* JADX WARN: Code duplicated, block: B:107:0x025b  */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:48:0x0102  */
    /* JADX WARN: Code duplicated, block: B:51:0x0115  */
    /* JADX WARN: Code duplicated, block: B:52:0x0117  */
    /* JADX WARN: Code duplicated, block: B:55:0x0120  */
    /* JADX WARN: Code duplicated, block: B:56:0x0122  */
    /* JADX WARN: Code duplicated, block: B:59:0x0139  */
    /* JADX WARN: Code duplicated, block: B:62:0x013e  */
    /* JADX WARN: Code duplicated, block: B:66:0x015f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0161  */
    /* JADX WARN: Code duplicated, block: B:70:0x0168  */
    /* JADX WARN: Code duplicated, block: B:71:0x016a  */
    /* JADX WARN: Code duplicated, block: B:74:0x017d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:75:0x017f  */
    /* JADX WARN: Code duplicated, block: B:78:0x019f  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:82:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:86:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:89:0x01df A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:90:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ff A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:94:0x0201  */
    /* JADX WARN: Code duplicated, block: B:97:0x0223  */
    /* JADX WARN: Code duplicated, block: B:98:0x0227  */
    public static final void a(z zVar, v1.a aVar, A a2, K.a aVar2, C.r rVar, int i2, int i3) {
        int i4;
        v1.a aVar3;
        int i5;
        v1.a aVar4;
        View view;
        E0.b bVar;
        String str;
        E0.j jVar;
        C0030p c0030pG;
        InterfaceC0017i0 interfaceC0017i0H;
        boolean z2;
        UUID uuid;
        Object objH;
        C0005c0 c0005c0;
        boolean z3;
        x xVar;
        int i6;
        boolean z4;
        int i7;
        boolean z5;
        boolean zF;
        Object objH2;
        Object obj;
        boolean z6;
        boolean z7;
        boolean zF2;
        Object objH3;
        boolean z8;
        Object objH4;
        boolean zH;
        Object objH5;
        boolean zH2;
        Object objH6;
        boolean zH3;
        Object objH7;
        int i8;
        v1.a aVar5;
        C0169d c0169d;
        C0046x0 c0046x0S;
        int i9;
        int i10;
        rVar.R(-830247068);
        if ((i2 & 6) == 0) {
            i4 = (rVar.f(zVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i11 = i3 & 2;
        if (i11 == 0) {
            if ((i2 & 48) == 0) {
                aVar3 = aVar;
                i4 |= rVar.h(aVar3) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                if (rVar.f(a2)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i4 |= i10;
            }
            if ((i2 & 3072) == 0) {
                if (rVar.h(aVar2)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i4 |= i9;
            }
            i5 = i4;
            if ((i5 & 1171) == 1170 || !rVar.y()) {
                if (i11 != 0) {
                    aVar4 = null;
                } else {
                    aVar4 = aVar3;
                }
                view = (View) rVar.k(X.f);
                bVar = (E0.b) rVar.k(AbstractC0214l0.f);
                str = (String) rVar.k(f1074a);
                jVar = (E0.j) rVar.k(AbstractC0214l0.f3546l);
                c0030pG = C0006d.G(rVar);
                interfaceC0017i0H = C0006d.H(aVar2, rVar);
                z2 = false;
                uuid = (UUID) p004b0.c.N(new Object[0], null, C0079a.f1041g, rVar, 3072, 6);
                objH = rVar.H();
                c0005c0 = C0024m.f475a;
                if (objH == c0005c0) {
                    z3 = true;
                    x xVar2 = new x(aVar4, a2, str, view, bVar, zVar, uuid);
                    xVar2.h(c0030pG, new K.a(1302892335, new k(xVar2, 0, interfaceC0017i0H), true));
                    rVar.Y(xVar2);
                    objH = xVar2;
                } else {
                    z3 = true;
                }
                xVar = (x) objH;
                boolean zH4 = rVar.h(xVar);
                i6 = i5 & 112;
                if (i6 == 32) {
                    z4 = z3;
                } else {
                    z4 = false;
                }
                boolean z9 = zH4 | z4;
                i7 = i5 & 896;
                if (i7 == 256) {
                    z5 = z3;
                } else {
                    z5 = false;
                }
                zF = z9 | z5 | rVar.f(str) | rVar.f(jVar);
                objH2 = rVar.H();
                if (zF) {
                    obj = c0005c0;
                } else {
                    obj = c0005c0;
                    if (objH2 == obj) {
                    }
                    C0006d.c(xVar, (v1.c) objH2, rVar);
                    boolean zH5 = rVar.h(xVar);
                    if (i6 == 32) {
                        z6 = z3;
                    } else {
                        z6 = false;
                    }
                    boolean z10 = z6 | zH5;
                    if (i7 == 256) {
                        z7 = z3;
                    } else {
                        z7 = false;
                    }
                    zF2 = z10 | z7 | rVar.f(str) | rVar.f(jVar);
                    objH3 = rVar.H();
                    if (zF2 || objH3 == obj) {
                        objH3 = new d(xVar, aVar4, a2, str, jVar);
                        rVar.Y(objH3);
                    }
                    C0006d.e((v1.a) objH3, rVar);
                    boolean zH6 = rVar.h(xVar);
                    if ((i5 & 14) == 4) {
                        z2 = z3;
                    }
                    z8 = zH6 | z2;
                    objH4 = rVar.H();
                    if (z8 || objH4 == obj) {
                        objH4 = new C0012g(xVar, 6, zVar);
                        rVar.Y(objH4);
                    }
                    C0006d.c(zVar, (v1.c) objH4, rVar);
                    zH = rVar.h(xVar);
                    objH5 = rVar.H();
                    if (zH || objH5 == obj) {
                        objH5 = new g(xVar, null);
                        rVar.Y(objH5);
                    }
                    C0006d.d(rVar, xVar, (v1.e) objH5);
                    O.l lVar = O.l.f1545a;
                    zH2 = rVar.h(xVar);
                    objH6 = rVar.H();
                    if (zH2 || objH6 == obj) {
                        objH6 = new h(xVar, 0);
                        rVar.Y(objH6);
                    }
                    O.o oVarA = androidx.compose.ui.layout.a.a(lVar, (v1.c) objH6);
                    zH3 = rVar.h(xVar) | rVar.f(jVar);
                    objH7 = rVar.H();
                    if (zH3 || objH7 == obj) {
                        objH7 = new i(xVar, jVar);
                        rVar.Y(objH7);
                    }
                    p018h0.n nVar = (p018h0.n) objH7;
                    i8 = rVar.f507N;
                    InterfaceC0038t0 interfaceC0038t0M = rVar.m();
                    O.o oVarD = O.a.d(rVar, oVarA);
                    InterfaceC0171f.f3196c.getClass();
                    aVar5 = C0170e.f3192b;
                    rVar.S();
                    if (rVar.f506M) {
                        rVar.l(aVar5);
                    } else {
                        rVar.b0();
                    }
                    C0006d.L(rVar, nVar, C0170e.f3195e);
                    C0006d.L(rVar, interfaceC0038t0M, C0170e.f3194d);
                    c0169d = C0170e.f;
                    if (rVar.f506M || !w1.i.a(rVar.H(), Integer.valueOf(i8))) {
                        AbstractC0026n.k(i8, rVar, i8, c0169d);
                    }
                    C0006d.L(rVar, oVarD, C0170e.f3193c);
                    rVar.q(z3);
                    aVar3 = aVar4;
                }
                objH2 = new c(xVar, aVar4, a2, str, jVar);
                rVar.Y(objH2);
                C0006d.c(xVar, (v1.c) objH2, rVar);
                boolean zH7 = rVar.h(xVar);
                if (i6 == 32) {
                    z6 = z3;
                } else {
                    z6 = false;
                }
                boolean z11 = z6 | zH7;
                if (i7 == 256) {
                    z7 = z3;
                } else {
                    z7 = false;
                }
                zF2 = z11 | z7 | rVar.f(str) | rVar.f(jVar);
                objH3 = rVar.H();
                if (zF2) {
                    objH3 = new d(xVar, aVar4, a2, str, jVar);
                    rVar.Y(objH3);
                } else {
                    objH3 = new d(xVar, aVar4, a2, str, jVar);
                    rVar.Y(objH3);
                }
                C0006d.e((v1.a) objH3, rVar);
                boolean zH8 = rVar.h(xVar);
                if ((i5 & 14) == 4) {
                    z2 = z3;
                }
                z8 = zH8 | z2;
                objH4 = rVar.H();
                if (z8) {
                    objH4 = new C0012g(xVar, 6, zVar);
                    rVar.Y(objH4);
                } else {
                    objH4 = new C0012g(xVar, 6, zVar);
                    rVar.Y(objH4);
                }
                C0006d.c(zVar, (v1.c) objH4, rVar);
                zH = rVar.h(xVar);
                objH5 = rVar.H();
                if (zH) {
                    objH5 = new g(xVar, null);
                    rVar.Y(objH5);
                } else {
                    objH5 = new g(xVar, null);
                    rVar.Y(objH5);
                }
                C0006d.d(rVar, xVar, (v1.e) objH5);
                O.l lVar2 = O.l.f1545a;
                zH2 = rVar.h(xVar);
                objH6 = rVar.H();
                if (zH2) {
                    objH6 = new h(xVar, 0);
                    rVar.Y(objH6);
                } else {
                    objH6 = new h(xVar, 0);
                    rVar.Y(objH6);
                }
                O.o oVarA2 = androidx.compose.ui.layout.a.a(lVar2, (v1.c) objH6);
                zH3 = rVar.h(xVar) | rVar.f(jVar);
                objH7 = rVar.H();
                if (zH3) {
                    objH7 = new i(xVar, jVar);
                    rVar.Y(objH7);
                } else {
                    objH7 = new i(xVar, jVar);
                    rVar.Y(objH7);
                }
                p018h0.n nVar2 = (p018h0.n) objH7;
                i8 = rVar.f507N;
                InterfaceC0038t0 interfaceC0038t0M2 = rVar.m();
                O.o oVarD2 = O.a.d(rVar, oVarA2);
                InterfaceC0171f.f3196c.getClass();
                aVar5 = C0170e.f3192b;
                rVar.S();
                if (rVar.f506M) {
                    rVar.l(aVar5);
                } else {
                    rVar.b0();
                }
                C0006d.L(rVar, nVar2, C0170e.f3195e);
                C0006d.L(rVar, interfaceC0038t0M2, C0170e.f3194d);
                c0169d = C0170e.f;
                if (rVar.f506M) {
                    AbstractC0026n.k(i8, rVar, i8, c0169d);
                } else {
                    AbstractC0026n.k(i8, rVar, i8, c0169d);
                }
                C0006d.L(rVar, oVarD2, C0170e.f3193c);
                rVar.q(z3);
                aVar3 = aVar4;
            } else {
                rVar.L();
            }
            c0046x0S = rVar.s();
            if (c0046x0S != null) {
                c0046x0S.f578d = new j(zVar, aVar3, a2, aVar2, i2, i3);
            }
        }
        i4 |= 48;
        aVar3 = aVar;
        if ((i2 & 384) == 0) {
            if (rVar.f(a2)) {
                i10 = 256;
            } else {
                i10 = 128;
            }
            i4 |= i10;
        }
        if ((i2 & 3072) == 0) {
            if (rVar.h(aVar2)) {
                i9 = 2048;
            } else {
                i9 = 1024;
            }
            i4 |= i9;
        }
        i5 = i4;
        if ((i5 & 1171) == 1170) {
            if (i11 != 0) {
                aVar4 = null;
            } else {
                aVar4 = aVar3;
            }
            view = (View) rVar.k(X.f);
            bVar = (E0.b) rVar.k(AbstractC0214l0.f);
            str = (String) rVar.k(f1074a);
            jVar = (E0.j) rVar.k(AbstractC0214l0.f3546l);
            c0030pG = C0006d.G(rVar);
            interfaceC0017i0H = C0006d.H(aVar2, rVar);
            z2 = false;
            uuid = (UUID) p004b0.c.N(new Object[0], null, C0079a.f1041g, rVar, 3072, 6);
            objH = rVar.H();
            c0005c0 = C0024m.f475a;
            if (objH == c0005c0) {
                z3 = true;
                x xVar3 = new x(aVar4, a2, str, view, bVar, zVar, uuid);
                xVar3.h(c0030pG, new K.a(1302892335, new k(xVar3, 0, interfaceC0017i0H), true));
                rVar.Y(xVar3);
                objH = xVar3;
            } else {
                z3 = true;
            }
            xVar = (x) objH;
            boolean zH9 = rVar.h(xVar);
            i6 = i5 & 112;
            if (i6 == 32) {
                z4 = z3;
            } else {
                z4 = false;
            }
            boolean z12 = zH9 | z4;
            i7 = i5 & 896;
            if (i7 == 256) {
                z5 = z3;
            } else {
                z5 = false;
            }
            zF = z12 | z5 | rVar.f(str) | rVar.f(jVar);
            objH2 = rVar.H();
            if (zF) {
                obj = c0005c0;
                if (objH2 == obj) {
                }
                C0006d.c(xVar, (v1.c) objH2, rVar);
                boolean zH10 = rVar.h(xVar);
                if (i6 == 32) {
                    z6 = z3;
                } else {
                    z6 = false;
                }
                boolean z13 = z6 | zH10;
                if (i7 == 256) {
                    z7 = z3;
                } else {
                    z7 = false;
                }
                zF2 = z13 | z7 | rVar.f(str) | rVar.f(jVar);
                objH3 = rVar.H();
                if (zF2) {
                    objH3 = new d(xVar, aVar4, a2, str, jVar);
                    rVar.Y(objH3);
                } else {
                    objH3 = new d(xVar, aVar4, a2, str, jVar);
                    rVar.Y(objH3);
                }
                C0006d.e((v1.a) objH3, rVar);
                boolean zH11 = rVar.h(xVar);
                if ((i5 & 14) == 4) {
                    z2 = z3;
                }
                z8 = zH11 | z2;
                objH4 = rVar.H();
                if (z8) {
                    objH4 = new C0012g(xVar, 6, zVar);
                    rVar.Y(objH4);
                } else {
                    objH4 = new C0012g(xVar, 6, zVar);
                    rVar.Y(objH4);
                }
                C0006d.c(zVar, (v1.c) objH4, rVar);
                zH = rVar.h(xVar);
                objH5 = rVar.H();
                if (zH) {
                    objH5 = new g(xVar, null);
                    rVar.Y(objH5);
                } else {
                    objH5 = new g(xVar, null);
                    rVar.Y(objH5);
                }
                C0006d.d(rVar, xVar, (v1.e) objH5);
                O.l lVar3 = O.l.f1545a;
                zH2 = rVar.h(xVar);
                objH6 = rVar.H();
                if (zH2) {
                    objH6 = new h(xVar, 0);
                    rVar.Y(objH6);
                } else {
                    objH6 = new h(xVar, 0);
                    rVar.Y(objH6);
                }
                O.o oVarA3 = androidx.compose.ui.layout.a.a(lVar3, (v1.c) objH6);
                zH3 = rVar.h(xVar) | rVar.f(jVar);
                objH7 = rVar.H();
                if (zH3) {
                    objH7 = new i(xVar, jVar);
                    rVar.Y(objH7);
                } else {
                    objH7 = new i(xVar, jVar);
                    rVar.Y(objH7);
                }
                p018h0.n nVar3 = (p018h0.n) objH7;
                i8 = rVar.f507N;
                InterfaceC0038t0 interfaceC0038t0M3 = rVar.m();
                O.o oVarD3 = O.a.d(rVar, oVarA3);
                InterfaceC0171f.f3196c.getClass();
                aVar5 = C0170e.f3192b;
                rVar.S();
                if (rVar.f506M) {
                    rVar.l(aVar5);
                } else {
                    rVar.b0();
                }
                C0006d.L(rVar, nVar3, C0170e.f3195e);
                C0006d.L(rVar, interfaceC0038t0M3, C0170e.f3194d);
                c0169d = C0170e.f;
                if (rVar.f506M) {
                    AbstractC0026n.k(i8, rVar, i8, c0169d);
                } else {
                    AbstractC0026n.k(i8, rVar, i8, c0169d);
                }
                C0006d.L(rVar, oVarD3, C0170e.f3193c);
                rVar.q(z3);
                aVar3 = aVar4;
            } else {
                obj = c0005c0;
            }
            objH2 = new c(xVar, aVar4, a2, str, jVar);
            rVar.Y(objH2);
            C0006d.c(xVar, (v1.c) objH2, rVar);
            boolean zH12 = rVar.h(xVar);
            if (i6 == 32) {
                z6 = z3;
            } else {
                z6 = false;
            }
            boolean z14 = z6 | zH12;
            if (i7 == 256) {
                z7 = z3;
            } else {
                z7 = false;
            }
            zF2 = z14 | z7 | rVar.f(str) | rVar.f(jVar);
            objH3 = rVar.H();
            if (zF2) {
                objH3 = new d(xVar, aVar4, a2, str, jVar);
                rVar.Y(objH3);
            } else {
                objH3 = new d(xVar, aVar4, a2, str, jVar);
                rVar.Y(objH3);
            }
            C0006d.e((v1.a) objH3, rVar);
            boolean zH13 = rVar.h(xVar);
            if ((i5 & 14) == 4) {
                z2 = z3;
            }
            z8 = zH13 | z2;
            objH4 = rVar.H();
            if (z8) {
                objH4 = new C0012g(xVar, 6, zVar);
                rVar.Y(objH4);
            } else {
                objH4 = new C0012g(xVar, 6, zVar);
                rVar.Y(objH4);
            }
            C0006d.c(zVar, (v1.c) objH4, rVar);
            zH = rVar.h(xVar);
            objH5 = rVar.H();
            if (zH) {
                objH5 = new g(xVar, null);
                rVar.Y(objH5);
            } else {
                objH5 = new g(xVar, null);
                rVar.Y(objH5);
            }
            C0006d.d(rVar, xVar, (v1.e) objH5);
            O.l lVar4 = O.l.f1545a;
            zH2 = rVar.h(xVar);
            objH6 = rVar.H();
            if (zH2) {
                objH6 = new h(xVar, 0);
                rVar.Y(objH6);
            } else {
                objH6 = new h(xVar, 0);
                rVar.Y(objH6);
            }
            O.o oVarA4 = androidx.compose.ui.layout.a.a(lVar4, (v1.c) objH6);
            zH3 = rVar.h(xVar) | rVar.f(jVar);
            objH7 = rVar.H();
            if (zH3) {
                objH7 = new i(xVar, jVar);
                rVar.Y(objH7);
            } else {
                objH7 = new i(xVar, jVar);
                rVar.Y(objH7);
            }
            p018h0.n nVar4 = (p018h0.n) objH7;
            i8 = rVar.f507N;
            InterfaceC0038t0 interfaceC0038t0M4 = rVar.m();
            O.o oVarD4 = O.a.d(rVar, oVarA4);
            InterfaceC0171f.f3196c.getClass();
            aVar5 = C0170e.f3192b;
            rVar.S();
            if (rVar.f506M) {
                rVar.l(aVar5);
            } else {
                rVar.b0();
            }
            C0006d.L(rVar, nVar4, C0170e.f3195e);
            C0006d.L(rVar, interfaceC0038t0M4, C0170e.f3194d);
            c0169d = C0170e.f;
            if (rVar.f506M) {
                AbstractC0026n.k(i8, rVar, i8, c0169d);
            } else {
                AbstractC0026n.k(i8, rVar, i8, c0169d);
            }
            C0006d.L(rVar, oVarD4, C0170e.f3193c);
            rVar.q(z3);
            aVar3 = aVar4;
        } else {
            if (i11 != 0) {
                aVar4 = null;
            } else {
                aVar4 = aVar3;
            }
            view = (View) rVar.k(X.f);
            bVar = (E0.b) rVar.k(AbstractC0214l0.f);
            str = (String) rVar.k(f1074a);
            jVar = (E0.j) rVar.k(AbstractC0214l0.f3546l);
            c0030pG = C0006d.G(rVar);
            interfaceC0017i0H = C0006d.H(aVar2, rVar);
            z2 = false;
            uuid = (UUID) p004b0.c.N(new Object[0], null, C0079a.f1041g, rVar, 3072, 6);
            objH = rVar.H();
            c0005c0 = C0024m.f475a;
            if (objH == c0005c0) {
                z3 = true;
                x xVar4 = new x(aVar4, a2, str, view, bVar, zVar, uuid);
                xVar4.h(c0030pG, new K.a(1302892335, new k(xVar4, 0, interfaceC0017i0H), true));
                rVar.Y(xVar4);
                objH = xVar4;
            } else {
                z3 = true;
            }
            xVar = (x) objH;
            boolean zH14 = rVar.h(xVar);
            i6 = i5 & 112;
            if (i6 == 32) {
                z4 = z3;
            } else {
                z4 = false;
            }
            boolean z15 = zH14 | z4;
            i7 = i5 & 896;
            if (i7 == 256) {
                z5 = z3;
            } else {
                z5 = false;
            }
            zF = z15 | z5 | rVar.f(str) | rVar.f(jVar);
            objH2 = rVar.H();
            if (zF) {
                obj = c0005c0;
                if (objH2 == obj) {
                }
                C0006d.c(xVar, (v1.c) objH2, rVar);
                boolean zH15 = rVar.h(xVar);
                if (i6 == 32) {
                    z6 = z3;
                } else {
                    z6 = false;
                }
                boolean z16 = z6 | zH15;
                if (i7 == 256) {
                    z7 = z3;
                } else {
                    z7 = false;
                }
                zF2 = z16 | z7 | rVar.f(str) | rVar.f(jVar);
                objH3 = rVar.H();
                if (zF2) {
                    objH3 = new d(xVar, aVar4, a2, str, jVar);
                    rVar.Y(objH3);
                } else {
                    objH3 = new d(xVar, aVar4, a2, str, jVar);
                    rVar.Y(objH3);
                }
                C0006d.e((v1.a) objH3, rVar);
                boolean zH16 = rVar.h(xVar);
                if ((i5 & 14) == 4) {
                    z2 = z3;
                }
                z8 = zH16 | z2;
                objH4 = rVar.H();
                if (z8) {
                    objH4 = new C0012g(xVar, 6, zVar);
                    rVar.Y(objH4);
                } else {
                    objH4 = new C0012g(xVar, 6, zVar);
                    rVar.Y(objH4);
                }
                C0006d.c(zVar, (v1.c) objH4, rVar);
                zH = rVar.h(xVar);
                objH5 = rVar.H();
                if (zH) {
                    objH5 = new g(xVar, null);
                    rVar.Y(objH5);
                } else {
                    objH5 = new g(xVar, null);
                    rVar.Y(objH5);
                }
                C0006d.d(rVar, xVar, (v1.e) objH5);
                O.l lVar5 = O.l.f1545a;
                zH2 = rVar.h(xVar);
                objH6 = rVar.H();
                if (zH2) {
                    objH6 = new h(xVar, 0);
                    rVar.Y(objH6);
                } else {
                    objH6 = new h(xVar, 0);
                    rVar.Y(objH6);
                }
                O.o oVarA5 = androidx.compose.ui.layout.a.a(lVar5, (v1.c) objH6);
                zH3 = rVar.h(xVar) | rVar.f(jVar);
                objH7 = rVar.H();
                if (zH3) {
                    objH7 = new i(xVar, jVar);
                    rVar.Y(objH7);
                } else {
                    objH7 = new i(xVar, jVar);
                    rVar.Y(objH7);
                }
                p018h0.n nVar5 = (p018h0.n) objH7;
                i8 = rVar.f507N;
                InterfaceC0038t0 interfaceC0038t0M5 = rVar.m();
                O.o oVarD5 = O.a.d(rVar, oVarA5);
                InterfaceC0171f.f3196c.getClass();
                aVar5 = C0170e.f3192b;
                rVar.S();
                if (rVar.f506M) {
                    rVar.l(aVar5);
                } else {
                    rVar.b0();
                }
                C0006d.L(rVar, nVar5, C0170e.f3195e);
                C0006d.L(rVar, interfaceC0038t0M5, C0170e.f3194d);
                c0169d = C0170e.f;
                if (rVar.f506M) {
                    AbstractC0026n.k(i8, rVar, i8, c0169d);
                } else {
                    AbstractC0026n.k(i8, rVar, i8, c0169d);
                }
                C0006d.L(rVar, oVarD5, C0170e.f3193c);
                rVar.q(z3);
                aVar3 = aVar4;
            } else {
                obj = c0005c0;
            }
            objH2 = new c(xVar, aVar4, a2, str, jVar);
            rVar.Y(objH2);
            C0006d.c(xVar, (v1.c) objH2, rVar);
            boolean zH17 = rVar.h(xVar);
            if (i6 == 32) {
                z6 = z3;
            } else {
                z6 = false;
            }
            boolean z17 = z6 | zH17;
            if (i7 == 256) {
                z7 = z3;
            } else {
                z7 = false;
            }
            zF2 = z17 | z7 | rVar.f(str) | rVar.f(jVar);
            objH3 = rVar.H();
            if (zF2) {
                objH3 = new d(xVar, aVar4, a2, str, jVar);
                rVar.Y(objH3);
            } else {
                objH3 = new d(xVar, aVar4, a2, str, jVar);
                rVar.Y(objH3);
            }
            C0006d.e((v1.a) objH3, rVar);
            boolean zH18 = rVar.h(xVar);
            if ((i5 & 14) == 4) {
                z2 = z3;
            }
            z8 = zH18 | z2;
            objH4 = rVar.H();
            if (z8) {
                objH4 = new C0012g(xVar, 6, zVar);
                rVar.Y(objH4);
            } else {
                objH4 = new C0012g(xVar, 6, zVar);
                rVar.Y(objH4);
            }
            C0006d.c(zVar, (v1.c) objH4, rVar);
            zH = rVar.h(xVar);
            objH5 = rVar.H();
            if (zH) {
                objH5 = new g(xVar, null);
                rVar.Y(objH5);
            } else {
                objH5 = new g(xVar, null);
                rVar.Y(objH5);
            }
            C0006d.d(rVar, xVar, (v1.e) objH5);
            O.l lVar6 = O.l.f1545a;
            zH2 = rVar.h(xVar);
            objH6 = rVar.H();
            if (zH2) {
                objH6 = new h(xVar, 0);
                rVar.Y(objH6);
            } else {
                objH6 = new h(xVar, 0);
                rVar.Y(objH6);
            }
            O.o oVarA6 = androidx.compose.ui.layout.a.a(lVar6, (v1.c) objH6);
            zH3 = rVar.h(xVar) | rVar.f(jVar);
            objH7 = rVar.H();
            if (zH3) {
                objH7 = new i(xVar, jVar);
                rVar.Y(objH7);
            } else {
                objH7 = new i(xVar, jVar);
                rVar.Y(objH7);
            }
            p018h0.n nVar6 = (p018h0.n) objH7;
            i8 = rVar.f507N;
            InterfaceC0038t0 interfaceC0038t0M6 = rVar.m();
            O.o oVarD6 = O.a.d(rVar, oVarA6);
            InterfaceC0171f.f3196c.getClass();
            aVar5 = C0170e.f3192b;
            rVar.S();
            if (rVar.f506M) {
                rVar.l(aVar5);
            } else {
                rVar.b0();
            }
            C0006d.L(rVar, nVar6, C0170e.f3195e);
            C0006d.L(rVar, interfaceC0038t0M6, C0170e.f3194d);
            c0169d = C0170e.f;
            if (rVar.f506M) {
                AbstractC0026n.k(i8, rVar, i8, c0169d);
            } else {
                AbstractC0026n.k(i8, rVar, i8, c0169d);
            }
            C0006d.L(rVar, oVarD6, C0170e.f3193c);
            rVar.q(z3);
            aVar3 = aVar4;
        }
        c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new j(zVar, aVar3, a2, aVar2, i2, i3);
        }
    }

    public static final boolean b(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}
