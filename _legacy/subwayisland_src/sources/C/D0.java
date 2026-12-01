package C;

import F1.AbstractC0077y;
import F1.InterfaceC0075w;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class D0 extends p1.i implements v1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public M.g f279h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f280i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f281j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ G0 f282k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ F0 f283l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0007d0 f284m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D0(G0 g0, F0 f1, InterfaceC0007d0 interfaceC0007d0, p035n1.d dVar) {
        super(2, dVar);
        this.f282k = g0;
        this.f283l = f1;
        this.f284m = interfaceC0007d0;
    }

    @Override // p1.a
    public final p035n1.d b(Object obj, p035n1.d dVar) {
        D0 d1 = new D0(this.f282k, this.f283l, this.f284m, dVar);
        d1.f281j = obj;
        return d1;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((D0) b((InterfaceC0075w) obj, (p035n1.d) obj2)).k(p025j1.l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0141 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x011f A[Catch: all -> 0x0122, TryCatch #0 {all -> 0x0122, blocks: (B:56:0x011b, B:58:0x011f, B:61:0x0124), top: B:95:0x011b }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0145 A[Catch: all -> 0x0148, TryCatch #3 {all -> 0x0148, blocks: (B:72:0x0141, B:74:0x0145, B:77:0x014a), top: B:101:0x0141 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x011b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        I1.G g2;
        Object obj2;
        I.b bVar;
        F1.V v2;
        Throwable th;
        M.g gVar;
        List listW;
        G0 g0;
        G0 g3;
        o1.a aVar = o1.a.f4158d;
        int i2 = this.f280i;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            gVar = this.f279h;
            v2 = (F1.V) this.f281j;
            try {
                p000a.a.V(obj);
                gVar.a();
                g3 = this.f282k;
                synchronized (g3.f308b) {
                    try {
                        if (g3.f309c == v2) {
                            g3.f309c = null;
                        }
                        g3.t();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                I1.G g4 = G0.f305v;
                C0005c0.b(this.f282k.f326u);
                return p025j1.l.f3281a;
            } catch (Throwable th3) {
                th = th3;
                gVar.a();
                g0 = this.f282k;
                synchronized (g0.f308b) {
                    try {
                        if (g0.f309c == v2) {
                            g0.f309c = null;
                        }
                        g0.t();
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                I1.G g5 = G0.f305v;
                C0005c0.b(this.f282k.f326u);
                throw th;
            }
        }
        p000a.a.V(obj);
        F1.V vH = AbstractC0077y.h(((InterfaceC0075w) this.f281j).y());
        G0 g6 = this.f282k;
        synchronized (g6.f308b) {
            Throwable th5 = g6.f310d;
            if (th5 != null) {
                throw th5;
            }
            if (((EnumC0048y0) g6.f323r.getValue()).compareTo(EnumC0048y0.f585e) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if (g6.f309c != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            g6.f309c = vH;
            g6.t();
        }
        C0 c2 = new C0(0, this.f282k);
        A0.o oVar = M.p.f1418a;
        M.p.f(M.n.f1415g);
        synchronized (M.p.f1419b) {
            M.p.f1423g = p028k1.l.o0((List) M.p.f1423g, c2);
        }
        M.g gVar2 = new M.g(c2);
        I1.G g7 = G0.f305v;
        C0005c0 c0005c0 = this.f282k.f326u;
        do {
            g2 = G0.f305v;
            obj2 = (F.b) g2.getValue();
            bVar = (I.b) obj2;
            H.c cVar = bVar.f;
            if (!cVar.containsKey(c0005c0)) {
                boolean zIsEmpty = bVar.isEmpty();
                J.b bVar2 = J.b.f1209a;
                if (zIsEmpty) {
                    bVar = new I.b(c0005c0, c0005c0, cVar.a(c0005c0, new I.a(bVar2, bVar2)));
                } else {
                    Object obj3 = bVar.f1035e;
                    Object obj4 = cVar.get(obj3);
                    w1.i.b(obj4);
                    bVar = new I.b(bVar.f1034d, c0005c0, cVar.a(obj3, new I.a(((I.a) obj4).f1031a, c0005c0)).a(c0005c0, new I.a(obj3, bVar2)));
                }
            }
            if (obj2 == bVar) {
                break;
            }
            K1.u uVar = J1.c.f1234b;
            if (obj2 == null) {
                obj2 = uVar;
            }
        } while (!g2.h(obj2, bVar));
        try {
            G0 g8 = this.f282k;
            synchronized (g8.f308b) {
                listW = g8.w();
            }
            int size = listW.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((C0045x) listW.get(i3)).n();
            }
            B0 b2 = new B0(this.f283l, this.f284m, null);
            this.f281j = vH;
            this.f279h = gVar2;
            this.f280i = 1;
            if (AbstractC0077y.c(b2, this) == aVar) {
                return aVar;
            }
            v2 = vH;
            gVar = gVar2;
            gVar.a();
            g3 = this.f282k;
            synchronized (g3.f308b) {
                if (g3.f309c == v2) {
                    g3.f309c = null;
                }
                g3.t();
                I1.G g9 = G0.f305v;
                C0005c0.b(this.f282k.f326u);
                return p025j1.l.f3281a;
            }
        } catch (Throwable th6) {
            v2 = vH;
            th = th6;
            gVar = gVar2;
            gVar.a();
            g0 = this.f282k;
            synchronized (g0.f308b) {
                if (g0.f309c == v2) {
                    g0.f309c = null;
                }
                g0.t();
                I1.G g10 = G0.f305v;
                C0005c0.b(this.f282k.f326u);
                throw th;
            }
        }
    }
}
