package p058z;

import C.r;
import I0.k;
import K.a;
import K.f;
import p025j1.l;
import p042r.y;
import v1.e;
import w1.j;

/* JADX INFO: renamed from: z.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0365g extends j implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f5604e;
    public final /* synthetic */ y f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a f5605g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0365g(long j2, y yVar, a aVar) {
        super(2);
        this.f5604e = j2;
        this.f = yVar;
        this.f5605g = aVar;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        r rVar = (r) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && rVar.y()) {
            rVar.L();
        } else {
            A.a.a(this.f5604e, ((L) rVar.k(M.f5581a)).f5578m, f.b(1327513942, new k(this.f, 3, this.f5605g), rVar), rVar, 384);
        }
        return l.f3281a;
    }
}
