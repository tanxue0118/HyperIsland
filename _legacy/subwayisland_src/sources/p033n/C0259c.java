package p033n;

import C.C0043w;
import F1.AbstractC0077y;
import F1.InterfaceC0075w;
import O.n;
import android.view.ViewGroup;
import android.view.ViewParent;
import o1.a;
import p004b0.c;
import p024j0.AbstractC0174i;
import p024j0.C0190z;
import p024j0.l0;
import p024j0.n0;
import p025j1.l;
import p035n1.d;
import p038p.C0282a;
import p038p.S;
import p040q.k;
import p1.i;
import v1.e;

/* JADX INFO: renamed from: n.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0259c extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k f3952h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3953i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0281z f3954j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f3955k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p040q.i f3956l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0259c(C0281z c0281z, long j2, p040q.i iVar, d dVar) {
        super(2, dVar);
        this.f3954j = c0281z;
        this.f3955k = j2;
        this.f3956l = iVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new C0259c(this.f3954j, this.f3955k, this.f3956l, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0259c) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:75:0x00eb  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15, types: [O.n] */
    /* JADX WARN: Type inference failed for: r10v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [O.n] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [E.d] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [E.d] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v6 */
    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        boolean z2;
        boolean z3;
        C0043w c0043w;
        boolean z4;
        k kVar;
        a aVar = a.f4158d;
        int i2 = this.f3953i;
        C0281z c0281z = this.f3954j;
        if (i2 != 0) {
            if (i2 == 1) {
                p000a.a.V(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kVar = this.f3952h;
                p000a.a.V(obj);
            }
            c0281z.f4072C = kVar;
            return l.f3281a;
        }
        p000a.a.V(obj);
        C0282a c0282a = S.f4246r;
        n nVar = c0281z.f1546d;
        if (!nVar.f1557p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        n nVar2 = nVar.f1549h;
        C0190z c0190zL = p000a.a.L(c0281z);
        boolean z5 = false;
        loop0: while (c0190zL != null) {
            if ((((n) c0190zL.f3271z.f).f1548g & 262144) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f & 262144) != 0) {
                        ?? E2 = nVar2;
                        ?? dVar = 0;
                        while (E2 != 0) {
                            if (E2 instanceof n0) {
                                n0 n0Var = (n0) E2;
                                if (c0282a.equals(n0Var.M())) {
                                    z5 = z5 || ((S) n0Var).f4247q;
                                    z4 = !z5;
                                } else {
                                    z4 = true;
                                }
                                if (!z4) {
                                    break loop0;
                                }
                            } else if ((E2.f & 262144) != 0 && (E2 instanceof AbstractC0174i)) {
                                n nVar3 = ((AbstractC0174i) E2).f3207r;
                                int i3 = 0;
                                while (nVar3 != null) {
                                    if ((nVar3.f & 262144) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            E2 = E2;
                                            dVar = dVar;
                                            dVar = dVar;
                                            E2 = nVar3;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new E.d(new n[16]);
                                            }
                                            if (E2 != 0) {
                                                dVar.b(E2);
                                                E2 = 0;
                                            }
                                            dVar.b(nVar3);
                                        }
                                    } else {
                                        E2 = E2;
                                        dVar = dVar;
                                    }
                                    nVar3 = nVar3.f1550i;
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
                            E2 = p000a.a.e(dVar);
                        }
                    }
                    nVar2 = nVar2.f1549h;
                }
            }
            c0190zL = c0190zL.q();
            nVar2 = (c0190zL == null || (c0043w = c0190zL.f3271z) == null) ? null : (l0) c0043w.f551e;
        }
        if (z5) {
            z2 = true;
        } else {
            int i4 = A.f3876b;
            ViewParent parent = c.O(c0281z).getParent();
            while (true) {
                if (parent == null || !(parent instanceof ViewGroup)) {
                    z3 = false;
                    break;
                }
                ViewGroup viewGroup = (ViewGroup) parent;
                if (viewGroup.shouldDelayChildPressedState()) {
                    z3 = true;
                    break;
                }
                parent = viewGroup.getParent();
            }
            if (z3) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (z2) {
            long j2 = A.f3875a;
            this.f3953i = 1;
            if (AbstractC0077y.d(j2, this) == aVar) {
                return aVar;
            }
        }
        k kVar2 = new k(this.f3955k);
        this.f3952h = kVar2;
        this.f3953i = 2;
        if (this.f3956l.a(kVar2, this) == aVar) {
            return aVar;
        }
        kVar = kVar2;
        c0281z.f4072C = kVar;
        return l.f3281a;
    }
}
