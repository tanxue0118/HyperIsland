package p023j;

import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import w1.i;

/* JADX INFO: renamed from: j.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0162f extends H implements Map {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0157a f2960g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0159c f2961h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0161e f2962i;

    @Override // java.util.Map
    public final Set entrySet() {
        C0157a c0157a = this.f2960g;
        if (c0157a != null) {
            return c0157a;
        }
        C0157a c0157a2 = new C0157a(this);
        this.f2960g = c0157a2;
        return c0157a2;
    }

    public final boolean i(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean j(Collection collection) {
        int i2 = this.f;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i2 != this.f;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C0159c c0159c = this.f2961h;
        if (c0159c != null) {
            return c0159c;
        }
        C0159c c0159c2 = new C0159c(this);
        this.f2961h = c0159c2;
        return c0159c2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.f;
        int i2 = this.f;
        int[] iArr = this.f2946d;
        if (iArr.length < size) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, size);
            i.d(iArrCopyOf, "copyOf(this, newSize)");
            this.f2946d = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f2947e, size * 2);
            i.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f2947e = objArrCopyOf;
        }
        if (this.f != i2) {
            throw new ConcurrentModificationException();
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        C0161e c0161e = this.f2962i;
        if (c0161e != null) {
            return c0161e;
        }
        C0161e c0161e2 = new C0161e(this);
        this.f2962i = c0161e2;
        return c0161e2;
    }
}
