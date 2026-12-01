package O;

/* JADX INFO: loaded from: classes.dex */
public interface o {
    Object a(Object obj, v1.e eVar);

    boolean c(v1.c cVar);

    default o d(o oVar) {
        return oVar == l.f1545a ? this : new i(this, oVar);
    }
}
