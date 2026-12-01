package p046t;

import C.C0034r0;
import p033n.C0281z;
import p036o.p;
import p040q.i;
import p041q0.e;
import p041q0.h;
import p041q0.o;
import p041q0.q;
import p041q0.r;
import v1.c;

/* JADX INFO: loaded from: classes.dex */
public final class a extends C0281z {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public boolean f4879K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public c f4880L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final C0034r0 f4881M;

    public a(boolean z2, i iVar, boolean z3, e eVar, c cVar) {
        super(iVar, null, z3, null, eVar, new p(cVar, z2));
        this.f4879K = z2;
        this.f4880L = cVar;
        this.f4881M = new C0034r0(17, this);
    }

    @Override // p033n.C0281z
    public final void y0(h hVar) {
        p043r0.a aVar = this.f4879K ? p043r0.a.f4677d : p043r0.a.f4678e;
        C1.c[] cVarArr = q.f4596a;
        r rVar = o.f4594z;
        C1.c cVar = q.f4596a[22];
        rVar.a(hVar, aVar);
    }
}
