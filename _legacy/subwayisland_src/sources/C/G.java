package C;

import F1.C0059f;
import F1.C0068o;
import M.C0093f;
import V.AbstractC0096c;
import V.AbstractC0106m;
import V.C0095b;
import V.C0098e;
import V.C0101h;
import V.C0103j;
import V.C0104k;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.CancellationSignal;
import androidx.compose.ui.draw.ShadowGraphicsLayerElement;
import com.subwayisland.XposedInit;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p024j0.C0190z;
import p024j0.InterfaceC0166a;
import p027k0.AbstractC0225r0;
import p027k0.C0216m0;
import p027k0.C0227s0;
import p030m.C0250i;
import p033n.AbstractC0274s;
import p033n.C0272p;
import p033n.C0273q;
import p033n.C0275t;
import p033n.C0276u;
import p033n.C0277v;
import p033n.C0281z;

/* JADX INFO: loaded from: classes.dex */
public final class G extends w1.j implements v1.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f304e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G(int i2, Object obj) {
        super(1);
        this.f304e = i2;
        this.f = obj;
    }

    /* JADX WARN: Code duplicated, block: B:76:0x0210  */
    /* JADX WARN: Code duplicated, block: B:84:0x023f  */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v40, types: [v1.c, w1.j] */
    /* JADX WARN: Type inference failed for: r0v42, types: [v1.c, w1.j] */
    /* JADX WARN: Type inference failed for: r1v15, types: [h0.v, j0.a] */
    @Override // v1.c
    public final Object j(Object obj) {
        int i2;
        int i3;
        C0103j c0103j;
        V.o oVar;
        int i4 = 2;
        switch (this.f304e) {
            case 0:
                I.f330e.removeFrameCallback((H) this.f);
                return p025j1.l.f3281a;
            case 1:
                Throwable th = (Throwable) obj;
                CancellationException cancellationException = new CancellationException("Recomposer effect job completed");
                cancellationException.initCause(th);
                G0 g0 = (G0) this.f;
                synchronized (g0.f308b) {
                    try {
                        F1.V v2 = g0.f309c;
                        if (v2 != null) {
                            I1.G g2 = g0.f323r;
                            EnumC0048y0 enumC0048y0 = EnumC0048y0.f585e;
                            g2.getClass();
                            g2.h(null, enumC0048y0);
                            I1.G g3 = G0.f305v;
                            v2.a(cancellationException);
                            g0.f320o = null;
                            v2.l(new C0012g(g0, i4, th));
                        } else {
                            g0.f310d = cancellationException;
                            I1.G g4 = g0.f323r;
                            EnumC0048y0 enumC0048y1 = EnumC0048y0.f584d;
                            g4.getClass();
                            g4.h(null, enumC0048y1);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return p025j1.l.f3281a;
            case 2:
                ((C0045x) this.f).t(obj);
                return p025j1.l.f3281a;
            case 3:
                if (obj instanceof M.A) {
                    ((M.A) obj).f(4);
                }
                ((p023j.D) this.f).a(obj);
                return p025j1.l.f3281a;
            case 4:
                ((C0190z) this.f).M((E0.b) obj);
                return p025j1.l.f3281a;
            case 5:
                ?? r2 = this.f;
                int size = r2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ((v1.c) r2.get(i5)).j(obj);
                }
                return p025j1.l.f3281a;
            case 6:
                M.m mVar = (M.m) obj;
                synchronized (M.p.f1419b) {
                    i2 = M.p.f1421d;
                    M.p.f1421d = i2 + 1;
                }
                return new C0093f(i2, mVar, (v1.c) this.f);
            case 7:
                M.w wVar = (M.w) this.f;
                wVar.getClass();
                synchronized (wVar.f) {
                    M.v vVar = wVar.f1451h;
                    w1.i.b(vVar);
                    Object obj2 = vVar.f1435b;
                    w1.i.b(obj2);
                    int i6 = vVar.f1437d;
                    p023j.y yVar = vVar.f1436c;
                    if (yVar == null) {
                        yVar = new p023j.y();
                        vVar.f1436c = yVar;
                        vVar.f.i(obj2, yVar);
                    }
                    vVar.c(obj, i6, obj2, yVar);
                }
                return p025j1.l.f3281a;
            case XposedInit.$stable /* 8 */:
                ((N1.h) this.f).b();
                return p025j1.l.f3281a;
            case 9:
                V.F f = (V.F) obj;
                ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) this.f;
                shadowGraphicsLayerElement.getClass();
                f.e(f.f1716v.c() * p036o.k.f4134d);
                f.f(shadowGraphicsLayerElement.f2156a);
                boolean z2 = f.f1713s;
                boolean z3 = shadowGraphicsLayerElement.f2157b;
                if (z2 != z3) {
                    f.f1699d |= 16384;
                    f.f1713s = z3;
                }
                f.b(shadowGraphicsLayerElement.f2158c);
                f.g(shadowGraphicsLayerElement.f2159d);
                return p025j1.l.f3281a;
            case 10:
                V.F f2 = (V.F) obj;
                V.J j2 = (V.J) this.f;
                float f3 = j2.f1732q;
                if (f2.f1700e != f3) {
                    f2.f1699d |= 1;
                    f2.f1700e = f3;
                }
                float f4 = j2.f1733r;
                if (f2.f != f4) {
                    f2.f1699d = 2 | f2.f1699d;
                    f2.f = f4;
                }
                float f5 = j2.f1734s;
                if (f2.f1701g != f5) {
                    f2.f1699d = 4 | f2.f1699d;
                    f2.f1701g = f5;
                }
                float f6 = j2.f1735t;
                if (f2.f1702h != f6) {
                    f2.f1699d |= 8;
                    f2.f1702h = f6;
                }
                float f7 = j2.f1736u;
                if (f2.f1703i != f7) {
                    f2.f1699d |= 16;
                    f2.f1703i = f7;
                }
                f2.e(j2.f1737v);
                float f8 = j2.f1738w;
                if (f2.f1707m != f8) {
                    f2.f1699d |= 256;
                    f2.f1707m = f8;
                }
                float f9 = j2.f1739x;
                if (f2.f1708n != f9) {
                    f2.f1699d |= 512;
                    f2.f1708n = f9;
                }
                float f10 = j2.f1740y;
                if (f2.f1709o != f10) {
                    f2.f1699d |= 1024;
                    f2.f1709o = f10;
                }
                float f11 = j2.f1741z;
                if (f2.f1710p != f11) {
                    f2.f1699d |= 2048;
                    f2.f1710p = f11;
                }
                long j3 = j2.f1725A;
                long j4 = f2.f1711q;
                int i7 = V.M.f1745b;
                if (j4 != j3) {
                    f2.f1699d |= 4096;
                    f2.f1711q = j3;
                }
                f2.f(j2.f1726B);
                boolean z4 = j2.f1727C;
                if (f2.f1713s != z4) {
                    f2.f1699d |= 16384;
                    f2.f1713s = z4;
                }
                if (!w1.i.a(null, null)) {
                    f2.f1699d |= 131072;
                }
                f2.b(j2.f1728D);
                f2.g(j2.f1729E);
                int i8 = j2.f1730F;
                if (!AbstractC0106m.m(f2.f1714t, i8)) {
                    f2.f1699d |= 32768;
                    f2.f1714t = i8;
                }
                return p025j1.l.f3281a;
            case 11:
                X.d dVar = (X.d) obj;
                Y.c cVar = (Y.c) this.f;
                C0101h c0101h = cVar.f1957l;
                if (cVar.f1959n && cVar.f1967v && c0101h != null) {
                    ?? r3 = cVar.f1950d;
                    A0.o oVarX = dVar.x();
                    long jI = oVarX.i();
                    oVarX.f().i();
                    try {
                        ((A0.o) ((A0.i) oVarX.f40a).f33e).f().f(c0101h, 1);
                        r3.j(dVar);
                    } finally {
                        oVarX.f().a();
                        oVarX.r(jI);
                    }
                } else {
                    cVar.f1950d.j(dVar);
                }
                return p025j1.l.f3281a;
            case 12:
                Throwable th3 = (Throwable) obj;
                p010d0.B b2 = (p010d0.B) this.f;
                C0059f c0059f = b2.f;
                if (c0059f != null) {
                    c0059f.A(th3);
                }
                b2.f = null;
                return p025j1.l.f3281a;
            case 13:
                InterfaceC0166a interfaceC0166a = (InterfaceC0166a) obj;
                if (interfaceC0166a.w()) {
                    if (interfaceC0166a.b().f3023b) {
                        interfaceC0166a.u();
                    }
                    Iterator it = interfaceC0166a.b().f3027g.entrySet().iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        p024j0.A a2 = (p024j0.A) this.f;
                        if (zHasNext) {
                            Map.Entry entry = (Map.Entry) it.next();
                            p024j0.A.a(a2, (p018h0.f) entry.getKey(), ((Number) entry.getValue()).intValue(), interfaceC0166a.A());
                        } else {
                            p024j0.X x2 = interfaceC0166a.A().f3170q;
                            w1.i.b(x2);
                            while (!x2.equals(a2.f3022a.A())) {
                                for (p018h0.f fVar : a2.b(x2).keySet()) {
                                    p024j0.A.a(a2, fVar, a2.c(x2, fVar), x2);
                                }
                                x2 = x2.f3170q;
                                w1.i.b(x2);
                            }
                        }
                    }
                }
                return p025j1.l.f3281a;
            case 14:
                ((E.d) this.f).b((O.m) obj);
                return Boolean.TRUE;
            case 15:
                return new I0.b(1, (C0216m0) this.f);
            case 16:
                boolean zCompareAndSet = AbstractC0225r0.f3577b.compareAndSet(false, true);
                p025j1.l lVar = p025j1.l.f3281a;
                if (zCompareAndSet) {
                    ((H1.b) this.f).x(lVar);
                }
                return lVar;
            case 17:
                X.d dVar2 = (X.d) obj;
                V.o oVarF = dVar2.x().f();
                C0 c2 = ((C0227s0) this.f).f3581g;
                if (c2 != null) {
                    c2.g(oVarF, (Y.c) dVar2.x().f41b);
                }
                return p025j1.l.f3281a;
            case 18:
                return obj == ((p028k1.a) this.f) ? "(this Collection)" : String.valueOf(obj);
            case 19:
                Map.Entry entry2 = (Map.Entry) obj;
                w1.i.e(entry2, "it");
                p028k1.f fVar2 = (p028k1.f) this.f;
                fVar2.getClass();
                StringBuilder sb = new StringBuilder();
                Object key = entry2.getKey();
                sb.append(key == fVar2 ? "(this Map)" : String.valueOf(key));
                sb.append('=');
                Object value = entry2.getValue();
                sb.append(value != fVar2 ? String.valueOf(value) : "(this Map)");
                return sb.toString();
            case 20:
                C0250i c0250i = (C0250i) obj;
                Object value2 = c0250i.f3823e.getValue();
                I1.i iVar = p030m.M.f3784a;
                ((p027k0.T) this.f).g(value2, p030m.L.f3782i.j(c0250i.f));
                return p025j1.l.f3281a;
            case 21:
                S.c cVar2 = (S.c) obj;
                C0277v c0277v = (C0277v) this.f;
                if (cVar2.c() * c0277v.f4058t < 0.0f || U.f.c(cVar2.f1611d.a()) <= 0.0f) {
                    return cVar2.b(C0273q.f);
                }
                float f12 = 2;
                float fMin = Math.min(E0.e.a(c0277v.f4058t, 0.0f) ? 1.0f : (float) Math.ceil(cVar2.c() * c0277v.f4058t), (float) Math.ceil(U.f.c(cVar2.f1611d.a()) / f12));
                float f13 = fMin / f12;
                long jB = p000a.a.b(f13, f13);
                long jC = p000a.a.c(U.f.d(cVar2.f1611d.a()) - fMin, U.f.b(cVar2.f1611d.a()) - fMin);
                float f14 = f12 * fMin;
                boolean z5 = f14 > U.f.c(cVar2.f1611d.a());
                V.C cB = c0277v.f4060v.b(cVar2.f1611d.a(), cVar2.f1611d.getLayoutDirection(), cVar2);
                if (!(cB instanceof V.z)) {
                    if (!(cB instanceof V.B)) {
                        if (!(cB instanceof V.A)) {
                            throw new C0068o();
                        }
                        V.K k2 = c0277v.f4059u;
                        if (z5) {
                            jB = 0;
                        }
                        long j5 = jB;
                        if (z5) {
                            jC = cVar2.f1611d.a();
                        }
                        return cVar2.b(new p033n.r(k2, j5, jC, z5 ? X.f.f1934b : new X.g(fMin)));
                    }
                    V.K k3 = c0277v.f4059u;
                    U.e eVar = ((V.B) cB).f1697a;
                    if (p028k1.w.D(eVar)) {
                        return cVar2.b(new C0276u(z5, k3, eVar.f1691e, f13, fMin, jB, jC, new X.g(fMin)));
                    }
                    if (c0277v.f4057s == null) {
                        c0277v.f4057s = new C0272p();
                    }
                    C0272p c0272p = c0277v.f4057s;
                    w1.i.b(c0272p);
                    V.D dG = c0272p.f4040d;
                    if (dG == null) {
                        dG = AbstractC0106m.g();
                        c0272p.f4040d = dG;
                    }
                    C0101h c0101h2 = (C0101h) dG;
                    c0101h2.e();
                    V.D.b(c0101h2, eVar);
                    if (!z5) {
                        V.D dG2 = AbstractC0106m.g();
                        V.D.b(dG2, new U.e(fMin, fMin, eVar.b() - fMin, eVar.a() - fMin, AbstractC0274s.n(fMin, eVar.f1691e), AbstractC0274s.n(fMin, eVar.f), AbstractC0274s.n(fMin, eVar.f1692g), AbstractC0274s.n(fMin, eVar.f1693h)));
                        c0101h2.d(c0101h2, dG2, 0);
                    }
                    return cVar2.b(new C0012g(c0101h2, 15, k3));
                }
                V.K k4 = c0277v.f4059u;
                V.z zVar = (V.z) cB;
                if (z5) {
                    return cVar2.b(new C0012g(zVar, 14, k4));
                }
                if (k4 != null) {
                    long j6 = k4.f1742b;
                    c0103j = new C0103j(j6, 5, C0104k.f1765a.a(j6, 5));
                    i3 = 1;
                } else {
                    i3 = 0;
                    c0103j = null;
                }
                C0101h c0101h3 = zVar.f1787a;
                U.d dVarC = c0101h3.c();
                if (c0277v.f4057s == null) {
                    c0277v.f4057s = new C0272p();
                }
                C0272p c0272p2 = c0277v.f4057s;
                w1.i.b(c0272p2);
                V.D dG3 = c0272p2.f4040d;
                if (dG3 == null) {
                    dG3 = AbstractC0106m.g();
                    c0272p2.f4040d = dG3;
                }
                C0101h c0101h4 = (C0101h) dG3;
                c0101h4.e();
                V.D.a(dG3, dVarC);
                c0101h4.d(c0101h4, c0101h3, 0);
                w1.t tVar = new w1.t();
                long jB2 = p028k1.w.b((int) Math.ceil(dVarC.c()), (int) Math.ceil(dVarC.b()));
                C0272p c0272p3 = c0277v.f4057s;
                w1.i.b(c0272p3);
                C0098e c0098eE = c0272p3.f4037a;
                V.o oVar2 = c0272p3.f4038b;
                V.x xVar = c0098eE != null ? new V.x(c0098eE.a()) : null;
                if (!(xVar == null ? false : V.x.a(xVar.f1783a, 0))) {
                    V.x xVar2 = c0098eE != null ? new V.x(c0098eE.a()) : null;
                    i5 = xVar2 != null && i3 == xVar2.f1783a ? 1 : 0;
                }
                if (c0098eE == null || oVar2 == null) {
                    oVar = oVar2;
                    c0098eE = AbstractC0106m.e((int) (jB2 >> 32), (int) (jB2 & 4294967295L), i3);
                    c0272p3.f4037a = c0098eE;
                    Canvas canvas = AbstractC0096c.f1751a;
                    C0095b c0095b = new C0095b();
                    c0095b.f1748a = new Canvas(c0098eE.f1752a);
                    c0272p3.f4038b = c0095b;
                    oVar = c0095b;
                } else {
                    float fD = U.f.d(cVar2.f1611d.a());
                    Bitmap bitmap = c0098eE.f1752a;
                    if (fD > bitmap.getWidth() || U.f.b(cVar2.f1611d.a()) > bitmap.getHeight() || i5 == 0) {
                        oVar = oVar2;
                        c0098eE = AbstractC0106m.e((int) (jB2 >> 32), (int) (jB2 & 4294967295L), i3);
                        c0272p3.f4037a = c0098eE;
                        Canvas canvas2 = AbstractC0096c.f1751a;
                        C0095b c0095b2 = new C0095b();
                        c0095b2.f1748a = new Canvas(c0098eE.f1752a);
                        c0272p3.f4038b = c0095b2;
                        oVar = c0095b2;
                    }
                }
                X.b bVar = c0272p3.f4039c;
                if (bVar == null) {
                    bVar = new X.b();
                    c0272p3.f4039c = bVar;
                }
                long jQ = p028k1.w.Q(jB2);
                E0.j layoutDirection = cVar2.f1611d.getLayoutDirection();
                X.a aVar = bVar.f1930d;
                E0.b bVar2 = aVar.f1926a;
                E0.j jVar = aVar.f1927b;
                V.o oVar3 = aVar.f1928c;
                long j7 = aVar.f1929d;
                aVar.f1926a = cVar2;
                aVar.f1927b = layoutDirection;
                aVar.f1928c = oVar;
                aVar.f1929d = jQ;
                oVar.i();
                X.b bVar3 = bVar;
                bVar3.r(V.q.f1770b, 0L, (58 & 4) != 0 ? X.d.g0(bVar3.a(), 0L) : jQ, 1.0f, X.f.f1934b, null, (58 & 64) != 0 ? 3 : 0);
                float f15 = -dVarC.f1683a;
                float f16 = -dVarC.f1684b;
                A0.o oVar4 = bVar.f1931e;
                ((A0.i) oVar4.f40a).C(f15, f16);
                try {
                    X.d.y(bVar, c0101h3, k4, new X.g(f14), 52);
                    float f17 = 1;
                    float fD2 = (U.f.d(bVar.a()) + f17) / U.f.d(bVar.a());
                    float fB = (U.f.b(bVar.a()) + f17) / U.f.b(bVar.a());
                    long jO = bVar.O();
                    long jI2 = oVar4.i();
                    oVar4.f().i();
                    try {
                        ((A0.i) oVar4.f40a).A(fD2, fB, jO);
                        X.d.y(bVar, dG3, k4, null, 28);
                        oVar4.f().a();
                        oVar4.r(jI2);
                        ((A0.i) oVar4.f40a).C(-f15, -f16);
                        oVar.a();
                        aVar.f1926a = bVar2;
                        aVar.f1927b = jVar;
                        aVar.f1928c = oVar3;
                        aVar.f1929d = j7;
                        c0098eE.f1752a.prepareToDraw();
                        tVar.f5165d = c0098eE;
                        return cVar2.b(new C0275t(dVarC, tVar, jB2, c0103j));
                    } catch (Throwable th4) {
                        oVar4.f().a();
                        oVar4.r(jI2);
                        throw th4;
                    }
                } catch (Throwable th5) {
                    ((A0.i) oVar4.f40a).C(-f15, -f16);
                    throw th5;
                }
            case 22:
                long j8 = ((U.c) obj).f1681a;
                C0281z c0281z = (C0281z) this.f;
                if (c0281z.f4083w) {
                    c0281z.f4084x.d();
                }
                return p025j1.l.f3281a;
            case 23:
                float fFloatValue = ((Number) obj).floatValue();
                p033n.n0 n0Var = (p033n.n0) this.f;
                float f18 = n0Var.f() + fFloatValue + n0Var.f4023e;
                C0025m0 c0025m0 = n0Var.f4022d;
                float fR = p004b0.c.r(f18, 0.0f, ((Q0) M.p.t(c0025m0.f476e, c0025m0)).f400c);
                i5 = f18 == fR ? 1 : 0;
                float f19 = fR - n0Var.f();
                int iRound = Math.round(f19);
                n0Var.f4019a.g(n0Var.f() + iRound);
                n0Var.f4023e = f19 - iRound;
                if (i5 == 0) {
                    fFloatValue = f19;
                }
                return Float.valueOf(fFloatValue);
            case 24:
                ((p036o.o) this.f).f4146a.setValue(new p036o.m(((U.c) obj).f1681a));
                return p025j1.l.f3281a;
            case 25:
                ((p050v.n) this.f).d();
                return p025j1.l.f3281a;
            case 26:
                ((p038p.i0) this.f).f4312H.f4334v = (p018h0.j) obj;
                return p025j1.l.f3281a;
            case 27:
                long j9 = ((U.c) obj).f1681a;
                p038p.q0 q0Var = (p038p.q0) this.f;
                return new U.c(p038p.q0.a(q0Var, q0Var.f4385h, j9, q0Var.f4384g));
            case 28:
                if (((Throwable) obj) != null) {
                    ((CancellationSignal) this.f).cancel();
                }
                return p025j1.l.f3281a;
            default:
                p041q0.q.c((p041q0.h) obj, ((p041q0.e) this.f).f4514a);
                return p025j1.l.f3281a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(p027k0.T t2) {
        super(1);
        this.f304e = 20;
        I1.i iVar = p030m.M.f3784a;
        this.f = t2;
    }
}
