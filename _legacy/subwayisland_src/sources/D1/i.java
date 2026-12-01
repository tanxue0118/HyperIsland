package D1;

import C.C0034r0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p028k1.t;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends j {
    public static g W(g gVar) {
        return gVar instanceof a ? gVar : new a(gVar);
    }

    public static Object X(d dVar) {
        c cVar = new c(dVar);
        if (cVar.hasNext()) {
            return cVar.next();
        }
        return null;
    }

    public static g Y(Object obj, v1.c cVar) {
        return obj == null ? b.f680a : new f(new C0034r0(3, obj), cVar);
    }

    public static d Z(g gVar, v1.c cVar) {
        return new d(new f(gVar, cVar), false, m.f);
    }

    public static List a0(g gVar) {
        Iterator it = gVar.iterator();
        if (!it.hasNext()) {
            return t.f3712d;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return p004b0.c.L(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
