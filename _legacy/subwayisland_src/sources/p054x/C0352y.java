package p054x;

import I0.b;
import T.r;
import p025j1.l;
import v1.c;
import w1.i;
import w1.j;

/* JADX INFO: renamed from: x.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0352y extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5355e;
    public final /* synthetic */ W f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0352y(W w2, int i2) {
        super(1);
        this.f5355e = i2;
        this.f = w2;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        C0343o c0343o;
        C0343o c0343o2;
        boolean z2;
        switch (this.f5355e) {
            case 0:
                return new b(2, this.f);
            case 1:
                long jLongValue = ((Number) obj).longValue();
                W w2 = this.f;
                if (w2.f5234a.a().a(jLongValue)) {
                    w2.n();
                    w2.p();
                }
                return l.f3281a;
            case 2:
                long jLongValue2 = ((Number) obj).longValue();
                W w3 = this.f;
                if (w3.f5234a.a().a(jLongValue2)) {
                    w3.i();
                    w3.m(null);
                }
                return l.f3281a;
            case 3:
                long jLongValue3 = ((Number) obj).longValue();
                W w4 = this.f;
                C0344p c0344pE = w4.e();
                if (c0344pE != null && (c0343o2 = c0344pE.f5330a) != null && jLongValue3 == c0343o2.f5329c) {
                    w4.f5246n.setValue(null);
                }
                C0344p c0344pE2 = w4.e();
                if (c0344pE2 != null && (c0343o = c0344pE2.f5331b) != null && jLongValue3 == c0343o.f5329c) {
                    w4.f5247o.setValue(null);
                }
                if (w4.f5234a.a().a(jLongValue3)) {
                    w4.p();
                }
                return l.f3281a;
            case 4:
                p018h0.j jVar = (p018h0.j) obj;
                W w5 = this.f;
                w5.f5243k = jVar;
                if (w5.d() && w5.e() != null) {
                    U.c cVar = jVar != null ? new U.c(jVar.z(0L)) : null;
                    if (!i.a(w5.f5242j, cVar)) {
                        w5.f5242j = cVar;
                        w5.n();
                        w5.p();
                    }
                }
                return l.f3281a;
            case 5:
                r rVar = (r) obj;
                boolean zA = rVar.a();
                W w6 = this.f;
                if (!zA && w6.d()) {
                    w6.i();
                }
                w6.f5241i.setValue(Boolean.valueOf(rVar.a()));
                return l.f3281a;
            case 6:
                this.f.l(((Boolean) obj).booleanValue());
                return l.f3281a;
            case 7:
                if (p050v.i.f4972a.a(((p004b0.b) obj).f2347a) == 17) {
                    this.f.b();
                    z2 = true;
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            default:
                this.f.m((C0344p) obj);
                return l.f3281a;
        }
    }
}
