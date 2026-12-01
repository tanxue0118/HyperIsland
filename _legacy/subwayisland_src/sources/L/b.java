package L;

import A0.o;
import C.C0005c0;
import C.C0034r0;
import C.H0;
import M.q;

/* JADX INFO: loaded from: classes.dex */
public final class b implements H0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f1351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f1352e;
    public String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f1353g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object[] f1354h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f1355i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0034r0 f1356j = new C0034r0(5, this);

    public b(h hVar, d dVar, String str, Object obj, Object[] objArr) {
        this.f1351d = hVar;
        this.f1352e = dVar;
        this.f = str;
        this.f1353g = obj;
        this.f1354h = objArr;
    }

    @Override // C.H0
    public final void a() {
        c cVar = this.f1355i;
        if (cVar != null) {
            ((o) cVar).s();
        }
    }

    @Override // C.H0
    public final void b() {
        c();
    }

    public final void c() {
        String strB;
        d dVar = this.f1352e;
        if (this.f1355i != null) {
            throw new IllegalArgumentException(("entry(" + this.f1355i + ") is not null").toString());
        }
        if (dVar != null) {
            C0034r0 c0034r0 = this.f1356j;
            Object objD = c0034r0.d();
            if (objD == null || dVar.c(objD)) {
                this.f1355i = dVar.b(this.f, c0034r0);
                return;
            }
            if (objD instanceof q) {
                q qVar = (q) objD;
                if (qVar.d() == C0005c0.f || qVar.d() == C0005c0.f448i || qVar.d() == C0005c0.f446g) {
                    strB = "MutableState containing " + qVar.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    strB = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                strB = p004b0.c.B(objD);
            }
            throw new IllegalArgumentException(strB);
        }
    }

    @Override // C.H0
    public final void d() {
        c cVar = this.f1355i;
        if (cVar != null) {
            ((o) cVar).s();
        }
    }
}
