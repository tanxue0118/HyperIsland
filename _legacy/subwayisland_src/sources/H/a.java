package H;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a implements Map.Entry, x1.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f885e;

    public a(Object obj, Object obj2) {
        this.f884d = obj;
        this.f885e = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
        return entry != null && w1.i.a(entry.getKey(), this.f884d) && w1.i.a(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f884d;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f885e;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f884d;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f884d);
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
