package p054x;

import C.AbstractC0026n;
import C.C0005c0;
import C.C0006d;
import C.C0012g;
import C.C0024m;
import C.C0046x0;
import C.InterfaceC0017i0;
import C.InterfaceC0038t0;
import C.r;
import F1.C0068o;
import I0.A;
import I0.o;
import K.a;
import K.f;
import M.x;
import O.l;
import U.d;
import V.C0095b;
import V.C0098e;
import X.b;
import android.text.Layout;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import p010d0.D;
import p010d0.s;
import p024j0.C0169d;
import p024j0.C0170e;
import p024j0.C0175j;
import p024j0.InterfaceC0171f;
import p027k0.AbstractC0214l0;
import p027k0.C0212k0;
import p027k0.F0;
import p027k0.I0;
import p027k0.InterfaceC0206h0;
import p027k0.S;
import p028k1.w;
import p030m.AbstractC0248g;
import p033n.AbstractC0274s;
import p033n.AbstractC0278w;
import p036o.q;
import p042r.AbstractC0313b;
import p045s0.B;
import p045s0.C;
import p045s0.C0321a;
import p045s0.E;
import p047t0.v;
import p050v.i;
import p050v.m;
import p052w.g;
import p052w.j;
import v1.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f5253a = new d(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static C0098e f5254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C0095b f5255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static b f5256d;

    public static final void a(A a2, O.d dVar, a aVar, r rVar, int i2) {
        int i3;
        rVar.R(476043083);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? rVar.f(a2) : rVar.h(a2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.f(dVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.h(aVar) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && rVar.y()) {
            rVar.L();
        } else {
            boolean z2 = false;
            boolean z3 = (i3 & 112) == 32;
            if ((i3 & 14) == 4 || ((i3 & 8) != 0 && rVar.f(a2))) {
                z2 = true;
            }
            boolean z4 = z3 | z2;
            Object objH = rVar.H();
            if (z4 || objH == C0024m.f475a) {
                objH = new C0339k(dVar, a2);
                rVar.Y(objH);
            }
            o.a((C0339k) objH, null, new A(false, true, true, 1, true, false), aVar, rVar, ((i3 << 3) & 7168) | 384, 2);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new C0212k0(a2, dVar, aVar, i2, 2);
        }
    }

    public static final void b(O.o oVar, a aVar, r rVar, int i2) {
        rVar.R(-1075498320);
        int i3 = i2 | 6;
        if ((i2 & 48) == 0) {
            i3 |= rVar.h(aVar) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && rVar.y()) {
            rVar.L();
        } else {
            oVar = l.f1545a;
            Object objH = rVar.H();
            C0005c0 c0005c0 = C0024m.f475a;
            if (objH == c0005c0) {
                objH = C0006d.E(null, C0005c0.f448i);
                rVar.Y(objH);
            }
            InterfaceC0017i0 interfaceC0017i0 = (InterfaceC0017i0) objH;
            C0344p c0344p = (C0344p) interfaceC0017i0.getValue();
            Object objH2 = rVar.H();
            if (objH2 == c0005c0) {
                objH2 = new S(interfaceC0017i0, 1);
                rVar.Y(objH2);
            }
            c(oVar, c0344p, (c) objH2, aVar, rVar, (i3 & 14) | 384 | ((i3 << 6) & 7168));
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new C0348u(oVar, aVar, i2, 0);
        }
    }

    public static final void c(O.o oVar, C0344p c0344p, c cVar, a aVar, r rVar, int i2) {
        int i3;
        rVar.R(2078139907);
        if ((i2 & 6) == 0) {
            i3 = (rVar.f(oVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.f(c0344p) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.h(cVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= rVar.h(aVar) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && rVar.y()) {
            rVar.L();
        } else {
            d0 d0Var = (d0) p004b0.c.N(new Object[0], d0.f5276l, C0353z.f, rVar, 3072, 4);
            Object objH = rVar.H();
            Object obj = C0024m.f475a;
            if (objH == obj) {
                objH = new W(d0Var);
                rVar.Y(objH);
            }
            W w2 = (W) objH;
            w2.f5238e = (Z.a) rVar.k(AbstractC0214l0.f3544j);
            w2.f = (InterfaceC0206h0) rVar.k(AbstractC0214l0.f3539d);
            w2.f5239g = (F0) rVar.k(AbstractC0214l0.f3549o);
            w2.f5237d = new C0012g(w2, 22, cVar);
            w2.m(c0344p);
            i.b(w2, f.b(-123806316, new C0351x(d0Var, oVar, w2, aVar), rVar), rVar, 48);
            boolean zH = rVar.h(w2);
            Object objH2 = rVar.H();
            if (zH || objH2 == obj) {
                objH2 = new C0352y(w2, 0);
                rVar.Y(objH2);
            }
            C0006d.c(w2, (c) objH2, rVar);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new q(oVar, c0344p, cVar, aVar, i2);
        }
    }

    public static final void d(A a2, boolean z2, D0.f fVar, boolean z3, long j2, O.o oVar, r rVar, int i2) {
        int i3;
        int i4;
        long j3;
        boolean z4;
        long j4;
        rVar.R(-843755800);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? rVar.f(a2) : rVar.h(a2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.g(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.f(fVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= rVar.g(z3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= rVar.f(oVar) ? 131072 : 65536;
        }
        if ((74899 & i3) == 74898 && rVar.y()) {
            rVar.L();
            j4 = j2;
        } else {
            rVar.N();
            if ((i2 & 1) == 0 || rVar.x()) {
                i4 = i3 & (-57345);
                j3 = 9205357640488583168L;
            } else {
                rVar.L();
                i4 = i3 & (-57345);
                j3 = j2;
            }
            rVar.r();
            D0.f fVar2 = D0.f.f662e;
            D0.f fVar3 = D0.f.f661d;
            if (z2) {
                float f = J.f5197a;
                z4 = (fVar == fVar3 && !z3) || (fVar == fVar2 && z3);
            } else {
                float f2 = J.f5197a;
                z4 = !((fVar == fVar3 && !z3) || (fVar == fVar2 && z3));
            }
            O.d dVar = z4 ? O.a.f1520b : O.a.f1519a;
            int i5 = i4 & 14;
            boolean zG = ((i4 & 112) == 32) | (i5 == 4 || ((i4 & 8) != 0 && rVar.h(a2))) | rVar.g(z4);
            Object objH = rVar.H();
            if (zG || objH == C0024m.f475a) {
                objH = new C0333e(a2, z2, z4);
                rVar.Y(objH);
            }
            AtomicInteger atomicInteger = p041q0.i.f4544a;
            a(a2, dVar, f.b(280174801, new C0331c((I0) rVar.k(AbstractC0214l0.f3551q), j3, z4, oVar.d(new AppendedSemanticsElement((c) objH, false)), a2), rVar), rVar, i5 | 384);
            j4 = j3;
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new C0332d(a2, z2, fVar, z3, j4, oVar, i2);
        }
    }

    public static final void e(O.o oVar, v1.a aVar, boolean z2, r rVar, int i2) {
        int i3;
        rVar.R(2111672474);
        if ((i2 & 6) == 0) {
            i3 = (rVar.f(oVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.h(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.g(z2) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && rVar.y()) {
            rVar.L();
        } else {
            float f = J.f5197a;
            AbstractC0313b.a(rVar, O.a.b(androidx.compose.foundation.layout.c.f(oVar), new C0337i(aVar, z2)));
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new C0334f(oVar, aVar, z2, i2);
        }
    }

    public static final void f(O.o oVar, a aVar, r rVar, int i2) {
        int i3;
        rVar.R(-2105228848);
        if ((i2 & 6) == 0) {
            i3 = (rVar.f(oVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.h(aVar) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && rVar.y()) {
            rVar.L();
        } else {
            f0 f0Var = f0.f5293a;
            int i4 = rVar.f507N;
            InterfaceC0038t0 interfaceC0038t0M = rVar.m();
            O.o oVarD = O.a.d(rVar, oVar);
            InterfaceC0171f.f3196c.getClass();
            C0175j c0175j = C0170e.f3192b;
            int i5 = (((((i3 << 3) & 112) | (((i3 >> 3) & 14) | 384)) << 6) & 896) | 6;
            rVar.S();
            if (rVar.f506M) {
                rVar.l(c0175j);
            } else {
                rVar.b0();
            }
            C0006d.L(rVar, f0Var, C0170e.f3195e);
            C0006d.L(rVar, interfaceC0038t0M, C0170e.f3194d);
            C0169d c0169d = C0170e.f;
            if (rVar.f506M || !w1.i.a(rVar.H(), Integer.valueOf(i4))) {
                AbstractC0026n.k(i4, rVar, i4, c0169d);
            }
            C0006d.L(rVar, oVarD, C0170e.f3193c);
            aVar.g(rVar, Integer.valueOf((i5 >> 6) & 14));
            rVar.q(true);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new C0348u(oVar, aVar, i2, 1);
        }
    }

    public static final C0344p g(K k2, InterfaceC0338j interfaceC0338j) {
        boolean z2 = k2.e() == 1;
        return new C0344p(m(k2.c(), z2, true, k2.d(), interfaceC0338j), m(k2.k(), z2, false, k2.h(), interfaceC0338j), z2);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[LOOP:0: B:19:0x004a->B:23:0x0059, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0034 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static final java.lang.Object h(p010d0.B r7, p1.a r8) throws java.lang.Throwable {
        /*
            boolean r0 = r8 instanceof p054x.B
            if (r0 == 0) goto L13
            r0 = r8
            x.B r0 = (p054x.B) r0
            int r1 = r0.f5170i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5170i = r1
            goto L18
        L13:
            x.B r0 = new x.B
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f5169h
            o1.a r1 = o1.a.f4158d
            int r2 = r0.f5170i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            d0.B r7 = r0.f5168g
            p000a.a.V(r8)
            goto L41
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            p000a.a.V(r8)
        L34:
            d0.j r8 = p010d0.j.f2450e
            r0.f5168g = r7
            r0.f5170i = r3
            java.lang.Object r8 = r7.b(r8, r0)
            if (r8 != r1) goto L41
            goto L5d
        L41:
            d0.i r8 = (p010d0.i) r8
            java.lang.Object r2 = r8.f2445a
            int r4 = r2.size()
            r5 = 0
        L4a:
            if (r5 >= r4) goto L5c
            java.lang.Object r6 = r2.get(r5)
            d0.s r6 = (p010d0.s) r6
            boolean r6 = p010d0.q.a(r6)
            if (r6 != 0) goto L59
            goto L34
        L59:
            int r5 = r5 + 1
            goto L4a
        L5c:
            r1 = r8
        L5d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p054x.Y.h(d0.B, p1.a):java.lang.Object");
    }

    public static final D0.f i(C c2, int i2) {
        B b2 = c2.f4712a;
        if (b2.f4703a.f4747a.length() != 0) {
            int iE = c2.e(i2);
            if ((i2 != 0 && iE == c2.e(i2 - 1)) || (i2 != b2.f4703a.f4747a.length() && iE == c2.e(i2 + 1))) {
                return c2.a(i2);
            }
        }
        return c2.j(i2);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:59:0x0127  */
    /* JADX WARN: Code duplicated, block: B:61:0x0133  */
    /* JADX WARN: Code duplicated, block: B:63:0x013f  */
    /* JADX WARN: Code duplicated, block: B:67:0x014c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.List] */
    public static final Object j(p010d0.B b2, j jVar, x xVar, p010d0.i iVar, p1.a aVar) throws Throwable {
        C c2;
        C0345q c0345q;
        boolean zA;
        C0350w c0350w;
        ?? r11;
        int size;
        s sVar;
        if (aVar instanceof C) {
            c2 = (C) aVar;
            int i2 = c2.f5174j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2.f5174j = i2 - Integer.MIN_VALUE;
            } else {
                c2 = new C(aVar);
            }
        } else {
            c2 = new C(aVar);
        }
        Object objC = c2.f5173i;
        o1.a aVar2 = o1.a.f4158d;
        int i3 = c2.f5174j;
        int i4 = 0;
        if (i3 == 0) {
            p000a.a.V(objC);
            s sVar2 = (s) xVar.f1455c;
            s sVar3 = (s) iVar.f2445a.get(0);
            if (sVar2 != null) {
                long j2 = sVar3.f2461b - sVar2.f2461b;
                I0 i5 = (I0) xVar.f1454b;
                if (j2 < i5.e()) {
                    float f = p038p.B.f4171a;
                    if (U.c.c(U.c.g(sVar2.f2462c, sVar3.f2462c)) < (p010d0.q.e(sVar2.f2467i, 2) ? i5.b() * p038p.B.f4171a : i5.b())) {
                        xVar.f1453a++;
                    } else {
                        xVar.f1453a = 1;
                    }
                } else {
                    xVar.f1453a = 1;
                }
            } else {
                xVar.f1453a = 1;
            }
            xVar.f1455c = sVar3;
            s sVar4 = (s) iVar.f2445a.get(0);
            int i6 = xVar.f1453a;
            if (i6 != 1) {
                c0345q = i6 != 2 ? r.f : r.f5337e;
            } else {
                c0345q = r.f5336d;
            }
            long j3 = sVar4.f2462c;
            p018h0.j jVar2 = (p018h0.j) jVar.f5096b.d();
            if (jVar2 == null || !jVar2.F()) {
                zA = false;
            } else {
                d0 d0Var = (d0) jVar.f5097c;
                A0.c cVar = d0Var.f;
                if (cVar != null) {
                    cVar.a(Boolean.FALSE, jVar2, new U.c(j3), c0345q);
                }
                jVar.f5095a = j3;
                zA = e0.a(d0Var, jVar.f5098d);
            }
            if (zA) {
                C0012g c0012g = new C0012g(jVar, 21, c0345q);
                c2.f5171g = b2;
                c2.f5172h = jVar;
                c2.f5174j = 2;
                objC = p038p.B.c(b2, sVar4.f2460a, c0012g, c2);
                if (objC == aVar2) {
                    return aVar2;
                }
                if (((Boolean) objC).booleanValue()) {
                    r11 = b2.f2411h.f2419v.f2445a;
                    size = r11.size();
                    while (i4 < size) {
                        sVar = (s) r11.get(i4);
                        if (p010d0.q.b(sVar)) {
                            sVar.a();
                        }
                        i4++;
                    }
                }
                c0350w = ((d0) jVar.f5097c).f5283h;
                if (c0350w != null) {
                    c0350w.d();
                }
            }
        } else if (i3 == 1) {
            j jVar3 = c2.f5172h;
            p010d0.B b3 = c2.f5171g;
            p000a.a.V(objC);
            if (((Boolean) objC).booleanValue()) {
                ?? r12 = b3.f2411h.f2419v.f2445a;
                int size2 = r12.size();
                while (i4 < size2) {
                    s sVar5 = (s) r12.get(i4);
                    if (p010d0.q.b(sVar5)) {
                        sVar5.a();
                    }
                    i4++;
                }
            }
            C0350w c0350w2 = ((d0) jVar3.f5097c).f5283h;
            if (c0350w2 != null) {
                c0350w2.d();
            }
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jVar = c2.f5172h;
            b2 = c2.f5171g;
            p000a.a.V(objC);
            if (((Boolean) objC).booleanValue()) {
                r11 = b2.f2411h.f2419v.f2445a;
                size = r11.size();
                while (i4 < size) {
                    sVar = (s) r11.get(i4);
                    if (p010d0.q.b(sVar)) {
                        sVar.a();
                    }
                    i4++;
                }
            }
            c0350w = ((d0) jVar.f5097c).f5283h;
            if (c0350w != null) {
                c0350w.d();
            }
        }
        return p025j1.l.f3281a;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c1 A[Catch: CancellationException -> 0x0030, TryCatch #0 {CancellationException -> 0x0030, blocks: (B:13:0x002b, B:41:0x00b9, B:43:0x00c1, B:45:0x00cd, B:47:0x00d9, B:48:0x00dc, B:49:0x00de, B:50:0x00e2, B:20:0x0041, B:26:0x0065, B:29:0x006b, B:31:0x0080, B:33:0x008c, B:38:0x009f, B:32:0x0088, B:23:0x004b), top: B:55:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00cd A[Catch: CancellationException -> 0x0030, TryCatch #0 {CancellationException -> 0x0030, blocks: (B:13:0x002b, B:41:0x00b9, B:43:0x00c1, B:45:0x00cd, B:47:0x00d9, B:48:0x00dc, B:49:0x00de, B:50:0x00e2, B:20:0x0041, B:26:0x0065, B:29:0x006b, B:31:0x0080, B:33:0x008c, B:38:0x009f, B:32:0x0088, B:23:0x004b), top: B:55:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d9 A[Catch: CancellationException -> 0x0030, TryCatch #0 {CancellationException -> 0x0030, blocks: (B:13:0x002b, B:41:0x00b9, B:43:0x00c1, B:45:0x00cd, B:47:0x00d9, B:48:0x00dc, B:49:0x00de, B:50:0x00e2, B:20:0x0041, B:26:0x0065, B:29:0x006b, B:31:0x0080, B:33:0x008c, B:38:0x009f, B:32:0x0088, B:23:0x004b), top: B:55:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e2 A[Catch: CancellationException -> 0x0030, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0030, blocks: (B:13:0x002b, B:41:0x00b9, B:43:0x00c1, B:45:0x00cd, B:47:0x00d9, B:48:0x00dc, B:49:0x00de, B:50:0x00e2, B:20:0x0041, B:26:0x0065, B:29:0x006b, B:31:0x0080, B:33:0x008c, B:38:0x009f, B:32:0x0088, B:23:0x004b), top: B:55:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object, java.util.List] */
    public static final Object k(p010d0.B b2, p052w.i iVar, p010d0.i iVar2, p1.a aVar) throws Throwable {
        F f;
        s sVar;
        p050v.q qVar;
        p050v.q qVar2;
        ?? r11;
        int size;
        s sVar2;
        int i2 = 1;
        if (aVar instanceof F) {
            f = (F) aVar;
            int i3 = f.f5187k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                f.f5187k = i3 - Integer.MIN_VALUE;
            } else {
                f = new F(aVar);
            }
        } else {
            f = new F(aVar);
        }
        Object objB = f.f5186j;
        o1.a aVar2 = o1.a.f4158d;
        int i4 = f.f5187k;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    s sVar3 = f.f5185i;
                    p050v.q qVar3 = f.f5184h;
                    p010d0.B b3 = f.f5183g;
                    p000a.a.V(objB);
                    sVar = sVar3;
                    b2 = b3;
                    qVar = qVar3;
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p050v.q qVar4 = f.f5184h;
                    b2 = f.f5183g;
                    p000a.a.V(objB);
                    qVar2 = qVar4;
                }
                qVar2 = qVar;
                if (((Boolean) objB).booleanValue()) {
                    r11 = b2.f2411h.f2419v.f2445a;
                    size = r11.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        sVar2 = (s) r11.get(i5);
                        if (p010d0.q.b(sVar2)) {
                            sVar2.a();
                        }
                    }
                    qVar2.a();
                } else {
                    qVar2.onCancel();
                }
                return p025j1.l.f3281a;
            }
            p000a.a.V(objB);
            sVar = (s) p028k1.l.g0(iVar2.f2445a);
            long j2 = sVar.f2460a;
            f.f5183g = b2;
            f.f5184h = iVar;
            f.f5185i = sVar;
            f.f5187k = 1;
            objB = p038p.B.b(b2, j2, f);
            qVar = iVar;
            if (objB == aVar2) {
                return aVar2;
            }
            s sVar4 = (s) objB;
            if (sVar4 != null) {
                long j3 = sVar4.f2462c;
                D d2 = b2.f2411h;
                d2.getClass();
                I0 i6 = p000a.a.L(d2).f3268w;
                int i7 = sVar.f2467i;
                float f2 = p038p.B.f4171a;
                if (U.c.c(U.c.g(sVar.f2462c, j3)) < (p010d0.q.e(i7, 2) ? i6.b() * p038p.B.f4171a : i6.b())) {
                    qVar.c(j3);
                    long j4 = sVar4.f2460a;
                    m mVar = new m(qVar, i2);
                    f.f5183g = b2;
                    f.f5184h = qVar;
                    f.f5185i = null;
                    f.f5187k = 2;
                    objB = p038p.B.c(b2, j4, mVar, f);
                    if (objB == aVar2) {
                        qVar2 = qVar;
                        return aVar2;
                    }
                    qVar2 = qVar;
                    if (((Boolean) objB).booleanValue()) {
                        r11 = b2.f2411h.f2419v.f2445a;
                        size = r11.size();
                        while (i5 < size) {
                            sVar2 = (s) r11.get(i5);
                            if (p010d0.q.b(sVar2)) {
                                sVar2.a();
                            }
                        }
                        qVar2.a();
                    } else {
                        qVar2.onCancel();
                    }
                }
            }
            return p025j1.l.f3281a;
        } catch (CancellationException e2) {
            iVar.onCancel();
            throw e2;
        }
    }

    public static final C0343o l(K k2, C0342n c0342n, C0343o c0343o) {
        int i2 = k2.a() ? c0342n.f5324c : c0342n.f5325d;
        if ((k2.a() ? k2.d() : k2.h()) != c0342n.f5323b) {
            return c0342n.a(i2);
        }
        p025j1.d dVarF = w.F(new C0347t(c0342n, i2));
        p025j1.d dVarF2 = w.F(new C0346s(c0342n, i2, k2.a() ? c0342n.f5325d : c0342n.f5324c, k2, dVarF));
        if (c0342n.f5322a != c0343o.f5329c) {
            return (C0343o) ((p025j1.m) dVarF2).getValue();
        }
        int i3 = c0342n.f5326e;
        if (i2 == i3) {
            return c0343o;
        }
        C c2 = c0342n.f;
        if (((Number) ((p025j1.m) dVarF).getValue()).intValue() != c2.e(i3)) {
            return (C0343o) ((p025j1.m) dVarF2).getValue();
        }
        int i4 = c0343o.f5328b;
        long jK = c2.k(i4);
        boolean zA = k2.a();
        if (i3 != -1) {
            if (i2 != i3) {
                if (!(zA ^ (c0342n.b() == 1))) {
                }
            }
            return c0342n.a(i2);
        }
        int i5 = E.f4722c;
        return (i4 == ((int) (jK >> 32)) || i4 == ((int) (jK & 4294967295L))) ? (C0343o) ((p025j1.m) dVarF2).getValue() : c0342n.a(i2);
    }

    public static final C0343o m(C0342n c0342n, boolean z2, boolean z3, int i2, InterfaceC0338j interfaceC0338j) {
        long j2;
        int i3 = z3 ? c0342n.f5324c : c0342n.f5325d;
        if (i2 != c0342n.f5323b) {
            return c0342n.a(i3);
        }
        long jA = interfaceC0338j.a(c0342n, i3);
        if (z2 ^ z3) {
            int i4 = E.f4722c;
            j2 = jA >> 32;
        } else {
            int i5 = E.f4722c;
            j2 = 4294967295L & jA;
        }
        return c0342n.a((int) j2);
    }

    public static final int n(int i2, int i3, L l2, long j2, C0343o c0343o) {
        if (c0343o == null) {
            return t(i2, i3);
        }
        int iCompare = l2.f.compare(Long.valueOf(c0343o.f5329c), Long.valueOf(j2));
        if (iCompare < 0) {
            return 1;
        }
        return iCompare > 0 ? 3 : 2;
    }

    public static final C0343o o(C0343o c0343o, C0342n c0342n, int i2) {
        return new C0343o(c0342n.f.a(i2), i2, c0343o.f5329c);
    }

    public static final boolean p(d dVar, long j2) {
        float fD = U.c.d(j2);
        if (dVar.f1683a <= fD && fD <= dVar.f1685c) {
            float fE = U.c.e(j2);
            if (dVar.f1684b <= fE && fE <= dVar.f1686d) {
                return true;
            }
        }
        return false;
    }

    public static final long q(W w2, long j2, C0343o c0343o) {
        p018h0.j jVar;
        p018h0.j jVarC;
        int iB;
        long jB;
        int iE;
        int iE2;
        float lineRight;
        float fR;
        int iE3;
        float fC;
        int iE4;
        C0341m c0341m = (C0341m) w2.f5234a.f5279c.e(c0343o.f5329c);
        if (c0341m == null || (jVar = w2.f5243k) == null || (jVarC = c0341m.c()) == null) {
            return 9205357640488583168L;
        }
        g gVar = c0341m.f5319c;
        C c2 = (C) gVar.d();
        int iB2 = c2 == null ? 0 : c0341m.b(c2);
        int i2 = c0343o.f5328b;
        if (i2 > iB2) {
            return 9205357640488583168L;
        }
        U.c cVar = (U.c) w2.f5249q.getValue();
        w1.i.b(cVar);
        float fD = U.c.d(jVarC.h(jVar, cVar.f1681a));
        C c3 = (C) gVar.d();
        if (c3 != null && (iB = c0341m.b(c3)) >= 1) {
            int iE5 = c3.e(p004b0.c.s(i2, 0, iB - 1));
            jB = AbstractC0274s.b(c3.h(iE5), c3.d(iE5, true));
        } else {
            jB = E.f4721b;
        }
        int i3 = E.f4722c;
        int i4 = (int) (jB >> 32);
        int i5 = (int) (jB & 4294967295L);
        if (i4 == i5) {
            C c4 = (C) gVar.d();
            fR = (c4 != null && (iE4 = c4.e(i2)) < c4.f4713b.f) ? c4.g(iE4) : -1.0f;
        } else {
            C c5 = (C) gVar.d();
            float fG = (c5 != null && (iE = c5.e(i4)) < c5.f4713b.f) ? c5.g(iE) : -1.0f;
            int i6 = i5 - 1;
            C c6 = (C) gVar.d();
            if (c6 != null && (iE2 = c6.e(i6)) < c6.f4713b.f) {
                p045s0.l lVar = c6.f4713b;
                lVar.c(iE2);
                ArrayList arrayList = lVar.f4772h;
                p045s0.o oVar = (p045s0.o) arrayList.get(AbstractC0278w.g(iE2, arrayList));
                C0321a c0321a = oVar.f4779a;
                int i7 = iE2 - oVar.f4782d;
                v vVar = c0321a.f4733d;
                lineRight = vVar.f.getLineRight(i7) + (i7 == vVar.f4928g - 1 ? vVar.f4932k : 0.0f);
            } else {
                lineRight = -1.0f;
            }
            fR = p004b0.c.r(fD, Math.min(fG, lineRight), Math.max(fG, lineRight));
        }
        if (fR == -1.0f) {
            return 9205357640488583168L;
        }
        if (!E0.i.a(j2, 0L) && Math.abs(fD - fR) > ((int) (j2 >> 32)) / 2) {
            return 9205357640488583168L;
        }
        C c7 = (C) gVar.d();
        if (c7 != null && (iE3 = c7.e(i2)) < c7.f4713b.f) {
            float fI = c7.i(iE3);
            fC = ((c7.c(iE3) - fI) / 2) + fI;
        } else {
            fC = -1.0f;
        }
        if (fC == -1.0f) {
            return 9205357640488583168L;
        }
        return jVar.h(jVarC, p000a.a.b(fR, fC));
    }

    public static final int r(long j2, C c2) {
        if (U.c.e(j2) <= 0.0f) {
            return 0;
        }
        float fE = U.c.e(j2);
        p045s0.l lVar = c2.f4713b;
        if (fE >= lVar.f4770e) {
            return c2.f4712a.f4703a.f4747a.length();
        }
        ArrayList arrayList = lVar.f4772h;
        p045s0.o oVar = (p045s0.o) arrayList.get(AbstractC0278w.h(arrayList, U.c.e(j2)));
        int i2 = oVar.f4781c;
        int i3 = oVar.f4780b;
        if (i2 - i3 == 0) {
            return i3;
        }
        long jB = p000a.a.b(U.c.d(j2), U.c.e(j2) - oVar.f);
        C0321a c0321a = oVar.f4779a;
        int iE = (int) U.c.e(jB);
        v vVar = c0321a.f4733d;
        int i4 = iE - vVar.f4929h;
        Layout layout = vVar.f;
        int lineForVertical = layout.getLineForVertical(i4);
        return layout.getOffsetForHorizontal(lineForVertical, (vVar.b(lineForVertical) * (-1)) + U.c.d(jB)) + i3;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.List] */
    public static final boolean s(p010d0.i iVar) {
        ?? r5 = iVar.f2445a;
        int size = r5.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!p010d0.q.e(((s) r5.get(i2)).f2467i, 2)) {
                return false;
            }
        }
        return true;
    }

    public static final int t(int i2, int i3) {
        int iB = AbstractC0248g.b(i3);
        if (iB == 0) {
            return 1;
        }
        if (iB == 1) {
            int iB2 = AbstractC0248g.b(i2);
            if (iB2 == 0) {
                return 1;
            }
            if (iB2 == 1) {
                return 2;
            }
            if (iB2 != 2) {
                throw new C0068o();
            }
        } else if (iB != 2) {
            throw new C0068o();
        }
        return 3;
    }

    public static final d u(p018h0.j jVar) {
        d dVarL = w.l(jVar);
        long jO = jVar.o(p000a.a.b(dVarL.f1683a, dVarL.f1684b));
        long jO2 = jVar.o(p000a.a.b(dVarL.f1685c, dVarL.f1686d));
        return new d(U.c.d(jO), U.c.e(jO), U.c.d(jO2), U.c.e(jO2));
    }
}
