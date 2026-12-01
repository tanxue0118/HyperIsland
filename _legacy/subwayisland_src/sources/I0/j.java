package I0;

import C.C0006d;

/* JADX INFO: loaded from: classes.dex */
public final class j extends w1.j implements v1.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f1064e;
    public final /* synthetic */ v1.a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ A f1065g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ K.a f1066h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1067i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1068j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(z zVar, v1.a aVar, A a2, K.a aVar2, int i2, int i3) {
        super(2);
        this.f1064e = zVar;
        this.f = aVar;
        this.f1065g = a2;
        this.f1066h = aVar2;
        this.f1067i = i2;
        this.f1068j = i3;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iO = C0006d.O(this.f1067i | 1);
        K.a aVar = this.f1066h;
        v1.a aVar2 = this.f;
        o.a(this.f1064e, aVar2, this.f1065g, aVar, (C.r) obj, iO, this.f1068j);
        return p025j1.l.f3281a;
    }
}
