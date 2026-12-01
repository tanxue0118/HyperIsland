package p024j0;

import E.d;
import O.n;
import S.e;
import T.f;
import T.m;
import T.s;
import androidx.compose.ui.focus.b;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import p000a.a;
import p004b0.c;
import p010d0.v;
import p023j.E;
import p023j.y;
import p027k0.C0234w;

/* JADX INFO: loaded from: classes.dex */
public abstract class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f3180a;

    static {
        y yVar = E.f2943a;
        f3180a = new y();
    }

    public static final void a(n nVar) {
        if (nVar.f1557p) {
            b(nVar, -1, 1);
        } else {
            a.T("autoInvalidateInsertedNode called on unattached node");
            throw null;
        }
    }

    public static final void b(n nVar, int i2, int i3) {
        if (!(nVar instanceof AbstractC0174i)) {
            c(nVar, i2 & nVar.f, i3);
            return;
        }
        AbstractC0174i abstractC0174i = (AbstractC0174i) nVar;
        c(nVar, abstractC0174i.f3206q & i2, i3);
        int i4 = (~abstractC0174i.f3206q) & i2;
        for (n nVar2 = abstractC0174i.f3207r; nVar2 != null; nVar2 = nVar2.f1550i) {
            b(nVar2, i4, i3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void c(n nVar, int i2, int i3) {
        if (i3 != 0 || nVar.l0()) {
            if ((i2 & 2) != 0 && (nVar instanceof InterfaceC0183s)) {
                a.y((InterfaceC0183s) nVar);
                if (i3 == 2) {
                    X xJ = a.J(nVar, 2);
                    xJ.f3171r = true;
                    xJ.f3165E.d();
                    if (xJ.f3167G != null) {
                        xJ.U0(null, false);
                        xJ.f3168o.I(false);
                    }
                }
            }
            if ((i2 & 128) != 0 && (nVar instanceof r) && i3 != 2) {
                a.L(nVar).x();
            }
            if ((i2 & 256) != 0 && (nVar instanceof InterfaceC0177l) && i3 != 2) {
                C0190z c0190zL = a.L(nVar);
                H h2 = c0190zL.f3239A;
                if (!h2.f3084d && !h2.f3083c && !c0190zL.f3246H) {
                    C0234w c0234w = (C0234w) C.a(c0190zL);
                    ((d) c0234w.f3624K.f3132e.f1145e).b(c0190zL);
                    c0190zL.f3246H = true;
                    c0234w.C(null);
                }
            }
            if ((i2 & 4) != 0 && (nVar instanceof InterfaceC0176k)) {
                a.x((InterfaceC0176k) nVar);
            }
            if ((i2 & 8) != 0 && (nVar instanceof k0)) {
                c.H((k0) nVar);
            }
            if ((i2 & 64) != 0 && (nVar instanceof g0)) {
                H h3 = a.L((g0) nVar).f3239A;
                h3.f3096q.f3072r = true;
                F f = h3.f3097r;
                if (f != null) {
                    f.f3051w = true;
                }
            }
            if ((i2 & 1024) != 0 && (nVar instanceof s) && i3 != 2) {
                T.d.q((s) nVar);
            }
            if ((i2 & 2048) != 0 && (nVar instanceof m)) {
                m mVar = (m) nVar;
                C0168c.f3186b = null;
                mVar.k(C0168c.f3185a);
                if (C0168c.f3186b != null) {
                    if (i3 == 2) {
                        n nVar2 = ((n) mVar).f1546d;
                        if (!nVar2.f1557p) {
                            throw new IllegalStateException("visitChildren called on an unattached node");
                        }
                        d dVar = new d(new n[16]);
                        n nVar3 = nVar2.f1550i;
                        if (nVar3 == null) {
                            a.d(dVar, nVar2);
                        } else {
                            dVar.b(nVar3);
                        }
                        while (dVar.k()) {
                            n nVarE = (n) dVar.m(dVar.f - 1);
                            if ((nVarE.f1548g & 1024) == 0) {
                                a.d(dVar, nVarE);
                            } else {
                                while (nVarE != null) {
                                    if ((nVarE.f & 1024) != 0) {
                                        d dVar2 = null;
                                        while (nVarE != null) {
                                            if (nVarE instanceof s) {
                                                T.d.q((s) nVarE);
                                            } else if ((nVarE.f & 1024) != 0 && (nVarE instanceof AbstractC0174i)) {
                                                int i4 = 0;
                                                for (n nVar4 = ((AbstractC0174i) nVarE).f3207r; nVar4 != null; nVar4 = nVar4.f1550i) {
                                                    if ((nVar4.f & 1024) != 0) {
                                                        i4++;
                                                        if (i4 == 1) {
                                                            nVarE = nVar4;
                                                        } else {
                                                            if (dVar2 == null) {
                                                                dVar2 = new d(new n[16]);
                                                            }
                                                            if (nVarE != null) {
                                                                dVar2.b(nVarE);
                                                                nVarE = null;
                                                            }
                                                            dVar2.b(nVar4);
                                                        }
                                                    }
                                                }
                                                if (i4 == 1) {
                                                }
                                            }
                                            nVarE = a.e(dVar2);
                                        }
                                        break;
                                    }
                                    nVarE = nVarE.f1550i;
                                }
                            }
                        }
                    } else {
                        f fVar = ((b) ((C0234w) a.M(mVar)).getFocusOwner()).f2169e;
                        fVar.b(fVar.f1641e, mVar);
                    }
                }
            }
            if ((i2 & 4096) == 0 || !(nVar instanceof T.c)) {
                return;
            }
            T.c cVar = (T.c) nVar;
            f fVar2 = ((b) ((C0234w) a.M(cVar)).getFocusOwner()).f2169e;
            fVar2.b(fVar2.f1640d, cVar);
        }
    }

    public static final void d(n nVar) {
        if (nVar.f1557p) {
            b(nVar, -1, 0);
        } else {
            a.T("autoInvalidateUpdatedNode called on unattached node");
            throw null;
        }
    }

    public static final int e(O.m mVar) {
        int i2 = mVar instanceof e ? 5 : 1;
        if (mVar instanceof AppendedSemanticsElement) {
            i2 |= 8;
        }
        return mVar instanceof v ? i2 | 16 : i2;
    }

    public static final int f(n nVar) {
        int i2 = nVar.f;
        if (i2 != 0) {
            return i2;
        }
        Class<?> cls = nVar.getClass();
        y yVar = f3180a;
        int iC = yVar.c(cls);
        if (iC >= 0) {
            return yVar.f3017c[iC];
        }
        int i3 = nVar instanceof InterfaceC0183s ? 3 : 1;
        if (nVar instanceof InterfaceC0176k) {
            i3 |= 4;
        }
        if (nVar instanceof k0) {
            i3 |= 8;
        }
        if (nVar instanceof i0) {
            i3 |= 16;
        }
        if (nVar instanceof p021i0.c) {
            i3 |= 32;
        }
        if (nVar instanceof g0) {
            i3 |= 64;
        }
        if (nVar instanceof r) {
            i3 |= 128;
        }
        if (nVar instanceof InterfaceC0177l) {
            i3 |= 256;
        }
        if (nVar instanceof s) {
            i3 |= 1024;
        }
        if (nVar instanceof m) {
            i3 |= 2048;
        }
        if (nVar instanceof T.c) {
            i3 |= 4096;
        }
        if (nVar instanceof p004b0.d) {
            i3 |= 8192;
        }
        if (nVar instanceof p014f0.a) {
            i3 |= 16384;
        }
        if (nVar instanceof InterfaceC0172g) {
            i3 |= 32768;
        }
        int i4 = nVar instanceof n0 ? 262144 | i3 : i3;
        int iB = yVar.b(cls);
        if (iB < 0) {
            iB = ~iB;
        }
        yVar.f3016b[iB] = cls;
        yVar.f3017c[iB] = i4;
        return i4;
    }

    public static final int g(n nVar) {
        if (!(nVar instanceof AbstractC0174i)) {
            return f(nVar);
        }
        AbstractC0174i abstractC0174i = (AbstractC0174i) nVar;
        int iG = abstractC0174i.f3206q;
        for (n nVar2 = abstractC0174i.f3207r; nVar2 != null; nVar2 = nVar2.f1550i) {
            iG |= g(nVar2);
        }
        return iG;
    }

    public static final boolean h(int i2) {
        return (i2 & 128) != 0;
    }
}
