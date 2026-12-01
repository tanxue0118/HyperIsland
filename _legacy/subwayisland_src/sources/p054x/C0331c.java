package p054x;

import C.C0006d;
import C.r;
import K.f;
import O.o;
import p025j1.l;
import p027k0.AbstractC0214l0;
import p027k0.I0;
import v1.e;
import w1.j;

/* JADX INFO: renamed from: x.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0331c extends j implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ I0 f5265e;
    public final /* synthetic */ long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f5266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ o f5267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ A f5268i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0331c(I0 i2, long j2, boolean z2, o oVar, A a2) {
        super(2);
        this.f5265e = i2;
        this.f = j2;
        this.f5266g = z2;
        this.f5267h = oVar;
        this.f5268i = a2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        r rVar = (r) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && rVar.y()) {
            rVar.L();
        } else {
            C0006d.a(AbstractC0214l0.f3551q.a(this.f5265e), f.b(-1426434671, new C0330b(this.f, this.f5266g, this.f5267h, this.f5268i), rVar), rVar, 56);
        }
        return l.f3281a;
    }
}
