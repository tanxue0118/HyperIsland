package I0;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class h extends w1.j implements v1.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1061e;
    public final /* synthetic */ x f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(x xVar, int i2) {
        super(1);
        this.f1061e = i2;
        this.f = xVar;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f1061e) {
            case 0:
                p018h0.j jVarK = ((p018h0.j) obj).K();
                w1.i.b(jVarK);
                this.f.k(jVarK);
                break;
            case 1:
                E0.i iVar = new E0.i(((E0.i) obj).f731a);
                x xVar = this.f;
                xVar.m1setPopupContentSizefhxjrPA(iVar);
                xVar.l();
                break;
            default:
                v1.a aVar = (v1.a) obj;
                x xVar2 = this.f;
                Handler handler = xVar2.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    aVar.d();
                } else {
                    Handler handler2 = xVar2.getHandler();
                    if (handler2 != null) {
                        handler2.post(new v(aVar, 0));
                    }
                }
                break;
        }
        return p025j1.l.f3281a;
    }
}
