package L;

import A0.o;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import p027k0.C0217n;
import p028k1.w;

/* JADX INFO: loaded from: classes.dex */
public final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f1357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1358b;

    public e(LinkedHashMap linkedHashMap) {
        this.f1357a = linkedHashMap != null ? new LinkedHashMap(linkedHashMap) : new LinkedHashMap();
        this.f1358b = new LinkedHashMap();
    }

    @Override // L.d
    public final Object a(String str) {
        LinkedHashMap linkedHashMap = this.f1357a;
        List list = (List) linkedHashMap.remove(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1) {
            linkedHashMap.put(str, list.subList(1, list.size()));
        }
        return list.get(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // L.d
    public final c b(String str, v1.a aVar) {
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (!w.E(str.charAt(i2))) {
                LinkedHashMap linkedHashMap = this.f1358b;
                Object arrayList = linkedHashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(str, arrayList);
                }
                ((List) arrayList).add(aVar);
                o oVar = new o();
                oVar.f40a = this;
                oVar.f41b = str;
                oVar.f42c = (w1.j) aVar;
                return oVar;
            }
        }
        throw new IllegalArgumentException("Registered key is empty or blank");
    }

    @Override // L.d
    public final boolean c(Object obj) {
        return ((Boolean) C0217n.f3562j.j(obj)).booleanValue();
    }
}
