package androidx.compose.ui.viewinterop;

import C.AbstractC0026n;
import C.C0006d;
import C.C0024m;
import C.C0030p;
import C.C0046x0;
import C.InterfaceC0038t0;
import C.r;
import E0.j;
import H0.b;
import H0.m;
import H0.p;
import L.d;
import L.g;
import O.l;
import O.n;
import O.o;
import T.s;
import android.content.Context;
import android.view.View;
import androidx.compose.ui.focus.FocusTargetNode$FocusTargetElement;
import androidx.lifecycle.t;
import p005b1.f;
import p024j0.C0169d;
import p024j0.C0170e;
import p024j0.C0190z;
import p024j0.InterfaceC0171f;
import p024j0.O;
import p027k0.AbstractC0214l0;
import p027k0.X;
import v1.c;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    /* JADX WARN: Code duplicated, block: B:23:0x0038  */
    /* JADX WARN: Code duplicated, block: B:25:0x003e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0041  */
    /* JADX WARN: Code duplicated, block: B:34:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0057  */
    /* JADX WARN: Code duplicated, block: B:36:0x005b  */
    /* JADX WARN: Code duplicated, block: B:40:0x007c  */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    public static final void a(c cVar, o oVar, c cVar2, r rVar, int i2, int i3) {
        int i4;
        o oVar2;
        C0046x0 c0046x0S;
        int i5;
        rVar.R(-1783766393);
        if ((i2 & 6) == 0) {
            i4 = (rVar.h(cVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i6 = i3 & 2;
        if (i6 == 0) {
            if ((i2 & 48) == 0) {
                i4 |= rVar.f(oVar) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                if (rVar.h(cVar2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i4 |= i5;
            }
            if ((i4 & 147) == 146 || !rVar.y()) {
                if (i6 != 0) {
                    oVar2 = l.f1545a;
                } else {
                    oVar2 = oVar;
                }
                b(cVar, oVar2, null, b.f917i, cVar2, rVar, (i4 & 14) | 3072 | (i4 & 112) | ((i4 << 6) & 57344));
                oVar = oVar2;
            } else {
                rVar.L();
            }
            c0046x0S = rVar.s();
            if (c0046x0S != null) {
                c0046x0S.f578d = new m(cVar, oVar, cVar2, i2, i3);
            }
        }
        i4 |= 48;
        if ((i2 & 384) == 0) {
            if (rVar.h(cVar2)) {
                i5 = 256;
            } else {
                i5 = 128;
            }
            i4 |= i5;
        }
        if ((i4 & 147) == 146) {
            if (i6 != 0) {
                oVar2 = l.f1545a;
            } else {
                oVar2 = oVar;
            }
            b(cVar, oVar2, null, b.f917i, cVar2, rVar, (i4 & 14) | 3072 | (i4 & 112) | ((i4 << 6) & 57344));
            oVar = oVar2;
        } else {
            if (i6 != 0) {
                oVar2 = l.f1545a;
            } else {
                oVar2 = oVar;
            }
            b(cVar, oVar2, null, b.f917i, cVar2, rVar, (i4 & 14) | 3072 | (i4 & 112) | ((i4 << 6) & 57344));
            oVar = oVar2;
        }
        c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new m(cVar, oVar, cVar2, i2, i3);
        }
    }

    public static final void b(c cVar, o oVar, c cVar2, c cVar3, c cVar4, r rVar, int i2) {
        int i3;
        c cVar5;
        rVar.R(-180024211);
        if ((i2 & 6) == 0) {
            i3 = (rVar.h(cVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.f(oVar) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if ((i2 & 3072) == 0) {
            i4 |= rVar.h(cVar3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= rVar.h(cVar4) ? 16384 : 8192;
        }
        if ((i4 & 9363) == 9362 && rVar.y()) {
            rVar.L();
            cVar5 = cVar2;
        } else {
            int i5 = rVar.f507N;
            o oVarD = oVar.d(FocusGroupPropertiesElement.f2200a);
            FocusTargetNode$FocusTargetElement focusTargetNode$FocusTargetElement = new O() { // from class: androidx.compose.ui.focus.FocusTargetNode$FocusTargetElement
                @Override // p024j0.O
                public final n e() {
                    return new s();
                }

                public final boolean equals(Object obj) {
                    return obj == this;
                }

                @Override // p024j0.O
                public final /* bridge */ /* synthetic */ void f(n nVar) {
                }

                public final int hashCode() {
                    return 1739042953;
                }
            };
            o oVarD2 = O.a.d(rVar, oVarD.d(focusTargetNode$FocusTargetElement).d(FocusTargetPropertiesElement.f2201a).d(focusTargetNode$FocusTargetElement));
            E0.b bVar = (E0.b) rVar.k(AbstractC0214l0.f);
            j jVar = (j) rVar.k(AbstractC0214l0.f3546l);
            InterfaceC0038t0 interfaceC0038t0M = rVar.m();
            t tVar = (t) rVar.k(X0.b.f1940a);
            f fVar = (f) rVar.k(X.f3450e);
            rVar.Q(608726777);
            int i6 = i4 & 14;
            int i7 = rVar.f507N;
            Context context = (Context) rVar.k(X.f3447b);
            C0030p c0030pG = C0006d.G(rVar);
            d dVar = (d) rVar.k(g.f1360a);
            View view = (View) rVar.k(X.f);
            boolean zH = rVar.h(context) | ((((i6 & 14) ^ 6) > 4 && rVar.f(cVar)) || (i6 & 6) == 4) | rVar.h(c0030pG) | rVar.h(dVar) | rVar.d(i7) | rVar.h(view);
            Object objH = rVar.H();
            if (zH || objH == C0024m.f475a) {
                Object pVar = new p(context, cVar, c0030pG, dVar, i7, view);
                rVar.Y(pVar);
                objH = pVar;
            }
            v1.a aVar = (v1.a) objH;
            rVar.M(125, null, 1, null);
            rVar.f523q = true;
            if (rVar.f506M) {
                rVar.l(aVar);
            } else {
                rVar.b0();
            }
            InterfaceC0171f.f3196c.getClass();
            C0006d.L(rVar, interfaceC0038t0M, C0170e.f3194d);
            C0006d.L(rVar, oVarD2, H0.n.f965h);
            C0006d.L(rVar, bVar, H0.n.f966i);
            C0006d.L(rVar, tVar, H0.n.f967j);
            C0006d.L(rVar, fVar, H0.n.f968k);
            C0006d.L(rVar, jVar, H0.n.f969l);
            C0169d c0169d = C0170e.f;
            if (rVar.f506M || !i.a(rVar.H(), Integer.valueOf(i5))) {
                AbstractC0026n.k(i5, rVar, i5, c0169d);
            }
            C0006d.L(rVar, cVar4, H0.n.f);
            C0006d.L(rVar, cVar3, H0.n.f964g);
            rVar.q(true);
            rVar.q(false);
            cVar5 = null;
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new H0.o(cVar, oVar, cVar5, cVar3, cVar4, i2);
        }
    }

    public static final H0.t c(C0190z c0190z) {
        H0.t tVar = c0190z.f3258m;
        if (tVar != null) {
            return tVar;
        }
        p000a.a.U("Required value was null.");
        throw null;
    }
}
