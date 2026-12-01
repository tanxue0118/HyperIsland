package p058z;

import C.C0006d;
import C.r;
import O.o;
import V.I;
import p025j1.l;
import p040q.i;
import p042r.y;
import v1.a;
import v1.e;
import w1.j;

/* JADX INFO: renamed from: z.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0366h extends j implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f5606e;
    public final /* synthetic */ o f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f5607g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ I f5608h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0359a f5609i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0363e f5610j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ y f5611k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ i f5612l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ K.a f5613m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f5614n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f5615o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0366h(a aVar, o oVar, boolean z2, I i2, C0359a c0359a, C0363e c0363e, y yVar, i iVar, K.a aVar2, int i3, int i4) {
        super(2);
        this.f5606e = aVar;
        this.f = oVar;
        this.f5607g = z2;
        this.f5608h = i2;
        this.f5609i = c0359a;
        this.f5610j = c0363e;
        this.f5611k = yVar;
        this.f5612l = iVar;
        this.f5613m = aVar2;
        this.f5614n = i3;
        this.f5615o = i4;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iO = C0006d.O(this.f5614n | 1);
        K.a aVar = this.f5613m;
        y yVar = this.f5611k;
        v.a(this.f5606e, this.f, this.f5607g, this.f5608h, this.f5609i, this.f5610j, yVar, this.f5612l, aVar, (r) obj, iO, this.f5615o);
        return l.f3281a;
    }
}
