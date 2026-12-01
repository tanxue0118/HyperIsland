package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p020i.a f2265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EnumC0122o f2266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakReference f2267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2268e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2269g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f2270h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final I1.G f2271i;

    public v(t tVar) {
        new AtomicReference(null);
        this.f2264a = true;
        this.f2265b = new p020i.a();
        EnumC0122o enumC0122o = EnumC0122o.f2257e;
        this.f2266c = enumC0122o;
        this.f2270h = new ArrayList();
        this.f2267d = new WeakReference(tVar);
        this.f2271i = new I1.G(enumC0122o);
    }

    public final void a(s sVar) {
        r c0114g;
        t tVar;
        ArrayList arrayList = this.f2270h;
        int i2 = 0;
        w1.i.e(sVar, "observer");
        c("addObserver");
        EnumC0122o enumC0122o = this.f2266c;
        EnumC0122o enumC0122o2 = EnumC0122o.f2256d;
        if (enumC0122o != enumC0122o2) {
            enumC0122o2 = EnumC0122o.f2257e;
        }
        u uVar = new u();
        HashMap map = w.f2272a;
        boolean z2 = sVar instanceof r;
        boolean z3 = sVar instanceof InterfaceC0112e;
        Object obj = null;
        if (z2 && z3) {
            c0114g = new C0114g((InterfaceC0112e) sVar, (r) sVar);
        } else if (z3) {
            c0114g = new C0114g((InterfaceC0112e) sVar, (r) null);
        } else if (z2) {
            c0114g = (r) sVar;
        } else {
            Class<?> cls = sVar.getClass();
            if (w.b(cls) == 2) {
                Object obj2 = w.f2273b.get(cls);
                w1.i.b(obj2);
                List list = (List) obj2;
                if (list.size() == 1) {
                    w.a((Constructor) list.get(0), sVar);
                    throw null;
                }
                int size = list.size();
                InterfaceC0116i[] interfaceC0116iArr = new InterfaceC0116i[size];
                if (size > 0) {
                    w.a((Constructor) list.get(0), sVar);
                    throw null;
                }
                c0114g = new C0111d(i2, interfaceC0116iArr);
            } else {
                c0114g = new C0114g(sVar);
            }
        }
        uVar.f2263b = c0114g;
        uVar.f2262a = enumC0122o2;
        p020i.a aVar = this.f2265b;
        p020i.c cVarA = aVar.a(sVar);
        if (cVarA != null) {
            obj = cVarA.f2904e;
        } else {
            HashMap map2 = aVar.f2900h;
            p020i.c cVar = new p020i.c(sVar, uVar);
            aVar.f2910g++;
            p020i.c cVar2 = aVar.f2909e;
            if (cVar2 == null) {
                aVar.f2908d = cVar;
                aVar.f2909e = cVar;
            } else {
                cVar2.f = cVar;
                cVar.f2905g = cVar2;
                aVar.f2909e = cVar;
            }
            map2.put(sVar, cVar);
        }
        if (((u) obj) == null && (tVar = (t) this.f2267d.get()) != null) {
            i2 = (this.f2268e != 0 || this.f) ? 1 : 0;
            EnumC0122o enumC0122oB = b(sVar);
            this.f2268e++;
            while (uVar.f2262a.compareTo(enumC0122oB) < 0 && this.f2265b.f2900h.containsKey(sVar)) {
                arrayList.add(uVar.f2262a);
                C0119l c0119l = EnumC0121n.Companion;
                EnumC0122o enumC0122o3 = uVar.f2262a;
                c0119l.getClass();
                EnumC0121n enumC0121nA = C0119l.a(enumC0122o3);
                if (enumC0121nA == null) {
                    throw new IllegalStateException("no event up from " + uVar.f2262a);
                }
                uVar.a(tVar, enumC0121nA);
                arrayList.remove(arrayList.size() - 1);
                enumC0122oB = b(sVar);
            }
            if (i2 == 0) {
                g();
            }
            this.f2268e--;
        }
    }

    public final EnumC0122o b(s sVar) {
        u uVar;
        HashMap map = this.f2265b.f2900h;
        p020i.c cVar = map.containsKey(sVar) ? ((p020i.c) map.get(sVar)).f2905g : null;
        EnumC0122o enumC0122o = (cVar == null || (uVar = (u) cVar.f2904e) == null) ? null : uVar.f2262a;
        ArrayList arrayList = this.f2270h;
        EnumC0122o enumC0122o2 = arrayList.isEmpty() ? null : (EnumC0122o) arrayList.get(arrayList.size() - 1);
        EnumC0122o enumC0122o3 = this.f2266c;
        w1.i.e(enumC0122o3, "state1");
        if (enumC0122o == null || enumC0122o.compareTo(enumC0122o3) >= 0) {
            enumC0122o = enumC0122o3;
        }
        return (enumC0122o2 == null || enumC0122o2.compareTo(enumC0122o) >= 0) ? enumC0122o : enumC0122o2;
    }

    public final void c(String str) {
        p017h.a aVar;
        if (this.f2264a) {
            if (p017h.a.f2735e != null) {
                aVar = p017h.a.f2735e;
            } else {
                synchronized (p017h.a.class) {
                    try {
                        if (p017h.a.f2735e == null) {
                            p017h.a.f2735e = new p017h.a(0);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                aVar = p017h.a.f2735e;
            }
            ((p017h.a) aVar.f2736d).getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                return;
            }
            throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
        }
    }

    public final void d(EnumC0121n enumC0121n) {
        w1.i.e(enumC0121n, "event");
        c("handleLifecycleEvent");
        e(enumC0121n.a());
    }

    public final void e(EnumC0122o enumC0122o) {
        EnumC0122o enumC0122o2 = this.f2266c;
        if (enumC0122o2 == enumC0122o) {
            return;
        }
        EnumC0122o enumC0122o3 = EnumC0122o.f2257e;
        EnumC0122o enumC0122o4 = EnumC0122o.f2256d;
        if (enumC0122o2 == enumC0122o3 && enumC0122o == enumC0122o4) {
            throw new IllegalStateException(("State must be at least CREATED to move to " + enumC0122o + ", but was " + this.f2266c + " in component " + this.f2267d.get()).toString());
        }
        this.f2266c = enumC0122o;
        if (this.f || this.f2268e != 0) {
            this.f2269g = true;
            return;
        }
        this.f = true;
        g();
        this.f = false;
        if (this.f2266c == enumC0122o4) {
            this.f2265b = new p020i.a();
        }
    }

    public final void f(s sVar) {
        w1.i.e(sVar, "observer");
        c("removeObserver");
        this.f2265b.b(sVar);
    }

    public final void g() {
        EnumC0121n enumC0121n;
        t tVar = (t) this.f2267d.get();
        if (tVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            p020i.a aVar = this.f2265b;
            if (aVar.f2910g != 0) {
                p020i.c cVar = aVar.f2908d;
                w1.i.b(cVar);
                EnumC0122o enumC0122o = ((u) cVar.f2904e).f2262a;
                p020i.c cVar2 = this.f2265b.f2909e;
                w1.i.b(cVar2);
                EnumC0122o enumC0122o2 = ((u) cVar2.f2904e).f2262a;
                if (enumC0122o == enumC0122o2 && this.f2266c == enumC0122o2) {
                    break;
                }
                this.f2269g = false;
                EnumC0122o enumC0122o3 = this.f2266c;
                p020i.c cVar3 = this.f2265b.f2908d;
                w1.i.b(cVar3);
                if (enumC0122o3.compareTo(((u) cVar3.f2904e).f2262a) < 0) {
                    p020i.a aVar2 = this.f2265b;
                    p020i.b bVar = new p020i.b(aVar2.f2909e, aVar2.f2908d, 1);
                    aVar2.f.put(bVar, Boolean.FALSE);
                    while (bVar.hasNext() && !this.f2269g) {
                        Map.Entry entry = (Map.Entry) bVar.next();
                        w1.i.d(entry, "next()");
                        s sVar = (s) entry.getKey();
                        u uVar = (u) entry.getValue();
                        while (uVar.f2262a.compareTo(this.f2266c) > 0 && !this.f2269g && this.f2265b.f2900h.containsKey(sVar)) {
                            C0119l c0119l = EnumC0121n.Companion;
                            EnumC0122o enumC0122o4 = uVar.f2262a;
                            c0119l.getClass();
                            w1.i.e(enumC0122o4, "state");
                            int iOrdinal = enumC0122o4.ordinal();
                            if (iOrdinal == 2) {
                                enumC0121n = EnumC0121n.ON_DESTROY;
                            } else if (iOrdinal != 3) {
                                enumC0121n = iOrdinal != 4 ? null : EnumC0121n.ON_PAUSE;
                            } else {
                                enumC0121n = EnumC0121n.ON_STOP;
                            }
                            if (enumC0121n == null) {
                                throw new IllegalStateException("no event down from " + uVar.f2262a);
                            }
                            this.f2270h.add(enumC0121n.a());
                            uVar.a(tVar, enumC0121n);
                            ArrayList arrayList = this.f2270h;
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                p020i.c cVar4 = this.f2265b.f2909e;
                if (!this.f2269g && cVar4 != null && this.f2266c.compareTo(((u) cVar4.f2904e).f2262a) > 0) {
                    p020i.a aVar3 = this.f2265b;
                    aVar3.getClass();
                    p020i.d dVar = new p020i.d(aVar3);
                    aVar3.f.put(dVar, Boolean.FALSE);
                    while (dVar.hasNext() && !this.f2269g) {
                        Map.Entry entry2 = (Map.Entry) dVar.next();
                        s sVar2 = (s) entry2.getKey();
                        u uVar2 = (u) entry2.getValue();
                        while (uVar2.f2262a.compareTo(this.f2266c) < 0 && !this.f2269g && this.f2265b.f2900h.containsKey(sVar2)) {
                            this.f2270h.add(uVar2.f2262a);
                            C0119l c0119l2 = EnumC0121n.Companion;
                            EnumC0122o enumC0122o5 = uVar2.f2262a;
                            c0119l2.getClass();
                            EnumC0121n enumC0121nA = C0119l.a(enumC0122o5);
                            if (enumC0121nA == null) {
                                throw new IllegalStateException("no event up from " + uVar2.f2262a);
                            }
                            uVar2.a(tVar, enumC0121nA);
                            ArrayList arrayList2 = this.f2270h;
                            arrayList2.remove(arrayList2.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.f2269g = false;
        Object obj = this.f2266c;
        I1.G g2 = this.f2271i;
        g2.getClass();
        if (obj == null) {
            obj = J1.c.f1234b;
        }
        g2.h(null, obj);
    }
}
