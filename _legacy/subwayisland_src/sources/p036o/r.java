package p036o;

import C.AbstractC0026n;
import C.C0006d;
import C.C0012g;
import C.C0024m;
import C.C0046x0;
import C.InterfaceC0038t0;
import I0.A;
import K.a;
import O.l;
import O.o;
import V.AbstractC0106m;
import V.q;
import V.w;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.c;
import androidx.compose.ui.draw.ShadowGraphicsLayerElement;
import p018h0.n;
import p024j0.C0169d;
import p024j0.C0170e;
import p024j0.C0175j;
import p024j0.InterfaceC0171f;
import p027k0.C0212k0;
import p027k0.T;
import p027k0.X;
import p032m1.b;
import p042r.AbstractC0320i;
import p042r.C;
import p042r.C0312a;
import p042r.C0316e;
import p042r.D;
import p042r.m;
import p042r.s;
import p042r.t;
import p045s0.F;
import p048u.d;
import p048u.e;
import v1.f;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A f4154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f4155b;

    static {
        f4154a = new A((14 & 1) == 0, true, true, 1, true, true);
        long j2 = q.f1771c;
        long j3 = q.f1770b;
        f4155b = new c(j2, j3, j3, q.b(0.38f, j3), q.b(0.38f, j3));
    }

    public static final void a(c cVar, o oVar, a aVar, C.r rVar, int i2) {
        int i3;
        rVar.R(-921259293);
        if ((i2 & 6) == 0) {
            i3 = (rVar.f(cVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.f(oVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.h(aVar) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && rVar.y()) {
            rVar.L();
        } else {
            float f = k.f4134d;
            d dVarA = e.a(k.f4135e);
            float f2 = 0;
            boolean z2 = Float.compare(f, f2) > 0;
            long j2 = w.f1782a;
            o oVarL = b.l(androidx.compose.foundation.layout.b.d(androidx.compose.foundation.layout.b.g(androidx.compose.foundation.a.b((Float.compare(f, f2) > 0 || z2) ? oVar.d(new ShadowGraphicsLayerElement(dVarA, z2, j2, j2)) : oVar, cVar.f4111a, AbstractC0106m.f1767a)), 0.0f, k.f4138i, 1), b.k(rVar));
            int i4 = (i3 << 3) & 7168;
            s sVarA = p042r.q.a(AbstractC0320i.f4630b, rVar, 0);
            int i5 = rVar.f507N;
            InterfaceC0038t0 interfaceC0038t0M = rVar.m();
            o oVarD = O.a.d(rVar, oVarL);
            InterfaceC0171f.f3196c.getClass();
            C0175j c0175j = C0170e.f3192b;
            rVar.S();
            if (rVar.f506M) {
                rVar.l(c0175j);
            } else {
                rVar.b0();
            }
            C0006d.L(rVar, sVarA, C0170e.f3195e);
            C0006d.L(rVar, interfaceC0038t0M, C0170e.f3194d);
            C0169d c0169d = C0170e.f;
            if (rVar.f506M || !i.a(rVar.H(), Integer.valueOf(i5))) {
                AbstractC0026n.k(i5, rVar, i5, c0169d);
            }
            C0006d.L(rVar, oVarD, C0170e.f3193c);
            aVar.f(t.f4660a, rVar, Integer.valueOf(((i4 >> 6) & 112) | 6));
            rVar.q(true);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new C0212k0(cVar, oVar, aVar, i2, 1);
        }
    }

    public static final void b(String str, boolean z2, c cVar, o oVar, f fVar, v1.a aVar, C.r rVar, int i2) {
        int i3;
        boolean z3;
        rVar.R(791018367);
        if ((i2 & 6) == 0) {
            i3 = (rVar.f(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.g(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.f(cVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= rVar.f(oVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= rVar.h(fVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= rVar.h(aVar) ? 131072 : 65536;
        }
        if ((74899 & i3) == 74898 && rVar.y()) {
            rVar.L();
        } else {
            O.f fVar2 = k.f;
            C0312a c0312a = AbstractC0320i.f4629a;
            float f = k.f4137h;
            C0316e c0316e = new C0316e(f);
            boolean z4 = ((i3 & 112) == 32) | ((458752 & i3) == 131072);
            Object objH = rVar.H();
            if (z4 || objH == C0024m.f475a) {
                objH = new p(aVar, z2);
                rVar.Y(objH);
            }
            o oVarD = androidx.compose.foundation.layout.b.d(c.g(androidx.compose.foundation.a.d(oVar, z2, str, (v1.a) objH, 4).d(c.f2112a)), f, 0.0f, 2);
            D dA = C.a(c0316e, fVar2, rVar, 54);
            int i4 = rVar.f507N;
            InterfaceC0038t0 interfaceC0038t0M = rVar.m();
            o oVarD2 = O.a.d(rVar, oVarD);
            InterfaceC0171f.f3196c.getClass();
            C0175j c0175j = C0170e.f3192b;
            rVar.S();
            if (rVar.f506M) {
                rVar.l(c0175j);
            } else {
                rVar.b0();
            }
            C0169d c0169d = C0170e.f3195e;
            C0006d.L(rVar, dA, c0169d);
            C0169d c0169d2 = C0170e.f3194d;
            C0006d.L(rVar, interfaceC0038t0M, c0169d2);
            C0169d c0169d3 = C0170e.f;
            if (rVar.f506M || !i.a(rVar.H(), Integer.valueOf(i4))) {
                AbstractC0026n.k(i4, rVar, i4, c0169d3);
            }
            C0169d c0169d4 = C0170e.f3193c;
            C0006d.L(rVar, oVarD2, c0169d4);
            if (fVar == null) {
                rVar.Q(554568909);
                z3 = false;
            } else {
                rVar.Q(554568910);
                l lVar = l.f1545a;
                float f2 = k.f4139j;
                o oVarD3 = c.d(lVar, f2, 0.0f, f2, f2, 2);
                n nVarE = m.e(O.b.f1522d, false);
                int i5 = rVar.f507N;
                InterfaceC0038t0 interfaceC0038t0M2 = rVar.m();
                o oVarD4 = O.a.d(rVar, oVarD3);
                rVar.S();
                if (rVar.f506M) {
                    rVar.l(c0175j);
                } else {
                    rVar.b0();
                }
                C0006d.L(rVar, nVarE, c0169d);
                C0006d.L(rVar, interfaceC0038t0M2, c0169d2);
                if (rVar.f506M || !i.a(rVar.H(), Integer.valueOf(i5))) {
                    AbstractC0026n.k(i5, rVar, i5, c0169d3);
                }
                C0006d.L(rVar, oVarD4, c0169d4);
                z3 = false;
                fVar.f(new q(z2 ? cVar.f4113c : cVar.f4115e), rVar, 0);
                rVar.q(true);
            }
            rVar.q(z3);
            F f3 = new F(z2 ? cVar.f4112b : cVar.f4114d, k.f4140k, k.f4141l, k.f4143n, k.f4136g, k.f4142m, 16613240);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            p050v.i.a(str, new LayoutWeightElement(p004b0.c.p(1.0f, Float.MAX_VALUE), true), f3, null, 0, false, 1, 0, null, rVar, (i3 & 14) | 1572864, 440);
            rVar.q(true);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new b(str, z2, cVar, oVar, fVar, aVar, i2);
        }
    }

    public static final void c(h hVar, v1.a aVar, o oVar, C0012g c0012g, C.r rVar, int i2) {
        int i3;
        rVar.R(712057293);
        if ((i2 & 6) == 0) {
            i3 = (rVar.f(hVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.h(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.f(oVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= rVar.h(c0012g) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && rVar.y()) {
            rVar.L();
        } else {
            Context context = (Context) rVar.k(X.f3447b);
            boolean zF = rVar.f((Configuration) rVar.k(X.f3446a)) | rVar.f(context);
            Object objH = rVar.H();
            if (zF || objH == C0024m.f475a) {
                c cVar = f4155b;
                long jB = cVar.f4111a;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Widget.PopupMenu, new int[]{R.attr.colorBackground});
                int iZ = AbstractC0106m.z(jB);
                int color = typedArrayObtainStyledAttributes.getColor(0, iZ);
                typedArrayObtainStyledAttributes.recycle();
                if (color != iZ) {
                    jB = AbstractC0106m.b(color);
                }
                long j2 = jB;
                TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(R.style.TextAppearance.Widget.PopupMenu.Large, new int[]{R.attr.textColorPrimary});
                ColorStateList colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(0);
                typedArrayObtainStyledAttributes2.recycle();
                long jB2 = cVar.f4112b;
                int iZ2 = AbstractC0106m.z(jB2);
                Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{R.attr.state_enabled}, iZ2)) : null;
                if (numValueOf != null && numValueOf.intValue() != iZ2) {
                    jB2 = AbstractC0106m.b(numValueOf.intValue());
                }
                long j3 = jB2;
                long jB3 = cVar.f4114d;
                int iZ3 = AbstractC0106m.z(jB3);
                Integer numValueOf2 = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{-16842910}, iZ3)) : null;
                if (numValueOf2 != null && numValueOf2.intValue() != iZ3) {
                    jB3 = AbstractC0106m.b(numValueOf2.intValue());
                }
                long j4 = jB3;
                objH = new c(j2, j3, j3, j4, j4);
                rVar.Y(objH);
            }
            d(hVar, aVar, oVar, (c) objH, c0012g, rVar, (i3 & 1022) | ((i3 << 3) & 57344));
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new q(hVar, aVar, oVar, c0012g, i2, 0);
        }
    }

    public static final void d(h hVar, v1.a aVar, o oVar, c cVar, C0012g c0012g, C.r rVar, int i2) {
        int i3;
        rVar.R(1447189339);
        if ((i2 & 6) == 0) {
            i3 = (rVar.f(hVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.h(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.f(oVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= rVar.f(cVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= rVar.h(c0012g) ? 16384 : 8192;
        }
        if ((i3 & 9363) == 9362 && rVar.y()) {
            rVar.L();
        } else {
            I0.o.a(hVar, aVar, f4154a, K.f.b(795909757, new T(cVar, oVar, c0012g, 1), rVar), rVar, (i3 & 14) | 3456 | (i3 & 112), 0);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new H0.o(hVar, aVar, oVar, cVar, c0012g, i2);
        }
    }
}
