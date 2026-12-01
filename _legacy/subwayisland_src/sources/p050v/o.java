package p050v;

import p010d0.B;
import p010d0.s;
import p025j1.l;
import p035n1.d;
import p1.h;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class o extends h implements e {
    public s f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f4986h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ q f4987i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar, d dVar) {
        super(dVar);
        this.f4987i = qVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        o oVar = new o(this.f4987i, dVar);
        oVar.f4986h = obj;
        return oVar;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((o) b((B) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x005e  */
    /* JADX WARN: Code duplicated, block: B:21:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0073 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0050 -> B:17:0x0053). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:29:0x0073
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p1.a
    public final java.lang.Object k(java.lang.Object r13) {
        /*
            r12 = this;
            o1.a r0 = o1.a.f4158d
            int r1 = r12.f4985g
            r2 = 1
            r3 = 2
            v.q r4 = r12.f4987i
            if (r1 == 0) goto L28
            if (r1 == r2) goto L20
            if (r1 != r3) goto L18
            d0.s r1 = r12.f
            java.lang.Object r2 = r12.f4986h
            d0.B r2 = (p010d0.B) r2
            p000a.a.V(r13)
            goto L53
        L18:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L20:
            java.lang.Object r1 = r12.f4986h
            d0.B r1 = (p010d0.B) r1
            p000a.a.V(r13)
            goto L3b
        L28:
            p000a.a.V(r13)
            java.lang.Object r13 = r12.f4986h
            r1 = r13
            d0.B r1 = (p010d0.B) r1
            r12.f4986h = r1
            r12.f4985g = r2
            java.lang.Object r13 = p038p.A0.b(r1, r12, r3)
            if (r13 != r0) goto L3b
            return r0
        L3b:
            d0.s r13 = (p010d0.s) r13
            long r5 = r13.f2462c
            r4.e()
            r2 = r1
            r1 = r13
        L44:
            r12.f4986h = r2
            r12.f = r1
            r12.f4985g = r3
            d0.j r13 = p010d0.j.f2450e
            java.lang.Object r13 = r2.b(r13, r12)
            if (r13 != r0) goto L53
            return r0
        L53:
            d0.i r13 = (p010d0.i) r13
            java.lang.Object r13 = r13.f2445a
            int r5 = r13.size()
            r6 = 0
        L5c:
            if (r6 >= r5) goto L76
            java.lang.Object r7 = r13.get(r6)
            d0.s r7 = (p010d0.s) r7
            long r8 = r7.f2460a
            long r10 = r1.f2460a
            boolean r8 = p010d0.r.a(r8, r10)
            if (r8 == 0) goto L73
            boolean r7 = r7.f2463d
            if (r7 == 0) goto L73
            goto L44
        L73:
            int r6 = r6 + 1
            goto L5c
        L76:
            r4.b()
            j1.l r12 = p025j1.l.f3281a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p050v.o.k(java.lang.Object):java.lang.Object");
    }
}
