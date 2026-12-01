package p036o;

import C.r;
import O.o;
import p025j1.l;
import p050v.c;
import v1.a;
import v1.f;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class i extends j implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f4126e;
    public final /* synthetic */ boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o f4127g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f f4128h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ j f4129i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i(c cVar, boolean z2, o oVar, f fVar, a aVar) {
        super(3);
        this.f4126e = cVar;
        this.f = z2;
        this.f4127g = oVar;
        this.f4128h = fVar;
        this.f4129i = (j) aVar;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [v1.a, w1.j] */
    @Override // v1.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        c cVar = (c) obj;
        r rVar = (r) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= rVar.f(cVar) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && rVar.y()) {
            rVar.L();
        } else {
            String str = (String) this.f4126e.g(rVar, 0);
            if (E1.i.o0(str)) {
                throw new IllegalStateException("Label must not be blank");
            }
            r.b(str, this.f, cVar, this.f4127g, this.f4128h, this.f4129i, rVar, (iIntValue << 6) & 896);
        }
        return l.f3281a;
    }
}
