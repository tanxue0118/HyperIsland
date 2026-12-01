package p038p;

import p040q.b;
import p1.c;

/* JADX INFO: loaded from: classes.dex */
public final class G extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i0 f4206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public r f4207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f4208i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f4209j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ i0 f4210k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4211l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(i0 i0Var, c cVar) {
        super(cVar);
        this.f4210k = i0Var;
    }

    @Override // p1.a
    public final Object k(Object obj) {
        this.f4209j = obj;
        this.f4211l |= Integer.MIN_VALUE;
        return i0.z0(this.f4210k, null, this);
    }
}
