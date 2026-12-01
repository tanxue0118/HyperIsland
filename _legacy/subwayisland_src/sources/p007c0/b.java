package p007c0;

import p1.c;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f2363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d f2364h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2365i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, c cVar) {
        super(cVar);
        this.f2364h = dVar;
    }

    @Override // p1.a
    public final Object k(Object obj) {
        this.f2363g = obj;
        this.f2365i |= Integer.MIN_VALUE;
        return this.f2364h.a(0L, 0L, this);
    }
}
