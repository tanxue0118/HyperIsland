package p038p;

import p1.c;

/* JADX INFO: loaded from: classes.dex */
public final class O extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public P f4239g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f4240h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ P f4241i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4242j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(P p2, c cVar) {
        super(cVar);
        this.f4241i = p2;
    }

    @Override // p1.a
    public final Object k(Object obj) {
        this.f4240h = obj;
        this.f4242j |= Integer.MIN_VALUE;
        return this.f4241i.e(this);
    }
}
