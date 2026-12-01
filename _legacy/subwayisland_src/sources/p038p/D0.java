package p038p;

import p018h0.u;
import p018h0.v;
import p025j1.l;
import p030m.C0245d;
import p030m.C0253l;
import p058z.K;
import v1.c;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class D0 extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4191e = 1;
    public final /* synthetic */ float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f4192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f4193h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D0(v vVar, K k2, float f) {
        super(1);
        this.f4192g = vVar;
        this.f4193h = k2;
        this.f = f;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        long jRound;
        switch (this.f4191e) {
            case 0:
                long jLongValue = ((Number) obj).longValue();
                E0 e2 = (E0) this.f4192g;
                if (e2.f4198b == Long.MIN_VALUE) {
                    e2.f4198b = jLongValue;
                }
                float f = e2.f4201e;
                C0253l c0253l = new C0253l(f);
                float f2 = this.f;
                C0253l c0253l2 = E0.f;
                if (f2 == 0.0f) {
                    jRound = e2.f4197a.a(new C0253l(f), c0253l2, e2.f4199c);
                } else {
                    double d2 = (jLongValue - e2.f4198b) / f2;
                    if (Double.isNaN(d2)) {
                        throw new IllegalArgumentException("Cannot round NaN value.");
                    }
                    jRound = Math.round(d2);
                }
                long j2 = jRound;
                float f3 = ((C0253l) e2.f4197a.i(j2, c0253l, c0253l2, e2.f4199c)).f3832a;
                e2.f4199c = (C0253l) e2.f4197a.g(j2, c0253l, c0253l2, e2.f4199c);
                e2.f4198b = jLongValue;
                float f4 = e2.f4201e - f3;
                e2.f4201e = f3;
                ((c) this.f4193h).j(Float.valueOf(f4));
                return l.f3281a;
            default:
                u uVar = (u) obj;
                C0245d c0245d = ((K) this.f4193h).f5563t;
                u.f(uVar, (v) this.f4192g, (int) (c0245d != null ? ((Number) c0245d.c()).floatValue() : this.f), 0);
                return l.f3281a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D0(E0 e2, float f, c cVar) {
        super(1);
        this.f4192g = e2;
        this.f = f;
        this.f4193h = cVar;
    }
}
