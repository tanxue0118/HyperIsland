package p030m;

import p025j1.l;
import v1.c;
import w1.i;
import w1.j;
import w1.t;

/* JADX INFO: loaded from: classes.dex */
public final class I extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f3765e;
    public final /* synthetic */ float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0247f f3766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0252k f3767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c f3768i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(t tVar, float f, InterfaceC0247f interfaceC0247f, C0252k c0252k, c cVar) {
        super(1);
        this.f3765e = tVar;
        this.f = f;
        this.f3766g = interfaceC0247f;
        this.f3767h = c0252k;
        this.f3768i = cVar;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        Object obj2 = this.f3765e.f5165d;
        i.b(obj2);
        AbstractC0246e.e((C0250i) obj2, jLongValue, this.f, this.f3766g, this.f3767h, this.f3768i);
        return l.f3281a;
    }
}
