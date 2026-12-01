package M;

import C.C0;
import C.C0006d;
import C.G;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w1.j f1445a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1447c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g f1450g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public v f1451h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f1446b = new AtomicReference(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0 f1448d = new C0(4, this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final G f1449e = new G(7, this);
    public final E.d f = new E.d(new v[16]);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f1452i = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public w(v1.c cVar) {
        this.f1445a = (w1.j) cVar;
    }

    public static final boolean a(w wVar) {
        boolean z2;
        Set set;
        synchronized (wVar.f) {
            z2 = wVar.f1447c;
        }
        if (z2) {
            return false;
        }
        boolean z3 = false;
        while (true) {
            AtomicReference atomicReference = wVar.f1446b;
            Object obj = atomicReference.get();
            Set set2 = null;
            objSubList = null;
            Object objSubList = null;
            if (obj != null) {
                if (obj instanceof Set) {
                    set = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        C0006d.t("Unexpected notification");
                        throw null;
                    }
                    List list = (List) obj;
                    set = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                }
                Object obj2 = objSubList;
                while (true) {
                    if (atomicReference.compareAndSet(obj, obj2)) {
                        set2 = set;
                    } else if (atomicReference.get() != obj) {
                    }
                }
            }
            if (set2 == null) {
                return z3;
            }
            synchronized (wVar.f) {
                E.d dVar = wVar.f;
                int i2 = dVar.f;
                if (i2 > 0) {
                    Object[] objArr = dVar.f706d;
                    int i3 = 0;
                    do {
                        z3 = ((v) objArr[i3]).b(set2) || z3;
                        i3++;
                    } while (i3 < i2);
                }
            }
        }
    }

    public final void b() {
        synchronized (this.f) {
            E.d dVar = this.f;
            int i2 = dVar.f;
            if (i2 > 0) {
                Object[] objArr = dVar.f706d;
                int i3 = 0;
                do {
                    v vVar = (v) objArr[i3];
                    ((p023j.A) vVar.f1438e.f33e).a();
                    vVar.f.a();
                    ((p023j.A) vVar.f1443k.f33e).a();
                    vVar.f1444l.clear();
                    i3++;
                } while (i3 < i2);
            }
        }
    }

    public final void c(Object obj, v1.c cVar, v1.a aVar) {
        Object obj2;
        v vVar;
        synchronized (this.f) {
            E.d dVar = this.f;
            int i2 = dVar.f;
            if (i2 <= 0) {
                obj2 = null;
                break;
            }
            Object[] objArr = dVar.f706d;
            int i3 = 0;
            while (true) {
                obj2 = objArr[i3];
                if (((v) obj2).f1434a == cVar) {
                    break;
                }
                i3++;
                if (i3 >= i2) {
                    obj2 = null;
                    break;
                }
            }
            vVar = (v) obj2;
            if (vVar == null) {
                w1.i.c(cVar, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
                w1.w.d(1, cVar);
                vVar = new v(cVar);
                dVar.b(vVar);
            }
        }
        v vVar2 = this.f1451h;
        long j2 = this.f1452i;
        if (j2 == -1 || j2 == C0006d.w()) {
            try {
                this.f1451h = vVar;
                this.f1452i = C0006d.w();
                vVar.a(obj, this.f1449e, aVar);
                return;
            } finally {
                this.f1451h = vVar2;
                this.f1452i = j2;
            }
        }
        C0006d.M("Detected multithreaded access to SnapshotStateObserver: previousThreadId=" + j2 + "), currentThread={id=" + C0006d.w() + ", name=" + Thread.currentThread().getName() + "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
        throw null;
    }

    public final void d() {
        C0 c2 = this.f1448d;
        A0.o oVar = p.f1418a;
        p.f(n.f1415g);
        synchronized (p.f1419b) {
            p.f1423g = p028k1.l.o0((List) p.f1423g, c2);
        }
        this.f1450g = new g(c2);
    }
}
