package p027k0;

import C.C0006d;
import C.D0;
import C.F0;
import C.G0;
import F1.AbstractC0077y;
import F1.InterfaceC0075w;
import F1.V;
import F1.l0;
import I1.E;
import android.view.View;
import o1.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;
import w1.t;

/* JADX INFO: loaded from: classes.dex */
public final class X0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3451h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f3452i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ t f3453j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ G0 f3454k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.t f3455l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Y0 f3456m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ View f3457n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X0(t tVar, G0 g0, androidx.lifecycle.t tVar2, Y0 y1, View view, d dVar) {
        super(2, dVar);
        this.f3453j = tVar;
        this.f3454k = g0;
        this.f3455l = tVar2;
        this.f3456m = y1;
        this.f3457n = view;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        X0 x2 = new X0(this.f3453j, this.f3454k, this.f3455l, this.f3456m, this.f3457n, dVar);
        x2.f3452i = obj;
        return x2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((X0) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0092  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a5  */
    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        V v2;
        l0 l0VarO;
        a aVar = a.f4158d;
        int i2 = this.f3451h;
        androidx.lifecycle.t tVar = this.f3455l;
        l lVar = l.f3281a;
        Y0 y1 = this.f3456m;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v2 = (V) this.f3452i;
            try {
                p000a.a.V(obj);
                if (v2 != null) {
                    v2.a(null);
                }
                tVar.a().f(y1);
                return lVar;
            } catch (Throwable th) {
                th = th;
                if (v2 != null) {
                    v2.a(null);
                }
                tVar.a().f(y1);
                throw th;
            }
        }
        p000a.a.V(obj);
        InterfaceC0075w interfaceC0075w = (InterfaceC0075w) this.f3452i;
        try {
            C0233v0 c0233v0 = (C0233v0) this.f3453j.f5165d;
            if (c0233v0 != null) {
                E eA = b1.a(this.f3457n.getContext().getApplicationContext());
                try {
                    c0233v0.f3610d.g(((Number) eA.getValue()).floatValue());
                    l0VarO = AbstractC0077y.o(interfaceC0075w, null, 0, new W0(eA, c0233v0, null), 3);
                } catch (Throwable th2) {
                    th = th2;
                    v2 = null;
                    if (v2 != null) {
                        v2.a(null);
                    }
                    tVar.a().f(y1);
                    throw th;
                }
            } else {
                l0VarO = null;
            }
            try {
                G0 g0 = this.f3454k;
                this.f3452i = l0VarO;
                this.f3451h = 1;
                F0 f1 = new F0(g0, null);
                p035n1.i iVar = this.f4494e;
                w1.i.b(iVar);
                Object objV = AbstractC0077y.v(g0.f307a, new D0(g0, f1, C0006d.A(iVar), null), this);
                if (objV != aVar) {
                    objV = lVar;
                }
                if (objV != aVar) {
                    objV = lVar;
                }
                if (objV == aVar) {
                    return aVar;
                }
                v2 = l0VarO;
                if (v2 != null) {
                    v2.a(null);
                }
                tVar.a().f(y1);
                return lVar;
            } catch (Throwable th3) {
                l0 l0Var = l0VarO;
                th = th3;
                v2 = l0Var;
                if (v2 != null) {
                    v2.a(null);
                }
                tVar.a().f(y1);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
