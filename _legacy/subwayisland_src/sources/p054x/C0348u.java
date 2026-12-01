package p054x;

import C.C0006d;
import C.r;
import K.a;
import O.o;
import p025j1.l;
import v1.e;
import w1.j;

/* JADX INFO: renamed from: x.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0348u extends j implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5345e;
    public final /* synthetic */ o f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a f5346g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f5347h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0348u(o oVar, a aVar, int i2, int i3) {
        super(2);
        this.f5345e = i3;
        this.f = oVar;
        this.f5346g = aVar;
        this.f5347h = i2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        int i2 = this.f5345e;
        r rVar = (r) obj;
        ((Number) obj2).intValue();
        switch (i2) {
            case 0:
                int iO = C0006d.O(this.f5347h | 1);
                Y.b(this.f, this.f5346g, rVar, iO);
                break;
            default:
                int iO2 = C0006d.O(this.f5347h | 1);
                Y.f(this.f, this.f5346g, rVar, iO2);
                break;
        }
        return l.f3281a;
    }
}
