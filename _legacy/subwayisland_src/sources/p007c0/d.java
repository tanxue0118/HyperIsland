package p007c0;

import C.C0034r0;
import E0.n;
import F1.InterfaceC0075w;
import o1.a;
import p1.c;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f2369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f2370b = new C0034r0(7, this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC0075w f2371c;

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(long j2, long j3, c cVar) throws Throwable {
        b bVar;
        long j4;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i2 = bVar.f2365i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.f2365i = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, cVar);
            }
        } else {
            bVar = new b(this, cVar);
        }
        b bVar2 = bVar;
        Object objA0 = bVar2.f2363g;
        a aVar = a.f4158d;
        int i3 = bVar2.f2365i;
        if (i3 == 0) {
            p000a.a.V(objA0);
            g gVar = this.f2369a;
            g gVar2 = null;
            if (gVar != null && gVar.f1557p) {
                gVar2 = (g) p000a.a.r(gVar);
            }
            g gVar3 = gVar2;
            if (gVar3 != null) {
                bVar2.f2365i = 1;
                objA0 = gVar3.a0(j2, j3, bVar2);
                if (objA0 == aVar) {
                    return aVar;
                }
            } else {
                j4 = 0;
            }
            return new n(j4);
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p000a.a.V(objA0);
        j4 = ((n) objA0).f739a;
        return new n(j4);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j2, c cVar) throws Throwable {
        c cVar2;
        long j3;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i2 = cVar2.f2368i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar2.f2368i = i2 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(this, cVar);
            }
        } else {
            cVar2 = new c(this, cVar);
        }
        Object objF = cVar2.f2366g;
        a aVar = a.f4158d;
        int i3 = cVar2.f2368i;
        if (i3 == 0) {
            p000a.a.V(objF);
            g gVar = this.f2369a;
            g gVar2 = null;
            if (gVar != null && gVar.f1557p) {
                gVar2 = (g) p000a.a.r(gVar);
            }
            if (gVar2 != null) {
                cVar2.f2368i = 1;
                objF = gVar2.f(j2, cVar2);
                if (objF == aVar) {
                    return aVar;
                }
            } else {
                j3 = 0;
            }
            return new n(j3);
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p000a.a.V(objF);
        j3 = ((n) objF).f739a;
        return new n(j3);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [v1.a, w1.j] */
    public final InterfaceC0075w c() {
        InterfaceC0075w interfaceC0075w = (InterfaceC0075w) this.f2370b.d();
        if (interfaceC0075w != null) {
            return interfaceC0075w;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }
}
