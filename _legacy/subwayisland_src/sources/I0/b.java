package I0;

import C.N;
import androidx.lifecycle.H;
import p027k0.C0216m0;
import p027k0.f1;
import p054x.W;

/* JADX INFO: loaded from: classes.dex */
public final class b implements N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1044b;

    public /* synthetic */ b(int i2, Object obj) {
        this.f1043a = i2;
        this.f1044b = obj;
    }

    @Override // C.N
    public final void a() {
        switch (this.f1043a) {
            case 0:
                x xVar = (x) this.f1044b;
                f1 f1Var = xVar.f;
                if (f1Var != null) {
                    f1Var.e();
                }
                xVar.f = null;
                xVar.requestLayout();
                H.c(xVar, null);
                xVar.f1097q.removeViewImmediate(xVar);
                break;
            case 1:
                ((C0216m0) this.f1044b).f3557a.d();
                break;
            default:
                W w2 = (W) this.f1044b;
                w2.i();
                w2.f5241i.setValue(Boolean.FALSE);
                break;
        }
    }
}
