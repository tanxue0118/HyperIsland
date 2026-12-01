package C;

import F1.C0059f;
import F1.C0072t;
import F1.InterfaceC0058e;
import M.C0090c;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class G0 extends AbstractC0039u {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final I1.G f305v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final AtomicReference f306w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0014h f307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public F1.V f309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Throwable f310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f311e;
    public Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p023j.D f312g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final E.d f313h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f314i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f315j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f316k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f317l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f318m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public LinkedHashSet f319n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C0059f f320o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public A0.i f321p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f322q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final I1.G f323r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final F1.Y f324s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final p035n1.i f325t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C0005c0 f326u;

    static {
        Object obj = I.b.f1033g;
        if (obj == null) {
            obj = J1.c.f1234b;
        }
        f305v = new I1.G(obj);
        f306w = new AtomicReference(Boolean.FALSE);
    }

    public G0(p035n1.i iVar) {
        C0014h c0014h = new C0014h(new C0034r0(1, this));
        this.f307a = c0014h;
        this.f308b = new Object();
        this.f311e = new ArrayList();
        this.f312g = new p023j.D();
        this.f313h = new E.d(new C0045x[16]);
        this.f314i = new ArrayList();
        this.f315j = new ArrayList();
        this.f316k = new LinkedHashMap();
        this.f317l = new LinkedHashMap();
        this.f323r = new I1.G(EnumC0048y0.f);
        F1.Y y2 = new F1.Y((F1.V) iVar.k(C0072t.f843e));
        y2.l(new G(1, this));
        this.f324s = y2;
        this.f325t = iVar.t(c0014h).t(y2);
        this.f326u = new C0005c0(7);
    }

    public static /* synthetic */ void A(G0 g0, Exception exc, boolean z2, int i2) throws Exception {
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        g0.z(exc, null, z2);
    }

    public static final C0045x p(G0 g0, C0045x c0045x, p023j.D d2) {
        C0090c c0090cB;
        if (c0045x.f573t.f496C || c0045x.f574u) {
            return null;
        }
        LinkedHashSet linkedHashSet = g0.f319n;
        if (linkedHashSet != null && linkedHashSet.contains(c0045x)) {
            return null;
        }
        G g2 = new G(2, c0045x);
        C0012g c0012g = new C0012g(c0045x, 3, d2);
        M.h hVarK = M.p.k();
        C0090c c0090c = hVarK instanceof C0090c ? (C0090c) hVarK : null;
        if (c0090c == null || (c0090cB = c0090c.B(g2, c0012g)) == null) {
            throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
        }
        try {
            M.h hVarJ = c0090cB.j();
            if (d2 != null) {
                try {
                    if (d2.h()) {
                        A0 a2 = new A0(d2, 0, c0045x);
                        r rVar = c0045x.f573t;
                        if (rVar.f496C) {
                            C0006d.s("Preparing a composition while composing is not supported");
                            throw null;
                        }
                        rVar.f496C = true;
                        try {
                            a2.d();
                            rVar.f496C = false;
                        } catch (Throwable th) {
                            rVar.f496C = false;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    M.h.p(hVarJ);
                    throw th2;
                }
            }
            boolean zR = c0045x.r();
            M.h.p(hVarJ);
            r(c0090cB);
            if (!zR) {
                c0045x = null;
            }
            return c0045x;
        } catch (Throwable th3) {
            r(c0090cB);
            throw th3;
        }
    }

    public static final boolean q(G0 g0) {
        boolean z2;
        List listW;
        synchronized (g0.f308b) {
            z2 = true;
            if (!g0.f312g.g()) {
                E.f fVar = new E.f(g0.f312g);
                g0.f312g = new p023j.D();
                synchronized (g0.f308b) {
                    listW = g0.w();
                }
                try {
                    int size = listW.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        ((C0045x) listW.get(i2)).s(fVar);
                        if (((EnumC0048y0) g0.f323r.getValue()).compareTo(EnumC0048y0.f585e) <= 0) {
                            break;
                        }
                    }
                    synchronized (g0.f308b) {
                        g0.f312g = new p023j.D();
                    }
                    synchronized (g0.f308b) {
                        if (g0.t() != null) {
                            throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                        }
                        if (!g0.f313h.k() && !g0.u()) {
                            z2 = false;
                        }
                    }
                } catch (Throwable th) {
                    synchronized (g0.f308b) {
                        p023j.D d2 = g0.f312g;
                        d2.getClass();
                        for (Object obj : fVar) {
                            d2.f2939b[d2.d(obj)] = obj;
                        }
                        throw th;
                    }
                }
            } else if (!g0.f313h.k() && !g0.u()) {
                z2 = false;
            }
        }
        return z2;
    }

    public static void r(C0090c c0090c) {
        try {
            if (c0090c.v() instanceof M.i) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            c0090c.c();
        } catch (Throwable th) {
            c0090c.c();
            throw th;
        }
    }

    public static final void x(ArrayList arrayList, G0 g0, C0045x c0045x) {
        arrayList.clear();
        synchronized (g0.f308b) {
            Iterator it = g0.f315j.iterator();
            if (it.hasNext()) {
                ((AbstractC0013g0) it.next()).getClass();
                throw null;
            }
        }
    }

    public final void B(C0045x c0045x) {
        ArrayList arrayList = this.f318m;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f318m = arrayList;
        }
        if (!arrayList.contains(c0045x)) {
            arrayList.add(c0045x);
        }
        this.f311e.remove(c0045x);
        this.f = null;
    }

    @Override // C.AbstractC0039u
    public final void a(C0045x c0045x, K.a aVar) throws Exception {
        C0090c c0090cB;
        boolean z2 = c0045x.f573t.f496C;
        try {
            G g2 = new G(2, c0045x);
            C0012g c0012g = new C0012g(c0045x, 3, null);
            M.h hVarK = M.p.k();
            C0090c c0090c = hVarK instanceof C0090c ? (C0090c) hVarK : null;
            if (c0090c == null || (c0090cB = c0090c.B(g2, c0012g)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                M.h hVarJ = c0090cB.j();
                try {
                    c0045x.i(aVar);
                    M.h.p(hVarJ);
                    r(c0090cB);
                    if (!z2) {
                        M.p.k().m();
                    }
                    synchronized (this.f308b) {
                        if (((EnumC0048y0) this.f323r.getValue()).compareTo(EnumC0048y0.f585e) > 0 && !w().contains(c0045x)) {
                            this.f311e.add(c0045x);
                            this.f = null;
                        }
                    }
                    try {
                        synchronized (this.f308b) {
                            ArrayList arrayList = this.f315j;
                            if (arrayList.size() > 0) {
                                ((AbstractC0013g0) arrayList.get(0)).getClass();
                                throw null;
                            }
                        }
                        try {
                            c0045x.d();
                            c0045x.f();
                            if (z2) {
                                return;
                            }
                            M.p.k().m();
                        } catch (Exception e2) {
                            A(this, e2, false, 6);
                        }
                    } catch (Exception e3) {
                        z(e3, c0045x, true);
                    }
                } catch (Throwable th) {
                    M.h.p(hVarJ);
                    throw th;
                }
            } catch (Throwable th2) {
                r(c0090cB);
                throw th2;
            }
        } catch (Exception e4) {
            z(e4, c0045x, true);
        }
    }

    @Override // C.AbstractC0039u
    public final boolean c() {
        return ((Boolean) f306w.get()).booleanValue();
    }

    @Override // C.AbstractC0039u
    public final boolean d() {
        return false;
    }

    @Override // C.AbstractC0039u
    public final boolean e() {
        return false;
    }

    @Override // C.AbstractC0039u
    public final int g() {
        return 1000;
    }

    @Override // C.AbstractC0039u
    public final p035n1.i h() {
        return this.f325t;
    }

    @Override // C.AbstractC0039u
    public final void i(C0045x c0045x) throws IllegalAccessException, InvocationTargetException {
        InterfaceC0058e interfaceC0058eT;
        synchronized (this.f308b) {
            if (this.f313h.h(c0045x)) {
                interfaceC0058eT = null;
            } else {
                this.f313h.b(c0045x);
                interfaceC0058eT = t();
            }
        }
        if (interfaceC0058eT != null) {
            ((C0059f) interfaceC0058eT).e(p025j1.l.f3281a);
        }
    }

    @Override // C.AbstractC0039u
    public final void j(Set set) {
    }

    @Override // C.AbstractC0039u
    public final void l(C0045x c0045x) {
        synchronized (this.f308b) {
            try {
                LinkedHashSet linkedHashSet = this.f319n;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.f319n = linkedHashSet;
                }
                linkedHashSet.add(c0045x);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // C.AbstractC0039u
    public final void o(C0045x c0045x) {
        synchronized (this.f308b) {
            this.f311e.remove(c0045x);
            this.f = null;
            this.f313h.l(c0045x);
            this.f314i.remove(c0045x);
        }
    }

    public final void s() throws IllegalAccessException, InvocationTargetException {
        synchronized (this.f308b) {
            if (((EnumC0048y0) this.f323r.getValue()).compareTo(EnumC0048y0.f587h) >= 0) {
                I1.G g2 = this.f323r;
                EnumC0048y0 enumC0048y0 = EnumC0048y0.f585e;
                g2.getClass();
                g2.h(null, enumC0048y0);
            }
        }
        this.f324s.a(null);
    }

    public final InterfaceC0058e t() {
        I1.G g2 = this.f323r;
        int iCompareTo = ((EnumC0048y0) g2.getValue()).compareTo(EnumC0048y0.f585e);
        ArrayList arrayList = this.f315j;
        ArrayList arrayList2 = this.f314i;
        E.d dVar = this.f313h;
        if (iCompareTo <= 0) {
            this.f311e.clear();
            this.f = p028k1.t.f3712d;
            this.f312g = new p023j.D();
            dVar.g();
            arrayList2.clear();
            arrayList.clear();
            this.f318m = null;
            C0059f c0059f = this.f320o;
            if (c0059f != null) {
                c0059f.A(null);
            }
            this.f320o = null;
            this.f321p = null;
            return null;
        }
        A0.i iVar = this.f321p;
        EnumC0048y0 enumC0048y0 = EnumC0048y0.f588i;
        EnumC0048y0 enumC0048y1 = EnumC0048y0.f;
        if (iVar == null) {
            if (this.f309c == null) {
                this.f312g = new p023j.D();
                dVar.g();
                if (u()) {
                    enumC0048y1 = EnumC0048y0.f586g;
                }
            } else {
                enumC0048y1 = (dVar.k() || this.f312g.h() || !arrayList2.isEmpty() || !arrayList.isEmpty() || u()) ? enumC0048y0 : EnumC0048y0.f587h;
            }
        }
        g2.getClass();
        g2.h(null, enumC0048y1);
        if (enumC0048y1 != enumC0048y0) {
            return null;
        }
        C0059f c0059f2 = this.f320o;
        this.f320o = null;
        return c0059f2;
    }

    public final boolean u() {
        return (this.f322q || this.f307a.f465i.get() == 0) ? false : true;
    }

    public final boolean v() {
        boolean z2;
        synchronized (this.f308b) {
            z2 = this.f312g.h() || this.f313h.k() || u();
        }
        return z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final List w() {
        Object obj = this.f;
        ?? r2 = obj;
        if (obj == null) {
            ArrayList arrayList = this.f311e;
            Object arrayList2 = arrayList.isEmpty() ? p028k1.t.f3712d : new ArrayList(arrayList);
            this.f = arrayList2;
            r2 = arrayList2;
        }
        return r2;
    }

    public final List y(List list, p023j.D d2) {
        C0090c c0090cB;
        ArrayList arrayList;
        Object obj;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj2 = list.get(i3);
            ((AbstractC0013g0) obj2).getClass();
            Object arrayList2 = map.get(null);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(null, arrayList2);
            }
            ((ArrayList) arrayList2).add(obj2);
        }
        for (Map.Entry entry : map.entrySet()) {
            C0045x c0045x = (C0045x) entry.getKey();
            List list2 = (List) entry.getValue();
            C0006d.J(!c0045x.f573t.f496C);
            G g2 = new G(2, c0045x);
            C0012g c0012g = new C0012g(c0045x, 3, d2);
            M.h hVarK = M.p.k();
            Object obj3 = null;
            C0090c c0090c = hVarK instanceof C0090c ? (C0090c) hVarK : null;
            if (c0090c == null || (c0090cB = c0090c.B(g2, c0012g)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                M.h hVarJ = c0090cB.j();
                try {
                    synchronized (this.f308b) {
                        arrayList = new ArrayList(list2.size());
                        int size2 = list2.size();
                        int i4 = i2;
                        while (i4 < size2) {
                            AbstractC0013g0 abstractC0013g0 = (AbstractC0013g0) list2.get(i4);
                            LinkedHashMap linkedHashMap = this.f316k;
                            abstractC0013g0.getClass();
                            List list3 = (List) linkedHashMap.get(obj3);
                            if (list3 == null) {
                                obj3 = null;
                                obj = null;
                            } else {
                                if (list3.isEmpty()) {
                                    throw new NoSuchElementException("List is empty.");
                                }
                                Object objRemove = list3.remove(i2);
                                if (list3.isEmpty()) {
                                    obj3 = null;
                                    linkedHashMap.remove(null);
                                } else {
                                    obj3 = null;
                                }
                                obj = objRemove;
                            }
                            arrayList.add(new p025j1.f(abstractC0013g0, obj));
                            i4++;
                            i2 = 0;
                        }
                    }
                    int size3 = arrayList.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        if (((p025j1.f) arrayList.get(i5)).f3276e != null) {
                            int size4 = arrayList.size();
                            for (int i6 = 0; i6 < size4; i6++) {
                                if (((p025j1.f) arrayList.get(i6)).f3276e == null) {
                                    ArrayList arrayList3 = new ArrayList(arrayList.size());
                                    int size5 = arrayList.size();
                                    for (int i7 = 0; i7 < size5; i7++) {
                                        p025j1.f fVar = (p025j1.f) arrayList.get(i7);
                                        if (fVar.f3276e == null) {
                                        }
                                    }
                                    synchronized (this.f308b) {
                                        p028k1.r.d0(this.f315j, arrayList3);
                                    }
                                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                                    int size6 = arrayList.size();
                                    for (int i8 = 0; i8 < size6; i8++) {
                                        Object obj4 = arrayList.get(i8);
                                        if (((p025j1.f) obj4).f3276e != null) {
                                            arrayList4.add(obj4);
                                        }
                                    }
                                    arrayList = arrayList4;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    c0045x.l(arrayList);
                    M.h.p(hVarJ);
                    r(c0090cB);
                    i2 = 0;
                } catch (Throwable th) {
                    M.h.p(hVarJ);
                    throw th;
                }
            } catch (Throwable th2) {
                r(c0090cB);
                throw th2;
            }
        }
        return p028k1.l.u0(map.keySet());
    }

    public final void z(Exception exc, C0045x c0045x, boolean z2) throws Exception {
        int i2 = 2;
        if (!((Boolean) f306w.get()).booleanValue() || (exc instanceof C0022l)) {
            synchronized (this.f308b) {
                A0.i iVar = this.f321p;
                if (iVar != null) {
                    throw ((Exception) iVar.f33e);
                }
                this.f321p = new A0.i(i2, exc);
            }
            throw exc;
        }
        synchronized (this.f308b) {
            try {
                int i3 = AbstractC0002b.f442b;
                Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", exc);
                this.f314i.clear();
                this.f313h.g();
                this.f312g = new p023j.D();
                this.f315j.clear();
                this.f316k.clear();
                this.f317l.clear();
                this.f321p = new A0.i(i2, exc);
                if (c0045x != null) {
                    B(c0045x);
                }
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
