package p054x;

import o1.a;
import p010d0.B;
import p025j1.l;
import p035n1.d;
import p1.h;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class G extends h implements e {
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f5188g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0352y f5189h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(C0352y c0352y, d dVar) {
        super(dVar);
        this.f5189h = c0352y;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        G g2 = new G(this.f5189h, dVar);
        g2.f5188g = obj;
        return g2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) throws Throwable {
        ((G) b((B) obj, (d) obj2)).k(l.f3281a);
        return a.f4158d;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002b -> B:12:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x002d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p1.a
    public final java.lang.Object k(java.lang.Object r5) throws java.lang.Throwable {
        /*
            r4 = this;
            o1.a r0 = o1.a.f4158d
            int r1 = r4.f
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r4.f5188g
            d0.B r1 = (p010d0.B) r1
            p000a.a.V(r5)
            goto L2e
        L11:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L19:
            p000a.a.V(r5)
            java.lang.Object r5 = r4.f5188g
            d0.B r5 = (p010d0.B) r5
            r1 = r5
        L21:
            d0.j r5 = p010d0.j.f2449d
            r4.f5188g = r1
            r4.f = r2
            java.lang.Object r5 = r1.b(r5, r4)
            if (r5 != r0) goto L2e
            return r0
        L2e:
            d0.i r5 = (p010d0.i) r5
            boolean r5 = p054x.Y.s(r5)
            r5 = r5 ^ r2
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            x.y r3 = r4.f5189h
            r3.j(r5)
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: p054x.G.k(java.lang.Object):java.lang.Object");
    }
}
