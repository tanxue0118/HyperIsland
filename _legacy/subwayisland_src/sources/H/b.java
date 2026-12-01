package H;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {
    public final g f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f886g;

    public b(g gVar, Object obj, Object obj2) {
        super(obj, obj2);
        this.f = gVar;
        this.f886g = obj2;
    }

    @Override // H.a, java.util.Map.Entry
    public final Object getValue() {
        return this.f886g;
    }

    @Override // H.a, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f886g;
        this.f886g = obj;
        e eVar = this.f.f897d;
        K.c cVar = eVar.f891g;
        Object obj3 = this.f884d;
        if (cVar.containsKey(obj3)) {
            boolean z2 = eVar.f;
            if (!z2) {
                cVar.put(obj3, obj);
            } else {
                if (!z2) {
                    throw new NoSuchElementException();
                }
                o oVar = eVar.f889d[eVar.f890e];
                Object obj4 = oVar.f909d[oVar.f];
                cVar.put(obj3, obj);
                eVar.c(obj4 != null ? obj4.hashCode() : 0, cVar.f1290e, obj4, 0);
            }
            eVar.f894j = cVar.f1291g;
        }
        return obj2;
    }
}
