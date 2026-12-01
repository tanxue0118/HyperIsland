package p038p;

import U.c;
import o1.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4296h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ long f4297i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ i0 f4298j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(i0 i0Var, d dVar) {
        super(2, dVar);
        this.f4298j = i0Var;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        h0 h0Var = new h0(this.f4298j, dVar);
        h0Var.f4297i = ((c) obj).f1681a;
        return h0Var;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        long j2 = ((c) obj).f1681a;
        h0 h0Var = new h0(this.f4298j, (d) obj2);
        h0Var.f4297i = j2;
        return h0Var.k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f4296h;
        if (i2 == 0) {
            p000a.a.V(obj);
            long j2 = this.f4297i;
            q0 q0Var = this.f4298j.f4310F;
            this.f4296h = 1;
            obj = androidx.compose.foundation.gestures.a.a(q0Var, j2, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
        }
        return obj;
    }
}
