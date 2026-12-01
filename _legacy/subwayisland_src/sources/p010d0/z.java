package p010d0;

import F1.l0;
import p1.c;

/* JADX INFO: loaded from: classes.dex */
public final class z extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public l0 f2492g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f2493h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ B f2494i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2495j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(B b2, c cVar) {
        super(cVar);
        this.f2494i = b2;
    }

    @Override // p1.a
    public final Object k(Object obj) {
        this.f2493h = obj;
        this.f2495j |= Integer.MIN_VALUE;
        return this.f2494i.g(0L, null, this);
    }
}
