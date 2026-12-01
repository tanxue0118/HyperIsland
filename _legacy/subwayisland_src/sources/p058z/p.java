package p058z;

import U.f;
import X.d;
import p000a.a;
import p025j1.l;
import v1.c;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class p extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f5674e;
    public final /* synthetic */ long f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(float f, long j2) {
        super(1);
        this.f5674e = f;
        this.f = j2;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        d dVar = (d) obj;
        float f = this.f5674e;
        float f2 = 2;
        dVar.j(this.f, a.b(0.0f, dVar.j0(f) / f2), a.b(f.d(dVar.a()), dVar.j0(f) / f2), dVar.j0(f), 0, 1.0f, null, 3);
        return l.f3281a;
    }
}
