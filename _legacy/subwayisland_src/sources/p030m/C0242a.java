package p030m;

import C.C0029o0;
import p025j1.l;
import p038p.l0;
import v1.c;
import w1.i;
import w1.j;
import w1.p;
import w1.q;

/* JADX INFO: renamed from: m.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0242a extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3786e;
    public final /* synthetic */ Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f3787g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f3788h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f3789i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0242a(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        super(1);
        this.f3786e = i2;
        this.f = obj;
        this.f3787g = obj2;
        this.f3788h = obj3;
        this.f3789i = obj4;
    }

    /* JADX WARN: Type inference failed for: r1v14, types: [v1.c, w1.j] */
    /* JADX WARN: Type inference failed for: r5v2, types: [v1.a, w1.j] */
    /* JADX WARN: Type inference failed for: r5v5, types: [v1.a, w1.j] */
    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f3786e) {
            case 0:
                C0250i c0250i = (C0250i) obj;
                C0245d c0245d = (C0245d) this.f;
                AbstractC0246e.i(c0250i, c0245d.f3802c);
                C0029o0 c0029o0 = c0250i.f3823e;
                Object objA = C0245d.a(c0245d, c0029o0.getValue());
                boolean zA = i.a(objA, c0029o0.getValue());
                c cVar = (c) this.f3788h;
                if (!zA) {
                    c0245d.f3802c.f3828e.setValue(objA);
                    ((C0252k) this.f3787g).f3828e.setValue(objA);
                    if (cVar != null) {
                        cVar.j(c0245d);
                    }
                    c0250i.f3826i.setValue(Boolean.FALSE);
                    c0250i.f3822d.d();
                    ((p) this.f3789i).f5161d = true;
                } else if (cVar != null) {
                    cVar.j(c0245d);
                }
                break;
            default:
                C0250i c0250i2 = (C0250i) obj;
                float fFloatValue = ((Number) c0250i2.f3823e.getValue()).floatValue();
                q qVar = (q) this.f;
                float f = fFloatValue - qVar.f5162d;
                float fA = ((l0) this.f3787g).a(f);
                qVar.f5162d = ((Number) c0250i2.f3823e.getValue()).floatValue();
                ((q) this.f3788h).f5162d = ((Number) ((j) c0250i2.f3819a.f).j(c0250i2.f)).floatValue();
                if (Math.abs(f - fA) > 0.5f) {
                    c0250i2.f3826i.setValue(Boolean.FALSE);
                    c0250i2.f3822d.d();
                }
                ((I1.i) this.f3789i).getClass();
                break;
        }
        return l.f3281a;
    }
}
