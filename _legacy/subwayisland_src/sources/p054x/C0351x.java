package p054x;

import C.C0006d;
import C.C0042v0;
import C.r;
import K.a;
import K.f;
import O.o;
import p025j1.l;
import p027k0.T;
import v1.e;
import w1.j;

/* JADX INFO: renamed from: x.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0351x extends j implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f5352e;
    public final /* synthetic */ o f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ W f5353g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a f5354h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0351x(d0 d0Var, o oVar, W w2, a aVar) {
        super(2);
        this.f5352e = d0Var;
        this.f = oVar;
        this.f5353g = w2;
        this.f5354h = aVar;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        r rVar = (r) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && rVar.y()) {
            rVar.L();
        } else {
            C0042v0 c0042v0A = e0.f5289a.a(this.f5352e);
            a aVar = this.f5354h;
            C0006d.a(c0042v0A, f.b(935424596, new T(this.f, this.f5353g, aVar, 3), rVar), rVar, 56);
        }
        return l.f3281a;
    }
}
