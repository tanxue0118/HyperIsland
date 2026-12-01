package p027k0;

import H1.a;
import p023j.t;
import p1.c;

/* JADX INFO: loaded from: classes.dex */
public final class F extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public J f3317g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t f3318h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f3319i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f3320j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ J f3321k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3322l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(J j2, c cVar) {
        super(cVar);
        this.f3321k = j2;
    }

    @Override // p1.a
    public final Object k(Object obj) {
        this.f3320j = obj;
        this.f3322l |= Integer.MIN_VALUE;
        return this.f3321k.e(this);
    }
}
