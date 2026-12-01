package E1;

import M.C;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class d extends p028k1.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f750d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f751e;

    public d(List list) {
        this.f751e = list;
    }

    @Override // p028k1.a
    public final int a() {
        switch (this.f750d) {
            case 0:
                return ((e) this.f751e).f752a.groupCount() + 1;
            default:
                return ((List) this.f751e).size();
        }
    }

    @Override // p028k1.a, java.util.Collection, java.util.List
    public /* bridge */ boolean contains(Object obj) {
        switch (this.f750d) {
            case 0:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.List
    public final Object get(int i2) {
        switch (this.f750d) {
            case 0:
                String strGroup = ((e) this.f751e).f752a.group(i2);
                return strGroup == null ? "" : strGroup;
            default:
                if (i2 >= 0 && i2 <= p028k1.m.X(this)) {
                    return ((List) this.f751e).get(p028k1.m.X(this) - i2);
                }
                throw new IndexOutOfBoundsException("Element index " + i2 + " must be in range [" + new B1.d(0, p028k1.m.X(this), 1) + "].");
        }
    }

    @Override // p028k1.e, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.f750d) {
            case 0:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // p028k1.e, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        switch (this.f750d) {
            case 1:
                return new C(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // p028k1.e, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.f750d) {
            case 0:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // p028k1.e, java.util.List
    public ListIterator listIterator() {
        switch (this.f750d) {
            case 1:
                return new C(this, 0);
            default:
                return super.listIterator();
        }
    }

    public d(e eVar) {
        this.f751e = eVar;
    }

    @Override // p028k1.e, java.util.List
    public ListIterator listIterator(int i2) {
        switch (this.f750d) {
            case 1:
                return new C(this, i2);
            default:
                return super.listIterator(i2);
        }
    }
}
