package o1;

import p035n1.d;
import p1.g;
import v1.e;
import w1.i;
import w1.w;

/* JADX INFO: loaded from: classes.dex */
public final class b extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4161e;
    public final /* synthetic */ e f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f4162g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, d dVar2, e eVar) {
        super(dVar);
        this.f = eVar;
        this.f4162g = dVar2;
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        int i2 = this.f4161e;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f4161e = 2;
            p000a.a.V(obj);
            return obj;
        }
        this.f4161e = 1;
        p000a.a.V(obj);
        e eVar = this.f;
        i.c(eVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
        w.d(2, eVar);
        return eVar.g(this.f4162g, this);
    }
}
