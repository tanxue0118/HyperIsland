package H0;

import C.C0006d;
import C.C0012g;

/* JADX INFO: loaded from: classes.dex */
public final class o extends w1.j implements v1.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f971e = 1;
    public final /* synthetic */ O.o f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f972g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f973h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p025j1.c f974i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f975j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ v1.c f976k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p036o.h hVar, v1.a aVar, O.o oVar, p036o.c cVar, C0012g c0012g, int i2) {
        super(2);
        this.f973h = hVar;
        this.f974i = aVar;
        this.f = oVar;
        this.f975j = cVar;
        this.f976k = c0012g;
        this.f972g = i2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        switch (this.f971e) {
            case 0:
                ((Number) obj2).intValue();
                int iO = C0006d.O(this.f972g | 1);
                O.o oVar = this.f;
                v1.c cVar = (v1.c) this.f974i;
                androidx.compose.ui.viewinterop.a.b((v1.c) this.f973h, oVar, cVar, (v1.c) this.f975j, this.f976k, (C.r) obj, iO);
                break;
            default:
                ((Number) obj2).intValue();
                int iO2 = C0006d.O(this.f972g | 1);
                C0012g c0012g = (C0012g) this.f976k;
                v1.a aVar = (v1.a) this.f974i;
                O.o oVar2 = this.f;
                p036o.r.d((p036o.h) this.f973h, aVar, oVar2, (p036o.c) this.f975j, c0012g, (C.r) obj, iO2);
                break;
        }
        return p025j1.l.f3281a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(v1.c cVar, O.o oVar, v1.c cVar2, v1.c cVar3, v1.c cVar4, int i2) {
        super(2);
        this.f973h = cVar;
        this.f = oVar;
        this.f974i = cVar2;
        this.f975j = cVar3;
        this.f976k = cVar4;
        this.f972g = i2;
    }
}
