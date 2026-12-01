package p033n;

import F1.InterfaceC0075w;
import o1.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3923h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Z f3924i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(Z z2, d dVar) {
        super(2, dVar);
        this.f3924i = z2;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new Y(this.f3924i, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) throws Throwable {
        ((Y) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
        return a.f4158d;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    /* JADX WARN: Code duplicated, block: B:15:0x002d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0032  */
    /* JADX WARN: Code duplicated, block: B:20:0x0048 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0030 -> B:11:0x0021). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0046 -> B:21:0x0049). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:18:0x0032
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p1.a
    public final java.lang.Object k(java.lang.Object r6) throws java.lang.Throwable {
        /*
            r5 = this;
            o1.a r0 = o1.a.f4158d
            int r1 = r5.f3923h
            r2 = 1
            r3 = 2
            n.Z r4 = r5.f3924i
            if (r1 == 0) goto L1e
            if (r1 == r2) goto L1a
            if (r1 != r3) goto L12
            p000a.a.V(r6)
            goto L49
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1a:
            p000a.a.V(r6)
            goto L2e
        L1e:
            p000a.a.V(r6)
        L21:
            H1.b r6 = r4.f3932H
            if (r6 == 0) goto L2e
            r5.f3923h = r2
            java.lang.Object r6 = r6.f(r5)
            if (r6 != r0) goto L2e
            return r0
        L2e:
            A0.i r6 = r4.f3927C
            if (r6 == 0) goto L21
            r5.f3923h = r3
            n1.i r6 = r5.f4494e
            w1.i.b(r6)
            C.d0 r6 = C.C0006d.A(r6)
            C.e0 r1 = new C.e0
            r1.<init>(r2)
            java.lang.Object r6 = r6.p(r1, r5)
            if (r6 != r0) goto L49
            return r0
        L49:
            A0.i r6 = r4.f3927C
            if (r6 == 0) goto L21
            java.lang.Object r6 = r6.f33e
            android.widget.Magnifier r6 = (android.widget.Magnifier) r6
            r6.update()
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: p033n.Y.k(java.lang.Object):java.lang.Object");
    }
}
