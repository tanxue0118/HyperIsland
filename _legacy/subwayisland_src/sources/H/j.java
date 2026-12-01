package H;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j extends p028k1.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f900e;

    public /* synthetic */ j(c cVar, int i2) {
        this.f899d = i2;
        this.f900e = cVar;
    }

    @Override // p028k1.a
    public final int a() {
        switch (this.f899d) {
            case 0:
                c cVar = this.f900e;
                cVar.getClass();
                return cVar.f888e;
            default:
                c cVar2 = this.f900e;
                cVar2.getClass();
                return cVar2.f888e;
        }
    }

    @Override // p028k1.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        Map.Entry entry;
        switch (this.f899d) {
            case 0:
                if (!(obj instanceof Map.Entry) || (entry = (Map.Entry) obj) == null) {
                    return false;
                }
                Object key = entry.getKey();
                c cVar = this.f900e;
                Object obj2 = cVar.get(key);
                if (obj2 != null) {
                    return obj2.equals(entry.getValue());
                }
                return entry.getValue() == null && cVar.containsKey(entry.getKey());
            default:
                return this.f900e.containsKey(obj);
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f899d) {
            case 0:
                c cVar = this.f900e;
                o[] oVarArr = new o[8];
                for (int i2 = 0; i2 < 8; i2++) {
                    oVarArr[i2] = new p(0);
                }
                return new k(cVar.f887d, oVarArr);
            default:
                c cVar2 = this.f900e;
                o[] oVarArr2 = new o[8];
                for (int i3 = 0; i3 < 8; i3++) {
                    oVarArr2[i3] = new p(1);
                }
                return new k(cVar2.f887d, oVarArr2);
        }
    }
}
