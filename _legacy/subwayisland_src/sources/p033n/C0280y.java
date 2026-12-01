package p033n;

import F1.AbstractC0077y;
import U.c;
import o1.a;
import p025j1.l;
import p035n1.d;
import p038p.P;
import p1.i;
import v1.f;

/* JADX INFO: renamed from: n.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0280y extends i implements f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4065h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ P f4066i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ long f4067j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0281z f4068k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0280y(C0281z c0281z, d dVar) {
        super(3, dVar);
        this.f4068k = c0281z;
    }

    @Override // v1.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        long j2 = ((c) obj2).f1681a;
        C0280y c0280y = new C0280y(this.f4068k, (d) obj3);
        c0280y.f4066i = (P) obj;
        c0280y.f4067j = j2;
        return c0280y.k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        Object objC;
        a aVar = a.f4158d;
        int i2 = this.f4065h;
        l lVar = l.f3281a;
        if (i2 == 0) {
            p000a.a.V(obj);
            P p2 = this.f4066i;
            long j2 = this.f4067j;
            C0281z c0281z = this.f4068k;
            if (c0281z.f4083w) {
                this.f4065h = 1;
                p040q.i iVar = c0281z.f4079s;
                if (iVar == null || (objC = AbstractC0077y.c(new C0260d(p2, j2, iVar, c0281z, null), this)) != aVar) {
                    objC = lVar;
                }
                if (objC == aVar) {
                    return aVar;
                }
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
