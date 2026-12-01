package p033n;

import V.K;
import X.d;
import p024j0.B;
import p025j1.l;
import v1.c;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class r extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ K f4044e;
    public final /* synthetic */ long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f4045g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ X.c f4046h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(K k2, long j2, long j3, X.c cVar) {
        super(1);
        this.f4044e = k2;
        this.f = j2;
        this.f4045g = j3;
        this.f4046h = cVar;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        B b2 = (B) obj;
        b2.b();
        d.v(b2, this.f4044e, this.f, this.f4045g, 0.0f, this.f4046h, 104);
        return l.f3281a;
    }
}
