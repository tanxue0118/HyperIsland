package p033n;

import A0.i;
import U.d;
import V.C0098e;
import V.C0103j;
import X.b;
import X.f;
import p024j0.B;
import p025j1.l;
import v1.c;
import w1.j;
import w1.t;

/* JADX INFO: renamed from: n.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0275t extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f4047e;
    public final /* synthetic */ t f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f4048g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0103j f4049h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0275t(d dVar, t tVar, long j2, C0103j c0103j) {
        super(1);
        this.f4047e = dVar;
        this.f = tVar;
        this.f4048g = j2;
        this.f4049h = c0103j;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        B b2 = (B) obj;
        b2.b();
        d dVar = this.f4047e;
        t tVar = this.f;
        long j2 = this.f4048g;
        C0103j c0103j = this.f4049h;
        b bVar = b2.f3029d;
        i iVar = (i) bVar.f1931e.f40a;
        float f = dVar.f1683a;
        float f2 = dVar.f1684b;
        iVar.C(f, f2);
        try {
            bVar.f1930d.f1928c.j((C0098e) tVar.f5165d, 0L, j2, 0L, j2, bVar.e(null, f.f1934b, 1.0f, c0103j, 3, 1));
            return l.f3281a;
        } finally {
            ((i) bVar.f1931e.f40a).C(-f, -f2);
        }
    }
}
