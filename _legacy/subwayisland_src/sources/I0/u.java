package I0;

import C.C0006d;
import p027k0.C0210j0;

/* JADX INFO: loaded from: classes.dex */
public final class u extends w1.j implements v1.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1080e;
    public final /* synthetic */ int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f1081g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(int i2, int i3, Object obj) {
        super(2);
        this.f1080e = i3;
        this.f1081g = obj;
        this.f = i2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        int i2 = this.f1080e;
        C.r rVar = (C.r) obj;
        ((Number) obj2).intValue();
        switch (i2) {
            case 0:
                ((x) this.f1081g).a(C0006d.O(this.f | 1), rVar);
                break;
            case 1:
                ((C0210j0) this.f1081g).a(C0006d.O(this.f | 1), rVar);
                break;
            default:
                p042r.m.a((O.o) this.f1081g, rVar, C0006d.O(this.f | 1));
                break;
        }
        return p025j1.l.f3281a;
    }
}
