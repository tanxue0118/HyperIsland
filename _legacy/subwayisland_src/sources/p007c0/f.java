package p007c0;

import p1.c;

/* JADX INFO: loaded from: classes.dex */
public final class f extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g f2378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f2379h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f2380i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ g f2381j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2382k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, c cVar) {
        super(cVar);
        this.f2381j = gVar;
    }

    @Override // p1.a
    public final Object k(Object obj) {
        this.f2380i = obj;
        this.f2382k |= Integer.MIN_VALUE;
        return this.f2381j.f(0L, this);
    }
}
