package p038p;

import p1.c;

/* JADX INFO: loaded from: classes.dex */
public final class F extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i0 f4202g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f4203h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i0 f4204i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4205j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(i0 i0Var, c cVar) {
        super(cVar);
        this.f4204i = i0Var;
    }

    @Override // p1.a
    public final Object k(Object obj) {
        this.f4203h = obj;
        this.f4205j |= Integer.MIN_VALUE;
        return i0.y0(this.f4204i, this);
    }
}
