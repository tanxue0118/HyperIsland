package p033n;

import p1.c;

/* JADX INFO: renamed from: n.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0266j extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0269m f3994g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f3995h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f3996i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0269m f3997j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3998k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0266j(C0269m c0269m, c cVar) {
        super(cVar);
        this.f3997j = c0269m;
    }

    @Override // p1.a
    public final Object k(Object obj) {
        this.f3996i = obj;
        this.f3998k |= Integer.MIN_VALUE;
        return this.f3997j.f(0L, null, this);
    }
}
