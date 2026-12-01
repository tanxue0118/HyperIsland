package p007c0;

import p1.c;

/* JADX INFO: loaded from: classes.dex */
public final class e extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g f2372g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f2373h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f2374i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f2375j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ g f2376k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2377l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, c cVar) {
        super(cVar);
        this.f2376k = gVar;
    }

    @Override // p1.a
    public final Object k(Object obj) {
        this.f2375j = obj;
        this.f2377l |= Integer.MIN_VALUE;
        return this.f2376k.a0(0L, 0L, this);
    }
}
