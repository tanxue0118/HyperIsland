package I1;

import F1.C0059f;

/* JADX INFO: loaded from: classes.dex */
public final class t implements F1.F {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v f1180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f1181e;
    public final Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0059f f1182g;

    public t(v vVar, long j2, Object obj, C0059f c0059f) {
        this.f1180d = vVar;
        this.f1181e = j2;
        this.f = obj;
        this.f1182g = c0059f;
    }

    @Override // F1.F
    public final void a() {
        v vVar = this.f1180d;
        synchronized (vVar) {
            if (this.f1181e < vVar.o()) {
                return;
            }
            Object[] objArr = vVar.f1193k;
            w1.i.b(objArr);
            long j2 = this.f1181e;
            if (objArr[((int) j2) & (objArr.length - 1)] != this) {
                return;
            }
            w.a(objArr, j2, w.f1198a);
            vVar.i();
        }
    }
}
