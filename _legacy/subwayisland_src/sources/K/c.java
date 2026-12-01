package K;

import C.AbstractC0040u0;
import C.a1;
import H.n;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class c extends AbstractMap implements Map, x1.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public J.b f1289d = new J.b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public n f1290e;
    public Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1291g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1292h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d f1293i;

    public c(d dVar) {
        this.f1290e = dVar.f887d;
        this.f1292h = dVar.f888e;
        this.f1293i = dVar;
    }

    public final d a() {
        n nVar = this.f1290e;
        d dVar = this.f1293i;
        if (nVar != dVar.f887d) {
            this.f1289d = new J.b();
            dVar = new d(this.f1290e, this.f1292h);
        }
        this.f1293i = dVar;
        return dVar;
    }

    public final boolean b(Object obj) {
        return this.f1290e.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    public final Object c(Object obj) {
        return this.f1290e.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f1290e = n.f904e;
        e(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC0040u0) {
            return b((AbstractC0040u0) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof a1) {
            return super.containsValue((a1) obj);
        }
        return false;
    }

    public final Object d(Object obj) {
        this.f = null;
        n nVarN = this.f1290e.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (nVarN == null) {
            nVarN = n.f904e;
        }
        this.f1290e = nVarN;
        return this.f;
    }

    public final void e(int i2) {
        this.f1292h = i2;
        this.f1291g++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new H.f(0, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof AbstractC0040u0) {
            return (a1) c((AbstractC0040u0) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof AbstractC0040u0) ? obj2 : (a1) super.getOrDefault((AbstractC0040u0) obj, (a1) obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new H.f(1, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f = null;
        this.f1290e = this.f1290e.l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        H.c cVarA = null;
        H.c cVar = map instanceof H.c ? (H.c) map : null;
        if (cVar == null) {
            c cVar2 = map instanceof c ? (c) map : null;
            if (cVar2 != null) {
                cVarA = cVar2.a();
            }
        } else {
            cVarA = cVar;
        }
        if (cVarA == null) {
            super.putAll(map);
            return;
        }
        J.a aVar = new J.a();
        aVar.f1208a = 0;
        int i2 = this.f1292h;
        n nVar = this.f1290e;
        n nVar2 = cVarA.f887d;
        i.c(nVar2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.f1290e = nVar.m(nVar2, 0, aVar, this);
        int i3 = (cVarA.f888e + i2) - aVar.f1208a;
        if (i2 != i3) {
            e(i3);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i2 = this.f1292h;
        n nVarO = this.f1290e.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (nVarO == null) {
            nVarO = n.f904e;
        }
        this.f1290e = nVarO;
        return i2 != this.f1292h;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f1292h;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new H.i(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof AbstractC0040u0) {
            return (a1) d((AbstractC0040u0) obj);
        }
        return null;
    }
}
