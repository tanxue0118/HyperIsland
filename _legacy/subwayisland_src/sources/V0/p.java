package V0;

import java.util.HashMap;
import java.util.LinkedHashSet;
import w1.w;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f1820e;
    public Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f1821g;

    public p() {
        this.f1816a = 1;
        this.f1820e = new A0.n(0, false);
        this.f = new HashMap(0, 0.75f);
        this.f1821g = new LinkedHashSet();
    }

    public Object a(Object obj) {
        synchronized (((A0.n) this.f1820e)) {
            Object obj2 = ((HashMap) this.f).get(obj);
            if (obj2 == null) {
                this.f1819d++;
                return null;
            }
            ((LinkedHashSet) this.f1821g).remove(obj);
            ((LinkedHashSet) this.f1821g).add(obj);
            this.f1818c++;
            return obj2;
        }
    }

    public Object b(Object obj, Object obj2) {
        Object objPut;
        Object objF0;
        Object obj3;
        if (obj == null || obj2 == null) {
            throw null;
        }
        synchronized (((A0.n) this.f1820e)) {
            try {
                this.f1817b = f() + 1;
                objPut = ((HashMap) this.f).put(obj, obj2);
                if (objPut != null) {
                    this.f1817b = f() - 1;
                }
                if (((LinkedHashSet) this.f1821g).contains(obj)) {
                    ((LinkedHashSet) this.f1821g).remove(obj);
                }
                ((LinkedHashSet) this.f1821g).add(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        while (true) {
            synchronized (((A0.n) this.f1820e)) {
                try {
                    if (f() >= 0 && (!((HashMap) this.f).isEmpty() || f() == 0)) {
                        if (((HashMap) this.f).isEmpty() != ((LinkedHashSet) this.f1821g).isEmpty()) {
                            break;
                        }
                        if (f() <= 16 || ((HashMap) this.f).isEmpty()) {
                            objF0 = null;
                            obj3 = null;
                        } else {
                            objF0 = p028k1.l.f0((LinkedHashSet) this.f1821g);
                            obj3 = ((HashMap) this.f).get(objF0);
                            if (obj3 == null) {
                                throw new IllegalStateException("inconsistent state");
                            }
                            w.c((HashMap) this.f).remove(objF0);
                            LinkedHashSet linkedHashSet = (LinkedHashSet) this.f1821g;
                            w.a(linkedHashSet);
                            linkedHashSet.remove(objF0);
                            int iF = f();
                            w1.i.b(objF0);
                            this.f1817b = iF - 1;
                        }
                    } else {
                        break;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (objF0 == null && obj3 == null) {
                return objPut;
            }
            w1.i.b(objF0);
            w1.i.b(obj3);
        }
        throw new IllegalStateException("map/keySet size inconsistency");
    }

    public Object c(Object obj) {
        Object objRemove;
        synchronized (((A0.n) this.f1820e)) {
            objRemove = ((HashMap) this.f).remove(obj);
            ((LinkedHashSet) this.f1821g).remove(obj);
            if (objRemove != null) {
                this.f1817b = f() - 1;
            }
        }
        return objRemove;
    }

    public void d() {
        this.f1817b = 1;
        this.f = (s) this.f1820e;
        this.f1819d = 0;
    }

    public boolean e() {
        W0.a aVarC = ((s) this.f).f1834b.c();
        int iA = aVarC.a(6);
        return !(iA == 0 || aVarC.f1923b.get(iA + aVarC.f1922a) == 0) || this.f1818c == 65039;
    }

    public int f() {
        int i2;
        synchronized (((A0.n) this.f1820e)) {
            i2 = this.f1817b;
        }
        return i2;
    }

    public String toString() {
        String str;
        switch (this.f1816a) {
            case 1:
                synchronized (((A0.n) this.f1820e)) {
                    try {
                        int i2 = this.f1818c;
                        int i3 = this.f1819d + i2;
                        str = "LruCache[maxSize=16,hits=" + this.f1818c + ",misses=" + this.f1819d + ",hitRate=" + (i3 != 0 ? (i2 * 100) / i3 : 0) + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public p(s sVar) {
        this.f1816a = 0;
        this.f1817b = 1;
        this.f1820e = sVar;
        this.f = sVar;
    }
}
