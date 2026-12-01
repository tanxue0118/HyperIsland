package H0;

import C.C0006d;

/* JADX INFO: loaded from: classes.dex */
public final class m extends w1.j implements v1.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v1.c f960e;
    public final /* synthetic */ O.o f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v1.c f961g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f962h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f963i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(v1.c cVar, O.o oVar, v1.c cVar2, int i2, int i3) {
        super(2);
        this.f960e = cVar;
        this.f = oVar;
        this.f961g = cVar2;
        this.f962h = i2;
        this.f963i = i3;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iO = C0006d.O(this.f962h | 1);
        v1.c cVar = this.f960e;
        androidx.compose.ui.viewinterop.a.a(cVar, this.f, this.f961g, (C.r) obj, iO, this.f963i);
        return p025j1.l.f3281a;
    }
}
