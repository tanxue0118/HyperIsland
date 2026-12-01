package p039p0;

import p1.c;

/* JADX INFO: loaded from: classes.dex */
public final class i extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j f4479g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f4480h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ j f4481i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4482j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, c cVar) {
        super(cVar);
        this.f4481i = jVar;
    }

    @Override // p1.a
    public final Object k(Object obj) {
        this.f4480h = obj;
        this.f4482j |= Integer.MIN_VALUE;
        return this.f4481i.a(0.0f, this);
    }
}
