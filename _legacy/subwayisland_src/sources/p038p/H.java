package p038p;

import p1.c;

/* JADX INFO: loaded from: classes.dex */
public final class H extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i0 f4212g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0304s f4213h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f4214i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ i0 f4215j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4216k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(i0 i0Var, c cVar) {
        super(cVar);
        this.f4215j = i0Var;
    }

    @Override // p1.a
    public final Object k(Object obj) {
        this.f4214i = obj;
        this.f4216k |= Integer.MIN_VALUE;
        return i0.A0(this.f4215j, null, this);
    }
}
