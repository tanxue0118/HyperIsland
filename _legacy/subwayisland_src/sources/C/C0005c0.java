package C;

/* JADX INFO: renamed from: C.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0005c0 implements p035n1.h, S0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ C0005c0 f445e = new C0005c0(0);
    public static final C0005c0 f = new C0005c0(1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0005c0 f446g = new C0005c0(2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0005c0 f447h = new C0005c0(3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0005c0 f448i = new C0005c0(4);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f449d;

    public /* synthetic */ C0005c0(int i2) {
        this.f449d = i2;
    }

    public static final void b(C0005c0 c0005c0) {
        I1.G g2;
        Object obj;
        I.b bVar;
        I1.G g3 = G0.f305v;
        do {
            g2 = G0.f305v;
            obj = (F.b) g2.getValue();
            bVar = (I.b) obj;
            H.c cVarA = bVar.f;
            I.a aVar = (I.a) cVarA.get(c0005c0);
            if (aVar != null) {
                int iHashCode = c0005c0 != null ? c0005c0.hashCode() : 0;
                H.n nVar = cVarA.f887d;
                H.n nVarV = nVar.v(iHashCode, c0005c0, 0);
                if (nVar != nVarV) {
                    cVarA = nVarV == null ? H.c.f : new H.c(nVarV, cVarA.f888e - 1);
                }
                J.b bVar2 = J.b.f1209a;
                Object obj2 = aVar.f1031a;
                boolean z2 = obj2 != bVar2;
                Object obj3 = aVar.f1032b;
                if (z2) {
                    Object obj4 = cVarA.get(obj2);
                    w1.i.b(obj4);
                    cVarA = cVarA.a(obj2, new I.a(((I.a) obj4).f1031a, obj3));
                }
                if (obj3 != bVar2) {
                    Object obj5 = cVarA.get(obj3);
                    w1.i.b(obj5);
                    cVarA = cVarA.a(obj3, new I.a(obj2, ((I.a) obj5).f1032b));
                }
                Object obj6 = obj2 != bVar2 ? bVar.f1034d : obj3;
                if (obj3 != bVar2) {
                    obj2 = bVar.f1035e;
                }
                bVar = new I.b(obj6, obj2, cVarA);
            }
            if (obj == bVar) {
                return;
            }
            K1.u uVar = J1.c.f1234b;
            if (obj == null) {
                obj = uVar;
            }
        } while (!g2.h(obj, bVar));
    }

    @Override // C.S0
    public boolean a(Object obj, Object obj2) {
        switch (this.f449d) {
            case 1:
                return false;
            case 2:
                return obj == obj2;
            default:
                return w1.i.a(obj, obj2);
        }
    }

    public String toString() {
        switch (this.f449d) {
            case 1:
                return "NeverEqualPolicy";
            case 2:
                return "ReferentialEqualityPolicy";
            case 3:
            default:
                return super.toString();
            case 4:
                return "StructuralEqualityPolicy";
            case 5:
                return "Empty";
        }
    }
}
