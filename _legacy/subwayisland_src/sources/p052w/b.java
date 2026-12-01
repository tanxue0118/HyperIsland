package p052w;

import E0.a;
import E0.c;
import E0.j;
import p033n.AbstractC0278w;
import p045s0.F;
import p055x0.d;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static b f5040h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f5041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F f5042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f5043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f5044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F f5045e;
    public float f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f5046g = Float.NaN;

    public b(j jVar, F f, c cVar, d dVar) {
        this.f5041a = jVar;
        this.f5042b = f;
        this.f5043c = cVar;
        this.f5044d = dVar;
        this.f5045e = AbstractC0278w.m(f, jVar);
    }

    public final long a(long j2, int i2) {
        int i3;
        float f = this.f5046g;
        float f2 = this.f;
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            String str = c.f5047a;
            long jB = p004b0.c.b(0, 0, 15);
            c cVar = this.f5043c;
            float fB = p032m1.b.a(str, this.f5045e, jB, cVar, this.f5044d, 1).b();
            float fB2 = p032m1.b.a(c.f5048b, this.f5045e, p004b0.c.b(0, 0, 15), cVar, this.f5044d, 2).b() - fB;
            this.f5046g = fB;
            this.f = fB2;
            f2 = fB2;
            f = fB;
        }
        if (i2 != 1) {
            int iRound = Math.round((f2 * (i2 - 1)) + f);
            i3 = iRound >= 0 ? iRound : 0;
            int iG = a.g(j2);
            if (i3 > iG) {
                i3 = iG;
            }
        } else {
            i3 = a.i(j2);
        }
        return p004b0.c.a(a.j(j2), a.h(j2), i3, a.g(j2));
    }
}
