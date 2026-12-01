package p036o;

import C.C0006d;
import C.C0012g;
import C.r;
import K.a;
import O.o;
import p025j1.c;
import p025j1.l;
import p054x.C0344p;
import p054x.Y;
import p058z.C0367i;
import p058z.L;
import p058z.s;
import p058z.z;
import v1.e;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class q extends j implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4149e;
    public final /* synthetic */ Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f4150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f4151h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f4152i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ c f4153j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(o oVar, C0344p c0344p, v1.c cVar, a aVar, int i2) {
        super(2);
        this.f4149e = 1;
        this.f = oVar;
        this.f4151h = c0344p;
        this.f4152i = cVar;
        this.f4153j = aVar;
        this.f4150g = i2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        switch (this.f4149e) {
            case 0:
                ((Number) obj2).intValue();
                int iO = C0006d.O(this.f4150g | 1);
                C0012g c0012g = (C0012g) this.f4153j;
                r.c((h) this.f4151h, (v1.a) this.f4152i, (o) this.f, c0012g, (r) obj, iO);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iO2 = C0006d.O(this.f4150g | 1);
                a aVar = (a) this.f4153j;
                Y.c((o) this.f, (C0344p) this.f4151h, (v1.c) this.f4152i, aVar, (r) obj, iO2);
                break;
            default:
                ((Number) obj2).intValue();
                int iO3 = C0006d.O(this.f4150g | 1);
                a aVar2 = (a) this.f4153j;
                s.a((C0367i) this.f4151h, (z) this.f4152i, (L) this.f, aVar2, (r) obj, iO3);
                break;
        }
        return l.f3281a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(Object obj, Object obj2, Object obj3, c cVar, int i2, int i3) {
        super(2);
        this.f4149e = i3;
        this.f4151h = obj;
        this.f4152i = obj2;
        this.f = obj3;
        this.f4153j = cVar;
        this.f4150g = i2;
    }
}
