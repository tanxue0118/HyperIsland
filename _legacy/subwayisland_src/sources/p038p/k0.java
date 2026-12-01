package p038p;

import p1.c;
import w1.s;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public s f4339g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f4340h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ q0 f4341i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4342j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(q0 q0Var, c cVar) {
        super(cVar);
        this.f4341i = q0Var;
    }

    @Override // p1.a
    public final Object k(Object obj) {
        this.f4340h = obj;
        this.f4342j |= Integer.MIN_VALUE;
        return this.f4341i.b(0L, this);
    }
}
