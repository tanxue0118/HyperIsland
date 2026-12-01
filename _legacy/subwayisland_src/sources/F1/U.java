package F1;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class U extends Z {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f791h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f792i;

    public /* synthetic */ U(int i2, Object obj) {
        this.f791h = i2;
        this.f792i = obj;
    }

    @Override // v1.c
    public final /* bridge */ /* synthetic */ Object j(Object obj) throws IllegalAccessException, InvocationTargetException {
        switch (this.f791h) {
            case 0:
                p((Throwable) obj);
                break;
            case 1:
                p((Throwable) obj);
                break;
            default:
                p((Throwable) obj);
                break;
        }
        return p025j1.l.f3281a;
    }

    @Override // F1.Z
    public final void p(Throwable th) throws IllegalAccessException, InvocationTargetException {
        switch (this.f791h) {
            case 0:
                ((v1.c) this.f792i).j(th);
                break;
            case 1:
                Object objQ = o().Q();
                boolean z2 = objQ instanceof C0066m;
                a0 a0Var = (a0) this.f792i;
                if (!z2) {
                    a0Var.e(AbstractC0077y.t(objQ));
                } else {
                    a0Var.e(p000a.a.k(((C0066m) objQ).f830a));
                }
                break;
            default:
                ((C0059f) this.f792i).e(p025j1.l.f3281a);
                break;
        }
    }
}
