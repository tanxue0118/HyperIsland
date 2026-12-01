package p033n;

import C1.c;
import O.n;
import p041q0.f;
import p041q0.h;
import p041q0.o;
import p041q0.q;
import p041q0.r;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends n implements p024j0.k0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public n0 f4002q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4003r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f4004s;

    @Override // p024j0.k0
    public final void U(h hVar) {
        c[] cVarArr = q.f4596a;
        r rVar = o.f4580l;
        c[] cVarArr2 = q.f4596a;
        c cVar = cVarArr2[6];
        rVar.a(hVar, Boolean.TRUE);
        f fVar = new f(new j0(this, 0), new j0(this, 1), this.f4003r);
        if (this.f4004s) {
            r rVar2 = o.f4584p;
            c cVar2 = cVarArr2[11];
            rVar2.a(hVar, fVar);
        } else {
            r rVar3 = o.f4583o;
            c cVar3 = cVarArr2[10];
            rVar3.a(hVar, fVar);
        }
    }
}
