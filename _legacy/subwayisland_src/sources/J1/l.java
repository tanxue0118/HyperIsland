package J1;

import C.C0003b0;
import F1.AbstractC0077y;
import F1.InterfaceC0075w;
import F1.V;
import I1.InterfaceC0085f;
import java.io.Serializable;
import p033n.D;

/* JADX INFO: loaded from: classes.dex */
public final class l implements InterfaceC0085f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Serializable f1258e;
    public final /* synthetic */ Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f1259g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f1260h;

    public /* synthetic */ l(Serializable serializable, Object obj, Object obj2, Object obj3, int i2) {
        this.f1257d = i2;
        this.f1258e = serializable;
        this.f = obj;
        this.f1259g = obj2;
        this.f1260h = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00a8  */
    @Override // I1.InterfaceC0085f
    public final Object a(Object obj, p035n1.d dVar) throws Throwable {
        k kVar;
        switch (this.f1257d) {
            case 0:
                if (dVar instanceof k) {
                    kVar = (k) dVar;
                    int i2 = kVar.f1256k;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        kVar.f1256k = i2 - Integer.MIN_VALUE;
                    } else {
                        kVar = new k(this, dVar);
                    }
                } else {
                    kVar = new k(this, dVar);
                }
                Object obj2 = kVar.f1254i;
                o1.a aVar = o1.a.f4158d;
                int i3 = kVar.f1256k;
                if (i3 == 0) {
                    p000a.a.V(obj2);
                    V v2 = (V) ((w1.t) this.f1258e).f5165d;
                    if (v2 != null) {
                        v2.a(new C0003b0("Child of the scoped flow was cancelled", 1));
                        kVar.f1252g = this;
                        kVar.f1253h = obj;
                        kVar.f1256k = 1;
                        if (v2.j(kVar) == aVar) {
                            return aVar;
                        }
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = kVar.f1253h;
                    this = kVar.f1252g;
                    p000a.a.V(obj2);
                }
                ((w1.t) this.f1258e).f5165d = AbstractC0077y.o((InterfaceC0075w) this.f, null, 4, new j((n) this.f1259g, (InterfaceC0085f) this.f1260h, obj, null), 1);
                return p025j1.l.f3281a;
            default:
                p040q.h hVar = (p040q.h) obj;
                boolean z2 = hVar instanceof p040q.k;
                w1.r rVar = (w1.r) this.f1259g;
                w1.r rVar2 = (w1.r) this.f;
                w1.r rVar3 = (w1.r) this.f1258e;
                boolean z3 = true;
                if (z2) {
                    rVar3.f5163d++;
                } else if ((hVar instanceof p040q.l) || (hVar instanceof p040q.j)) {
                    rVar3.f5163d--;
                } else if (hVar instanceof p040q.f) {
                    rVar2.f5163d++;
                } else if (hVar instanceof p040q.g) {
                    rVar2.f5163d--;
                } else if (hVar instanceof p040q.d) {
                    rVar.f5163d++;
                } else if (hVar instanceof p040q.e) {
                    rVar.f5163d--;
                }
                boolean z4 = false;
                boolean z5 = rVar3.f5163d > 0;
                boolean z6 = rVar2.f5163d > 0;
                boolean z7 = rVar.f5163d > 0;
                D d2 = (D) this.f1260h;
                if (d2.f3882r != z5) {
                    d2.f3882r = z5;
                    z4 = true;
                }
                if (d2.f3883s != z6) {
                    d2.f3883s = z6;
                    z4 = true;
                }
                if (d2.f3884t != z7) {
                    d2.f3884t = z7;
                } else {
                    z3 = z4;
                }
                if (z3) {
                    p000a.a.x(d2);
                }
                return p025j1.l.f3281a;
        }
    }
}
