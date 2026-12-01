package o1;

import p035n1.d;
import p035n1.i;
import v1.e;
import w1.w;

/* JADX INFO: loaded from: classes.dex */
public final class c extends p1.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4163g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e f4164h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d f4165i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, i iVar, e eVar, d dVar2) {
        super(dVar, iVar);
        this.f4164h = eVar;
        this.f4165i = dVar2;
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        int i2 = this.f4163g;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f4163g = 2;
            p000a.a.V(obj);
            return obj;
        }
        this.f4163g = 1;
        p000a.a.V(obj);
        e eVar = this.f4164h;
        w1.i.c(eVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
        w.d(2, eVar);
        return eVar.g(this.f4165i, this);
    }
}
