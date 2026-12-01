package p054x;

import C.C0006d;
import C.r;
import O.o;
import p025j1.l;
import v1.a;
import v1.e;
import w1.j;

/* JADX INFO: renamed from: x.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0334f extends j implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f5290e;
    public final /* synthetic */ a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f5291g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f5292h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0334f(o oVar, a aVar, boolean z2, int i2) {
        super(2);
        this.f5290e = oVar;
        this.f = aVar;
        this.f5291g = z2;
        this.f5292h = i2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iO = C0006d.O(this.f5292h | 1);
        a aVar = this.f;
        boolean z2 = this.f5291g;
        Y.e(this.f5290e, aVar, z2, (r) obj, iO);
        return l.f3281a;
    }
}
