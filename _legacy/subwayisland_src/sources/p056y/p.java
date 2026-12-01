package p056y;

import C.C0005c0;
import C.C0006d;
import C.C0029o0;
import F1.AbstractC0077y;
import F1.C0064k;
import F1.C0066m;
import F1.G;
import F1.Q;
import F1.U;
import F1.a0;
import U.c;
import o1.a;
import p025j1.l;
import p030m.AbstractC0246e;
import p030m.C0245d;
import p033n.AbstractC0278w;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f5447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Float f5450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f5451e;
    public final C0245d f = AbstractC0246e.a(0.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0245d f5452g = AbstractC0246e.a(0.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0245d f5453h = AbstractC0246e.a(0.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0064k f5454i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0029o0 f5455j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0029o0 f5456k;

    public p(c cVar, float f, boolean z2) {
        this.f5447a = cVar;
        this.f5448b = f;
        this.f5449c = z2;
        C0064k c0064k = new C0064k(true);
        c0064k.T(null);
        this.f5454i = c0064k;
        Boolean bool = Boolean.FALSE;
        C0005c0 c0005c0 = C0005c0.f448i;
        this.f5455j = C0006d.E(bool, c0005c0);
        this.f5456k = C0006d.E(bool, c0005c0);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(p1.c cVar) throws Throwable {
        i iVar;
        Object objT;
        Object objC;
        if (cVar instanceof i) {
            iVar = (i) cVar;
            int i2 = iVar.f5434j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iVar.f5434j = i2 - Integer.MIN_VALUE;
            } else {
                iVar = new i(this, cVar);
            }
        } else {
            iVar = new i(this, cVar);
        }
        Object obj = iVar.f5432h;
        a aVar = a.f4158d;
        int i3 = iVar.f5434j;
        l lVar = l.f3281a;
        if (i3 != 0) {
            if (i3 == 1) {
                this = iVar.f5431g;
                p000a.a.V(obj);
            } else if (i3 == 2) {
                this = iVar.f5431g;
                p000a.a.V(obj);
                iVar.f5431g = null;
                iVar.f5434j = 3;
                this.getClass();
                objC = AbstractC0077y.c(new o(this, null), iVar);
                if (objC != aVar) {
                    objC = lVar;
                }
                if (objC == aVar) {
                    return aVar;
                }
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p000a.a.V(obj);
            }
            return lVar;
        }
        p000a.a.V(obj);
        iVar.f5431g = this;
        iVar.f5434j = 1;
        Object objC2 = AbstractC0077y.c(new m(this, null), iVar);
        if (objC2 != aVar) {
            objC2 = lVar;
        }
        if (objC2 == aVar) {
            return aVar;
        }
        this.f5455j.setValue(Boolean.TRUE);
        iVar.f5431g = this;
        iVar.f5434j = 2;
        while (true) {
            C0064k c0064k = this.f5454i;
            Object objQ = c0064k.Q();
            if (!(objQ instanceof Q)) {
                if (!(objQ instanceof C0066m)) {
                    objT = AbstractC0077y.t(objQ);
                    break;
                }
                throw ((C0066m) objQ).f830a;
            }
            if (c0064k.b0(objQ) >= 0) {
                a0 a0Var = new a0(AbstractC0278w.k(iVar), c0064k);
                a0Var.r();
                a0Var.t(new G(0, c0064k.c(false, true, new U(1, a0Var))));
                objT = a0Var.p();
                break;
            }
        }
        if (objT == aVar) {
            return aVar;
        }
        iVar.f5431g = null;
        iVar.f5434j = 3;
        this.getClass();
        objC = AbstractC0077y.c(new o(this, null), iVar);
        if (objC != aVar) {
            objC = lVar;
        }
        if (objC == aVar) {
            return aVar;
        }
        return lVar;
    }
}
