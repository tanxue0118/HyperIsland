package p038p;

import p1.c;
import v1.a;

/* JADX INFO: loaded from: classes.dex */
public final class C0 extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public E0 f4183g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p025j1.c f4184h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f4185i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f4186j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f4187k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ E0 f4188l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4189m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0(E0 e2, c cVar) {
        super(cVar);
        this.f4188l = e2;
    }

    @Override // p1.a
    public final Object k(Object obj) {
        this.f4187k = obj;
        this.f4189m |= Integer.MIN_VALUE;
        return this.f4188l.a(null, null, this);
    }
}
