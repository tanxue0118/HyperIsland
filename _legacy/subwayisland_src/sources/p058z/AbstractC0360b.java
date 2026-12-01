package p058z;

import B.d;
import C.r;
import V.q;
import p042r.y;

/* JADX INFO: renamed from: z.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0360b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f5586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f5587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f5588c;

    static {
        float f = 24;
        float f2 = 8;
        f5586a = new y(f, f2, f, f2);
        float f3 = 16;
        if (f3 < 0.0f) {
            throw new IllegalArgumentException("Start padding must be non-negative");
        }
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("Top padding must be non-negative");
        }
        if (f < 0.0f) {
            throw new IllegalArgumentException("End padding must be non-negative");
        }
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("Bottom padding must be non-negative");
        }
        float f4 = 12;
        if (f4 < 0.0f) {
            throw new IllegalArgumentException("Start padding must be non-negative");
        }
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("Top padding must be non-negative");
        }
        if (f4 < 0.0f) {
            throw new IllegalArgumentException("End padding must be non-negative");
        }
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("Bottom padding must be non-negative");
        }
        if (f4 < 0.0f) {
            throw new IllegalArgumentException("Start padding must be non-negative");
        }
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("Top padding must be non-negative");
        }
        if (f3 < 0.0f) {
            throw new IllegalArgumentException("End padding must be non-negative");
        }
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("Bottom padding must be non-negative");
        }
        f5587b = 58;
        f5588c = 40;
        float f5 = d.f103a;
    }

    public static C0359a a(long j2, long j3, r rVar, int i2) {
        long j4 = (i2 & 2) != 0 ? q.f1774g : j3;
        long j5 = q.f1774g;
        C0359a c0359aB = b((C0367i) rVar.k(AbstractC0369k.f5664a));
        long j6 = j2 != 16 ? j2 : c0359aB.f5582a;
        if (j4 == 16) {
            j4 = c0359aB.f5583b;
        }
        long j7 = j4;
        long j8 = j5 != 16 ? j5 : c0359aB.f5584c;
        if (j5 == 16) {
            j5 = c0359aB.f5585d;
        }
        return new C0359a(j6, j7, j8, j5);
    }

    public static C0359a b(C0367i c0367i) {
        C0359a c0359a = c0367i.f5626K;
        if (c0359a != null) {
            return c0359a;
        }
        float f = d.f103a;
        C0359a c0359a2 = new C0359a(AbstractC0369k.a(c0367i, 26), AbstractC0369k.a(c0367i, d.f108g), q.b(0.12f, AbstractC0369k.a(c0367i, d.f104b)), q.b(0.38f, AbstractC0369k.a(c0367i, d.f106d)));
        c0367i.f5626K = c0359a2;
        return c0359a2;
    }
}
