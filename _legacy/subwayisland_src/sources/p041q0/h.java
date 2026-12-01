package p041q0;

import C.AbstractC0026n;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p025j1.c;
import p027k0.P;
import w1.i;
import x1.a;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Iterable, a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f4542d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4543e;
    public boolean f;

    public final boolean a(r rVar) {
        return this.f4542d.containsKey(rVar);
    }

    public final Object b(r rVar) {
        Object obj = this.f4542d.get(rVar);
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Key not present: " + rVar + " - consider getOrElse or getOrNull");
    }

    public final void c(r rVar, Object obj) {
        boolean z2 = obj instanceof a;
        LinkedHashMap linkedHashMap = this.f4542d;
        if (!z2 || !linkedHashMap.containsKey(rVar)) {
            linkedHashMap.put(rVar, obj);
            return;
        }
        Object obj2 = linkedHashMap.get(rVar);
        i.c(obj2, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
        a aVar = (a) obj2;
        a aVar2 = (a) obj;
        String str = aVar2.f4507a;
        if (str == null) {
            str = aVar.f4507a;
        }
        c cVar = aVar2.f4508b;
        if (cVar == null) {
            cVar = aVar.f4508b;
        }
        linkedHashMap.put(rVar, new a(str, cVar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return i.a(this.f4542d, hVar.f4542d) && this.f4543e == hVar.f4543e && this.f == hVar.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + AbstractC0026n.c(this.f4542d.hashCode() * 31, 31, this.f4543e);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f4542d.entrySet().iterator();
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.f4543e) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.f) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        for (Map.Entry entry : this.f4542d.entrySet()) {
            r rVar = (r) entry.getKey();
            Object value = entry.getValue();
            sb.append(str);
            sb.append(rVar.f4597a);
            sb.append(" : ");
            sb.append(value);
            str = ", ";
        }
        return P.r(this) + "{ " + ((Object) sb) + " }";
    }
}
