package p056y;

import p1.c;

/* JADX INFO: loaded from: classes.dex */
public final class i extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p f5431g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f5432h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p f5433i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5434j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(p pVar, c cVar) {
        super(cVar);
        this.f5433i = pVar;
    }

    @Override // p1.a
    public final Object k(Object obj) {
        this.f5432h = obj;
        this.f5434j |= Integer.MIN_VALUE;
        return this.f5433i.a(this);
    }
}
