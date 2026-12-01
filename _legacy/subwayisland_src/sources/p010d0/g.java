package p010d0;

import E.d;
import H.m;
import O.n;
import T.t;
import U.c;
import java.util.ArrayList;
import java.util.List;
import p000a.a;
import p018h0.j;
import p023j.o;
import p023j.p;
import p023j.z;
import p024j0.AbstractC0174i;
import p024j0.X;
import p024j0.i0;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class g extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f2437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f2438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f2439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public X f2440e;
    public i f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2442h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2443i;

    public g(n nVar) {
        super(0);
        this.f2437b = nVar;
        m mVar = new m();
        mVar.f903b = new long[2];
        this.f2438c = mVar;
        this.f2439d = new o(2);
        this.f2442h = true;
        this.f2443i = true;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0246  */
    /* JADX WARN: Code duplicated, block: B:117:0x024e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0259  */
    /* JADX WARN: Code duplicated, block: B:124:0x0261  */
    /* JADX WARN: Code duplicated, block: B:144:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:53:0x0148  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [O.n] */
    /* JADX WARN: Type inference failed for: r5v1, types: [O.n] */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49, types: [O.n] */
    /* JADX WARN: Type inference failed for: r5v50, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [E.d] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20, types: [E.d] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p010d0.h
    public final boolean a(o oVar, j jVar, t tVar, boolean z2) {
        o oVar2;
        m mVar;
        Object obj;
        boolean z3;
        boolean z4;
        boolean z5;
        i iVar;
        int i2;
        boolean zA = super.a(oVar, jVar, tVar, z2);
        ?? E2 = this.f2437b;
        if (!E2.f1557p) {
            return true;
        }
        ?? dVar = 0;
        while (E2 != 0) {
            if (E2 instanceof i0) {
                this.f2440e = a.J((i0) E2, 16);
            } else if ((E2.f & 16) != 0 && (E2 instanceof AbstractC0174i)) {
                n nVar = ((AbstractC0174i) E2).f3207r;
                int i3 = 0;
                while (nVar != null) {
                    if ((nVar.f & 16) != 0) {
                        i3++;
                        if (i3 == 1) {
                            E2 = E2;
                            dVar = dVar;
                            dVar = dVar;
                            E2 = nVar;
                        } else {
                            if (dVar == 0) {
                                dVar = new d(new n[16]);
                            }
                            if (E2 != 0) {
                                dVar.b(E2);
                                E2 = 0;
                            }
                            dVar.b(nVar);
                        }
                    } else {
                        E2 = E2;
                        dVar = dVar;
                    }
                    nVar = nVar.f1550i;
                    E2 = E2;
                    dVar = dVar;
                }
                if (i3 == 1) {
                    E2 = E2;
                    dVar = dVar;
                } else {
                    E2 = E2;
                    dVar = dVar;
                }
            }
            E2 = a.e(dVar);
        }
        int iC = oVar.c();
        int i4 = 0;
        while (true) {
            oVar2 = this.f2439d;
            mVar = this.f2438c;
            if (i4 >= iC) {
                break;
            }
            long jA = oVar.a(i4);
            s sVar = (s) oVar.d(i4);
            if (mVar.b(jA)) {
                long j2 = sVar.f2465g;
                if (c.f(j2)) {
                    long j3 = sVar.f2462c;
                    if (c.f(j3)) {
                        List list = sVar.f2469k;
                        p028k1.t tVar2 = p028k1.t.f3712d;
                        if (list == null) {
                            list = tVar2;
                        }
                        ArrayList arrayList = new ArrayList(list.size());
                        List list2 = sVar.f2469k;
                        if (list2 == null) {
                            list2 = tVar2;
                        }
                        int size = list2.size();
                        int i5 = 0;
                        while (i5 < size) {
                            int i6 = size;
                            C0126d c0126d = (C0126d) list2.get(i5);
                            long j4 = jA;
                            long j5 = c0126d.f2429b;
                            if (c.f(j5)) {
                                X x2 = this.f2440e;
                                i.b(x2);
                                arrayList.add(new C0126d(c0126d.f2428a, x2.K0(jVar, j5), c0126d.f2430c));
                            }
                            i5++;
                            i4 = i4;
                            list2 = list2;
                            size = i6;
                            j3 = j3;
                            jA = j4;
                        }
                        i2 = i4;
                        X x3 = this.f2440e;
                        i.b(x3);
                        long jK0 = x3.K0(jVar, j2);
                        X x4 = this.f2440e;
                        i.b(x4);
                        s sVar2 = new s(sVar.f2460a, sVar.f2461b, x4.K0(jVar, j3), sVar.f2463d, sVar.f2464e, sVar.f, jK0, sVar.f2466h, sVar.f2467i, arrayList, sVar.f2468j, sVar.f2470l);
                        sVar2.f2471m = sVar.f2471m;
                        oVar2.b(jA, sVar2);
                    } else {
                        i2 = i4;
                    }
                } else {
                    i2 = i4;
                }
            } else {
                i2 = i4;
            }
            i4 = i2 + 1;
            iC = iC;
            zA = zA;
        }
        boolean z6 = zA;
        if (oVar2.c() == 0) {
            mVar.f902a = 0;
            this.f2444a.g();
            return true;
        }
        for (int i7 = mVar.f902a - 1; -1 < i7; i7--) {
            long j6 = ((long[]) mVar.f903b)[i7];
            if (oVar.f2972d) {
                int i8 = oVar.f2974g;
                long[] jArr = oVar.f2973e;
                Object[] objArr = oVar.f;
                int i9 = 0;
                for (int i10 = 0; i10 < i8; i10++) {
                    Object obj2 = objArr[i10];
                    if (obj2 != p.f2975a) {
                        if (i10 != i9) {
                            jArr[i9] = jArr[i10];
                            objArr[i9] = obj2;
                            objArr[i10] = null;
                        }
                        i9++;
                    }
                }
                oVar.f2972d = false;
                oVar.f2974g = i9;
            }
            if (p026k.a.b(oVar.f2973e, oVar.f2974g, j6) < 0) {
                mVar.c(i7);
            }
        }
        ArrayList arrayList2 = new ArrayList(oVar2.c());
        int iC2 = oVar2.c();
        for (int i11 = 0; i11 < iC2; i11++) {
            arrayList2.add(oVar2.d(i11));
        }
        i iVar2 = new i(arrayList2, tVar);
        int size2 = arrayList2.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size2) {
                obj = null;
                break;
            }
            obj = arrayList2.get(i12);
            if (tVar.c(((s) obj).f2460a)) {
                break;
            }
            i12++;
        }
        s sVar3 = (s) obj;
        if (sVar3 != null) {
            boolean z7 = sVar3.f2463d;
            if (z2) {
                z3 = false;
                if (!this.f2442h && (z7 || sVar3.f2466h)) {
                    X x5 = this.f2440e;
                    i.b(x5);
                    boolean zF = q.f(sVar3, x5.f);
                    z4 = true;
                    this.f2442h = !zF;
                }
                if (this.f2442h == this.f2441g && (q.d(iVar2.f2448d, 3) || q.d(iVar2.f2448d, 4) || q.d(iVar2.f2448d, 5))) {
                    iVar2.f2448d = this.f2442h ? 4 : 5;
                } else if (!q.d(iVar2.f2448d, 4) && this.f2441g && !this.f2443i) {
                    iVar2.f2448d = 3;
                } else if (q.d(iVar2.f2448d, 5) && this.f2442h && z7) {
                    iVar2.f2448d = 3;
                }
            } else {
                z3 = false;
                this.f2442h = false;
            }
            z4 = true;
            if (this.f2442h == this.f2441g) {
                if (!q.d(iVar2.f2448d, 4)) {
                    if (q.d(iVar2.f2448d, 5)) {
                        iVar2.f2448d = 3;
                    }
                } else if (q.d(iVar2.f2448d, 5)) {
                    iVar2.f2448d = 3;
                }
            } else if (!q.d(iVar2.f2448d, 4)) {
                if (q.d(iVar2.f2448d, 5)) {
                    iVar2.f2448d = 3;
                }
            } else if (q.d(iVar2.f2448d, 5)) {
                iVar2.f2448d = 3;
            }
        } else {
            z3 = false;
            z4 = true;
        }
        if (!z6 && q.d(iVar2.f2448d, 3) && (iVar = this.f) != null) {
            ?? r2 = iVar.f2445a;
            int size3 = r2.size();
            ?? r5 = iVar2.f2445a;
            if (size3 != r5.size()) {
                z5 = z4;
                break;
            }
            int size4 = r5.size();
            ?? r7 = z3;
            while (true) {
                if (r7 >= size4) {
                    z5 = z3;
                    break;
                }
                if (!c.b(((s) r2.get(r7)).f2462c, ((s) r5.get(r7)).f2462c)) {
                    z5 = z4;
                    break;
                }
                r7++;
            }
        } else {
            z5 = z4;
            break;
        }
        this.f = iVar2;
        return z5;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // p010d0.h
    public final void c(t tVar) {
        super.c(tVar);
        i iVar = this.f;
        if (iVar == null) {
            return;
        }
        this.f2441g = this.f2442h;
        ?? r2 = iVar.f2445a;
        int size = r2.size();
        for (int i2 = 0; i2 < size; i2++) {
            s sVar = (s) r2.get(i2);
            boolean z2 = sVar.f2463d;
            long j2 = sVar.f2460a;
            boolean zC = tVar.c(j2);
            boolean z3 = this.f2442h;
            if ((!z2 && !zC) || (!z2 && !z3)) {
                m mVar = this.f2438c;
                int i3 = mVar.f902a;
                for (int i4 = 0; i4 < i3; i4++) {
                    if (j2 == ((long[]) mVar.f903b)[i4]) {
                        mVar.c(i4);
                        break;
                    }
                }
            }
        }
        this.f2442h = false;
        this.f2443i = q.d(iVar.f2448d, 5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [E.d] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [E.d] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r8v1, types: [O.n] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [O.n] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [O.n] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void f() {
        d dVar = this.f2444a;
        int i2 = dVar.f;
        if (i2 > 0) {
            Object[] objArr = dVar.f706d;
            int i3 = 0;
            do {
                ((g) objArr[i3]).f();
                i3++;
            } while (i3 < i2);
        }
        ?? E2 = this.f2437b;
        ?? dVar2 = 0;
        while (E2 != 0) {
            if (E2 instanceof i0) {
                ((i0) E2).n();
            } else if ((E2.f & 16) != 0 && (E2 instanceof AbstractC0174i)) {
                n nVar = ((AbstractC0174i) E2).f3207r;
                int i4 = 0;
                while (nVar != null) {
                    if ((nVar.f & 16) != 0) {
                        i4++;
                        if (i4 == 1) {
                            dVar2 = dVar2;
                            E2 = E2;
                            dVar2 = dVar2;
                            E2 = nVar;
                        } else {
                            if (dVar2 == 0) {
                                dVar2 = new d(new n[16]);
                            }
                            if (E2 != 0) {
                                dVar2.b(E2);
                                E2 = 0;
                            }
                            dVar2.b(nVar);
                        }
                    } else {
                        dVar2 = dVar2;
                        E2 = E2;
                    }
                    nVar = nVar.f1550i;
                    dVar2 = dVar2;
                    E2 = E2;
                }
                if (i4 == 1) {
                    dVar2 = dVar2;
                    E2 = E2;
                } else {
                    dVar2 = dVar2;
                    E2 = E2;
                }
            }
            E2 = a.e(dVar2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0010  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [O.n] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [O.n] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [E.d] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [E.d] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final boolean g(t tVar) {
        d dVar;
        int i2;
        o oVar = this.f2439d;
        boolean z2 = true;
        if (oVar.c() == 0) {
            z2 = false;
        } else {
            n nVar = this.f2437b;
            if (nVar.f1557p) {
                i iVar = this.f;
                i.b(iVar);
                X x2 = this.f2440e;
                i.b(x2);
                long j2 = x2.f;
                ?? E2 = nVar;
                ?? dVar2 = 0;
                while (E2 != 0) {
                    if (E2 instanceof i0) {
                        ((i0) E2).J(iVar, j.f, j2);
                    } else if ((E2.f & 16) != 0 && (E2 instanceof AbstractC0174i)) {
                        n nVar2 = ((AbstractC0174i) E2).f3207r;
                        int i3 = 0;
                        while (nVar2 != null) {
                            if ((nVar2.f & 16) != 0) {
                                i3++;
                                if (i3 == 1) {
                                    E2 = E2;
                                    dVar2 = dVar2;
                                    dVar2 = dVar2;
                                    E2 = nVar2;
                                } else {
                                    if (dVar2 == 0) {
                                        dVar2 = new d(new n[16]);
                                    }
                                    if (E2 != 0) {
                                        dVar2.b(E2);
                                        E2 = 0;
                                    }
                                    dVar2.b(nVar2);
                                }
                            } else {
                                E2 = E2;
                                dVar2 = dVar2;
                            }
                            nVar2 = nVar2.f1550i;
                            E2 = E2;
                            dVar2 = dVar2;
                        }
                        if (i3 == 1) {
                            E2 = E2;
                            dVar2 = dVar2;
                        } else {
                            E2 = E2;
                            dVar2 = dVar2;
                        }
                    }
                    E2 = a.e(dVar2);
                }
                if (nVar.f1557p && (i2 = (dVar = this.f2444a).f) > 0) {
                    Object[] objArr = dVar.f706d;
                    int i4 = 0;
                    do {
                        ((g) objArr[i4]).g(tVar);
                        i4++;
                    } while (i4 < i2);
                }
            } else {
                z2 = false;
            }
        }
        c(tVar);
        int i5 = oVar.f2974g;
        Object[] objArr2 = oVar.f;
        for (int i6 = 0; i6 < i5; i6++) {
            objArr2[i6] = null;
        }
        oVar.f2974g = 0;
        oVar.f2972d = false;
        this.f2440e = null;
        return z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [O.n] */
    /* JADX WARN: Type inference failed for: r0v5, types: [O.n] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [O.n] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [E.d] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [E.d] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [O.n] */
    /* JADX WARN: Type inference failed for: r7v10, types: [O.n] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [E.d] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [E.d] */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final boolean h(t tVar, boolean z2) {
        d dVar;
        int i2;
        if (this.f2439d.c() == 0) {
            return false;
        }
        ?? E2 = this.f2437b;
        if (!E2.f1557p) {
            return false;
        }
        i iVar = this.f;
        i.b(iVar);
        X x2 = this.f2440e;
        i.b(x2);
        long j2 = x2.f;
        ?? E3 = E2;
        ?? dVar2 = 0;
        while (E3 != 0) {
            if (E3 instanceof i0) {
                ((i0) E3).J(iVar, j.f2449d, j2);
            } else if ((E3.f & 16) != 0 && (E3 instanceof AbstractC0174i)) {
                n nVar = ((AbstractC0174i) E3).f3207r;
                int i3 = 0;
                while (nVar != null) {
                    if ((nVar.f & 16) != 0) {
                        i3++;
                        if (i3 == 1) {
                            E3 = E3;
                            dVar2 = dVar2;
                            dVar2 = dVar2;
                            E3 = nVar;
                        } else {
                            if (dVar2 == 0) {
                                dVar2 = new d(new n[16]);
                            }
                            if (E3 != 0) {
                                dVar2.b(E3);
                                E3 = 0;
                            }
                            dVar2.b(nVar);
                        }
                    } else {
                        E3 = E3;
                        dVar2 = dVar2;
                    }
                    nVar = nVar.f1550i;
                    E3 = E3;
                    dVar2 = dVar2;
                }
                if (i3 == 1) {
                    E3 = E3;
                    dVar2 = dVar2;
                } else {
                    E3 = E3;
                    dVar2 = dVar2;
                }
            }
            E3 = a.e(dVar2);
        }
        if (E2.f1557p && (i2 = (dVar = this.f2444a).f) > 0) {
            Object[] objArr = dVar.f706d;
            int i4 = 0;
            do {
                g gVar = (g) objArr[i4];
                i.b(this.f2440e);
                gVar.h(tVar, z2);
                i4++;
            } while (i4 < i2);
        }
        if (E2.f1557p) {
            ?? dVar3 = 0;
            while (E2 != 0) {
                if (E2 instanceof i0) {
                    ((i0) E2).J(iVar, j.f2450e, j2);
                } else if ((E2.f & 16) != 0 && (E2 instanceof AbstractC0174i)) {
                    n nVar2 = ((AbstractC0174i) E2).f3207r;
                    int i5 = 0;
                    while (nVar2 != null) {
                        if ((nVar2.f & 16) != 0) {
                            i5++;
                            if (i5 == 1) {
                                E2 = E2;
                                dVar3 = dVar3;
                                dVar3 = dVar3;
                                E2 = nVar2;
                            } else {
                                if (dVar3 == 0) {
                                    dVar3 = new d(new n[16]);
                                }
                                if (E2 != 0) {
                                    dVar3.b(E2);
                                    E2 = 0;
                                }
                                dVar3.b(nVar2);
                            }
                        } else {
                            E2 = E2;
                            dVar3 = dVar3;
                        }
                        nVar2 = nVar2.f1550i;
                        E2 = E2;
                        dVar3 = dVar3;
                    }
                    if (i5 == 1) {
                        E2 = E2;
                        dVar3 = dVar3;
                    } else {
                        E2 = E2;
                        dVar3 = dVar3;
                    }
                }
                E2 = a.e(dVar3);
            }
        }
        return true;
    }

    public final void i(long j2, z zVar) {
        m mVar = this.f2438c;
        int i2 = 0;
        if (mVar.b(j2)) {
            Object[] objArr = zVar.f3020a;
            int i3 = zVar.f3021b;
            int i4 = 0;
            while (true) {
                if (i4 >= i3) {
                    i4 = -1;
                    break;
                } else if (equals(objArr[i4])) {
                    break;
                } else {
                    i4++;
                }
            }
            if (!(i4 >= 0)) {
                int i5 = mVar.f902a;
                for (int i6 = 0; i6 < i5; i6++) {
                    if (j2 == ((long[]) mVar.f903b)[i6]) {
                        mVar.c(i6);
                        break;
                    }
                }
                o oVar = this.f2439d;
                int iB = p026k.a.b(oVar.f2973e, oVar.f2974g, j2);
                if (iB >= 0) {
                    Object[] objArr2 = oVar.f;
                    Object obj = objArr2[iB];
                    Object obj2 = p.f2975a;
                    if (obj != obj2) {
                        objArr2[iB] = obj2;
                        oVar.f2972d = true;
                    }
                }
            }
        }
        d dVar = this.f2444a;
        int i7 = dVar.f;
        if (i7 > 0) {
            Object[] objArr3 = dVar.f706d;
            do {
                ((g) objArr3[i2]).i(j2, zVar);
                i2++;
            } while (i2 < i7);
        }
    }

    public final String toString() {
        return "Node(pointerInputFilter=" + this.f2437b + ", children=" + this.f2444a + ", pointerIds=" + this.f2438c + ')';
    }
}
