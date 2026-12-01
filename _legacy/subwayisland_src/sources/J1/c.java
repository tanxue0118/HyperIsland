package J1;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p035n1.d[] f1233a = new p035n1.d[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final K1.u f1234b = new K1.u("NULL", 0);

    public static final Object a(p035n1.i iVar, Object obj, Object obj2, v1.e eVar, p035n1.d dVar) {
        Object objM = K1.a.m(iVar, obj2);
        try {
            x xVar = new x(dVar, iVar);
            w1.w.d(2, eVar);
            return eVar.g(obj, xVar);
        } finally {
            K1.a.g(iVar, objM);
        }
    }
}
