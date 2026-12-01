package p036o;

import C.C0006d;
import C.C0012g;
import C.r;
import O.o;
import p025j1.c;
import p025j1.l;
import p033n.AbstractC0278w;
import v1.a;
import v1.e;
import v1.f;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class b extends j implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4104e = 1;
    public final /* synthetic */ boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o f4105g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4106h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f4107i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f4108j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c f4109k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ c f4110l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(String str, boolean z2, c cVar, o oVar, f fVar, a aVar, int i2) {
        super(2);
        this.f4107i = str;
        this.f = z2;
        this.f4108j = cVar;
        this.f4105g = oVar;
        this.f4109k = fVar;
        this.f4110l = (j) aVar;
        this.f4106h = i2;
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [v1.a, w1.j] */
    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        switch (this.f4104e) {
            case 0:
                ((Number) obj2).intValue();
                int iO = C0006d.O(this.f4106h | 1);
                K.a aVar = (K.a) this.f4110l;
                C0012g c0012g = (C0012g) this.f4109k;
                o oVar = this.f4105g;
                AbstractC0278w.c((o) this.f4107i, (a) this.f4108j, c0012g, oVar, this.f, aVar, (r) obj, iO);
                break;
            default:
                ((Number) obj2).intValue();
                int iO2 = C0006d.O(this.f4106h | 1);
                ?? r6 = (j) this.f4110l;
                c cVar = (c) this.f4108j;
                o oVar2 = this.f4105g;
                r.b((String) this.f4107i, this.f, cVar, oVar2, (f) this.f4109k, r6, (r) obj, iO2);
                break;
        }
        return l.f3281a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(o oVar, a aVar, C0012g c0012g, o oVar2, boolean z2, K.a aVar2, int i2) {
        super(2);
        this.f4107i = oVar;
        this.f4108j = aVar;
        this.f4109k = c0012g;
        this.f4105g = oVar2;
        this.f = z2;
        this.f4110l = aVar2;
        this.f4106h = i2;
    }
}
