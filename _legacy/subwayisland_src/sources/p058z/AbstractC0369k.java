package p058z;

import B.b;
import C.Y0;
import C.r;
import V.q;
import com.subwayisland.XposedInit;
import p030m.AbstractC0248g;

/* JADX INFO: renamed from: z.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0369k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y0 f5664a = new Y0(C0368j.f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Y0 f5665b = new Y0(C0368j.f5652g);

    public static final long a(C0367i c0367i, int i2) {
        switch (AbstractC0248g.b(i2)) {
            case 0:
                return c0367i.f5639n;
            case 1:
                return c0367i.f5648w;
            case 2:
                return c0367i.f5650y;
            case 3:
                return c0367i.f5647v;
            case 4:
                return c0367i.f5631e;
            case 5:
                return c0367i.f5646u;
            case 6:
                return c0367i.f5640o;
            case 7:
                return c0367i.f5649x;
            case XposedInit.$stable /* 8 */:
                return c0367i.f5651z;
            case 9:
                return c0367i.f5628b;
            case 10:
                return c0367i.f5630d;
            case 11:
            case 12:
            case 15:
            case 16:
            case 21:
            case 22:
            case 27:
            case 28:
            case 32:
            case 33:
            default:
                return q.f1774g;
            case 13:
                return c0367i.f5632g;
            case 14:
                return c0367i.f5634i;
            case 17:
                return c0367i.f5642q;
            case 18:
                return c0367i.f5644s;
            case 19:
                return c0367i.f5636k;
            case 20:
                return c0367i.f5638m;
            case 23:
                return c0367i.f5616A;
            case 24:
                return c0367i.f5617B;
            case 25:
                return c0367i.f5627a;
            case 26:
                return c0367i.f5629c;
            case 29:
                return c0367i.f5618C;
            case 30:
                return c0367i.f;
            case 31:
                return c0367i.f5633h;
            case 34:
                return c0367i.f5641p;
            case 35:
                return c0367i.f5619D;
            case 36:
                return c0367i.f5621F;
            case 37:
                return c0367i.f5622G;
            case 38:
                return c0367i.f5623H;
            case 39:
                return c0367i.f5624I;
            case 40:
                return c0367i.f5625J;
            case 41:
                return c0367i.f5620E;
            case 42:
                return c0367i.f5645t;
            case 43:
                return c0367i.f5643r;
            case 44:
                return c0367i.f5635j;
            case 45:
                return c0367i.f5637l;
        }
    }

    public static final long b(int i2, r rVar) {
        return a((C0367i) rVar.k(f5664a), i2);
    }

    public static C0367i c(long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, int i2) {
        long j12 = (i2 & 1) != 0 ? b.f94t : j2;
        return new C0367i(j12, (i2 & 2) != 0 ? b.f84j : j3, b.f95u, b.f85k, b.f80e, b.f97w, b.f86l, b.f98x, b.f87m, b.f74H, b.f90p, b.f75I, b.f91q, (i2 & 8192) != 0 ? b.f76a : j4, (i2 & 16384) != 0 ? b.f81g : j5, (32768 & i2) != 0 ? b.f99y : j6, (65536 & i2) != 0 ? b.f88n : j7, (131072 & i2) != 0 ? b.f73G : j8, (262144 & i2) != 0 ? b.f89o : j9, j12, b.f, b.f79d, (4194304 & i2) != 0 ? b.f77b : j10, b.f82h, b.f78c, b.f83i, b.f92r, (i2 & 134217728) != 0 ? b.f93s : j11, b.f96v, b.f100z, b.f72F, b.f67A, b.f68B, b.f69C, b.f70D, b.f71E);
    }
}
