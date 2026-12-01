package A;

import C.C0006d;
import C.r;
import p025j1.l;
import p045s0.F;
import v1.e;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class c extends j implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f4e;
    public final /* synthetic */ F f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ K.a f5g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f6h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(long j2, F f, K.a aVar, int i2) {
        super(2);
        this.f4e = j2;
        this.f = f;
        this.f5g = aVar;
        this.f6h = i2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iO = C0006d.O(this.f6h | 1);
        K.a aVar = this.f5g;
        a.a(this.f4e, this.f, aVar, (r) obj, iO);
        return l.f3281a;
    }
}
