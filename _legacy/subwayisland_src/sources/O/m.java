package O;

/* JADX INFO: loaded from: classes.dex */
public interface m extends o {
    @Override // O.o
    default Object a(Object obj, v1.e eVar) {
        return eVar.g(obj, this);
    }

    @Override // O.o
    default boolean c(v1.c cVar) {
        return ((Boolean) cVar.j(this)).booleanValue();
    }
}
