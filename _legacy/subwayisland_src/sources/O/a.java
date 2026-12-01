package O;

import C.C0;
import C.r;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f1519a = new d(-1.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f1520b = new d(1.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final StackTraceElement[] f1521c = new StackTraceElement[0];

    public static final boolean a(Object obj, Object obj2) {
        return obj.getClass() == obj2.getClass();
    }

    public static o b(o oVar, v1.f fVar) {
        return oVar.d(new j(fVar));
    }

    public static final o c(r rVar, o oVar) {
        if (oVar.c(k.f1544e)) {
            return oVar;
        }
        rVar.M(1219399079, null, 0, null);
        o oVar2 = (o) oVar.a(l.f1545a, new C0(5, rVar));
        rVar.q(false);
        return oVar2;
    }

    public static final o d(r rVar, o oVar) {
        rVar.Q(439770924);
        o oVarC = c(rVar, oVar);
        rVar.q(false);
        return oVarC;
    }
}
