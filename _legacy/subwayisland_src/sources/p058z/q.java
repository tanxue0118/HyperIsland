package p058z;

import C.C0006d;
import C.r;
import O.o;
import p025j1.l;
import v1.e;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class q extends j implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f5675e;
    public final /* synthetic */ float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f5676g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f5677h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f5678i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(o oVar, float f, long j2, int i2, int i3) {
        super(2);
        this.f5675e = oVar;
        this.f = f;
        this.f5676g = j2;
        this.f5677h = i2;
        this.f5678i = i3;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iO = C0006d.O(this.f5677h | 1);
        o oVar = this.f5675e;
        v.b(oVar, this.f, this.f5676g, (r) obj, iO, this.f5678i);
        return l.f3281a;
    }
}
