package p038p;

import F1.InterfaceC0075w;
import o1.a;
import p010d0.s;
import p025j1.l;
import p033n.C0280y;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class u0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4401h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0280y f4402i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ P f4403j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ s f4404k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(C0280y c0280y, P p2, s sVar, d dVar) {
        super(2, dVar);
        this.f4402i = c0280y;
        this.f4403j = p2;
        this.f4404k = sVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new u0(this.f4402i, this.f4403j, this.f4404k, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((u0) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f4401h;
        l lVar = l.f3281a;
        if (i2 == 0) {
            p000a.a.V(obj);
            long j2 = this.f4404k.f2462c;
            this.f4401h = 1;
            C0280y c0280y = this.f4402i;
            P p2 = this.f4403j;
            C0280y c0280y2 = new C0280y(c0280y.f4068k, this);
            c0280y2.f4066i = p2;
            c0280y2.f4067j = j2;
            if (c0280y2.k(lVar) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
        }
        return lVar;
    }
}
