package p038p;

import p1.c;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f4257g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f4258h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Z f4259i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4260j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(Z z2, c cVar) {
        super(cVar);
        this.f4259i = z2;
    }

    @Override // p1.a
    public final Object k(Object obj) {
        this.f4258h = obj;
        this.f4260j |= Integer.MIN_VALUE;
        return this.f4259i.a0(0L, 0L, this);
    }
}
