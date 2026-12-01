package p022i1;

import B.a;
import C.C0046x0;
import C.r;
import V.AbstractC0106m;
import V.q;
import android.content.res.Configuration;
import p019h1.I;
import p027k0.X;
import p045s0.F;
import p055x0.l;
import p058z.AbstractC0369k;
import p058z.C0367i;
import p058z.L;
import p058z.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0367i f2917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0367i f2918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final L f2919c;

    static {
        long j2 = a.f2912a;
        long j3 = q.f1771c;
        long jC = AbstractC0106m.c(4294440953L);
        long jC2 = AbstractC0106m.c(4279309080L);
        long jC3 = AbstractC0106m.c(4279309080L);
        long jC4 = AbstractC0106m.c(4294046453L);
        long jC5 = AbstractC0106m.c(4287270809L);
        long jC6 = AbstractC0106m.c(4293783281L);
        long j4 = a.f2916e;
        f2917a = AbstractC0369k.c(j2, j3, jC, jC2, j3, jC3, jC4, jC5, j4, jC6, -138928132);
        long j5 = a.f2913b;
        long j6 = q.f1770b;
        long jC7 = AbstractC0106m.c(4294112245L);
        long jC8 = AbstractC0106m.c(4279703580L);
        long jC9 = AbstractC0106m.c(4294112245L);
        long jC10 = AbstractC0106m.c(4280427561L);
        long jC11 = AbstractC0106m.c(4288323754L);
        long jC12 = AbstractC0106m.c(4280953905L);
        f2918b = new C0367i(j5, j3, a.f54m, a.f48g, a.f45c, a.f56o, a.f49h, a.f57p, a.f50i, a.f65x, a.f51j, a.f66y, a.f52k, j6, jC7, jC8, jC9, jC10, jC11, j5, a.f46d, a.f44b, j4, a.f47e, a.f43a, a.f, a.f53l, jC12, a.f55n, a.f58q, a.f64w, a.f59r, a.f60s, a.f61t, a.f62u, a.f63v);
        F f = new F(0L, p000a.a.w(30), l.f5372i, p000a.a.w(0), 0, 0L, 16777081);
        F f2 = new F(0L, p000a.a.w(20), l.f5371h, 0L, 0, 0L, 16777209);
        long jW = p000a.a.w(16);
        l lVar = l.f5370g;
        f2919c = new L(f, f2, new F(0L, jW, lVar, 0L, 0, 0L, 16777209), new F(0L, p000a.a.w(14), lVar, 0L, 0, 0L, 16777209), new F(0L, p000a.a.w(14), null, 0L, 0, 0L, 16777213), new F(0L, p000a.a.v(12.5d), null, 0L, 0, 0L, 16777213), new F(0L, p000a.a.w(11), lVar, p000a.a.v(0.6d), 0, 0L, 16777081), 12887);
    }

    public static final void a(boolean z2, K.a aVar, r rVar, int i2) {
        rVar.R(2026371897);
        int i3 = (i2 & 6) == 0 ? i2 | 2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= rVar.h(aVar) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && rVar.y()) {
            rVar.L();
        } else {
            rVar.N();
            if ((i2 & 1) == 0 || rVar.x()) {
                z2 = (((Configuration) rVar.k(X.f3446a)).uiMode & 48) == 32;
            } else {
                rVar.L();
            }
            int i4 = i3 & (-15);
            rVar.r();
            s.a(z2 ? f2918b : f2917a, null, f2919c, aVar, rVar, ((i4 << 6) & 7168) | 384);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new I(z2, aVar, i2, 1);
        }
    }
}
