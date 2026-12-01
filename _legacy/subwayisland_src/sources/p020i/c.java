package p020i;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Map.Entry {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f2903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f2904e;
    public c f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f2905g;

    public c(Object obj, Object obj2) {
        this.f2903d = obj;
        this.f2904e = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f2903d.equals(cVar.f2903d) && this.f2904e.equals(cVar.f2904e);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f2903d;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f2904e;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f2904e.hashCode() ^ this.f2903d.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f2903d + "=" + this.f2904e;
    }
}
