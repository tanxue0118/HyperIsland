package T;

import p024j0.AbstractC0174i;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f1660b = new o();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f1661c = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E.d f1662a = new E.d(new p[16]);

    public final boolean a(v1.c cVar) {
        if (this == f1660b) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        if (this == f1661c) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        E.d dVar = this.f1662a;
        if (!dVar.k()) {
            throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
        }
        int i2 = dVar.f;
        if (i2 <= 0) {
            return false;
        }
        Object[] objArr = dVar.f706d;
        int i3 = 0;
        boolean z2 = false;
        do {
            O.n nVar = ((O.n) ((p) objArr[i3])).f1546d;
            if (!nVar.f1557p) {
                throw new IllegalStateException("visitChildren called on an unattached node");
            }
            E.d dVar2 = new E.d(new O.n[16]);
            O.n nVar2 = nVar.f1550i;
            if (nVar2 == null) {
                p000a.a.d(dVar2, nVar);
            } else {
                dVar2.b(nVar2);
            }
            while (dVar2.k()) {
                O.n nVarE = (O.n) dVar2.m(dVar2.f - 1);
                if ((nVarE.f1548g & 1024) == 0) {
                    p000a.a.d(dVar2, nVarE);
                } else {
                    while (nVarE != null) {
                        if ((nVarE.f & 1024) != 0) {
                            E.d dVar3 = null;
                            while (nVarE != null) {
                                if (nVarE instanceof s) {
                                    s sVar = (s) nVarE;
                                    if (sVar.v0().f1649a ? ((Boolean) cVar.j(sVar)).booleanValue() : d.i(sVar, 7, cVar)) {
                                        z2 = true;
                                        break;
                                    }
                                } else if (((nVarE.f & 1024) != 0) && (nVarE instanceof AbstractC0174i)) {
                                    int i4 = 0;
                                    for (O.n nVar3 = ((AbstractC0174i) nVarE).f3207r; nVar3 != null; nVar3 = nVar3.f1550i) {
                                        if ((nVar3.f & 1024) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                nVarE = nVar3;
                                            } else {
                                                if (dVar3 == null) {
                                                    dVar3 = new E.d(new O.n[16]);
                                                }
                                                if (nVarE != null) {
                                                    dVar3.b(nVarE);
                                                    nVarE = null;
                                                }
                                                dVar3.b(nVar3);
                                            }
                                        }
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                nVarE = p000a.a.e(dVar3);
                            }
                            break;
                        }
                        nVarE = nVarE.f1550i;
                    }
                }
            }
            i3++;
        } while (i3 < i2);
        return z2;
    }
}
