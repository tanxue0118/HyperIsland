package I0;

import F1.InterfaceC0075w;

/* JADX INFO: loaded from: classes.dex */
public final class g extends p1.i implements v1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1058h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f1059i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ x f1060j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(x xVar, p035n1.d dVar) {
        super(2, dVar);
        this.f1060j = xVar;
    }

    @Override // p1.a
    public final p035n1.d b(Object obj, p035n1.d dVar) {
        g gVar = new g(this.f1060j, dVar);
        gVar.f1059i = obj;
        return gVar;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((g) b((InterfaceC0075w) obj, (p035n1.d) obj2)).k(p025j1.l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    /* JADX WARN: Code duplicated, block: B:15:0x0047 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x005a  */
    /* JADX WARN: Code duplicated, block: B:20:0x005e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0045 -> B:16:0x0048). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p1.a
    public final java.lang.Object k(java.lang.Object r9) {
        /*
            r8 = this;
            o1.a r0 = o1.a.f4158d
            int r1 = r8.f1058h
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r8.f1059i
            F1.w r1 = (F1.InterfaceC0075w) r1
            p000a.a.V(r9)
            goto L48
        L11:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L19:
            p000a.a.V(r9)
            java.lang.Object r9 = r8.f1059i
            F1.w r9 = (F1.InterfaceC0075w) r9
            r1 = r9
        L21:
            boolean r9 = F1.AbstractC0077y.l(r1)
            if (r9 == 0) goto L68
            I0.f r9 = I0.f.f
            r8.f1059i = r1
            r8.f1058h = r2
            n1.i r3 = r8.f4494e
            w1.i.b(r3)
            k0.t0 r4 = p027k0.C0229t0.f3599d
            n1.g r4 = r3.k(r4)
            if (r4 != 0) goto L62
            w1.i.b(r3)
            C.d0 r3 = C.C0006d.A(r3)
            java.lang.Object r9 = r3.p(r9, r8)
            if (r9 != r0) goto L48
            return r0
        L48:
            I0.x r9 = r8.f1060j
            int[] r3 = r9.f1091D
            r4 = 0
            r5 = r3[r4]
            r6 = r3[r2]
            android.view.View r7 = r9.f1095o
            r7.getLocationOnScreen(r3)
            r4 = r3[r4]
            if (r5 != r4) goto L5e
            r3 = r3[r2]
            if (r6 == r3) goto L21
        L5e:
            r9.j()
            goto L21
        L62:
            java.lang.ClassCastException r8 = new java.lang.ClassCastException
            r8.<init>()
            throw r8
        L68:
            j1.l r8 = p025j1.l.f3281a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.g.k(java.lang.Object):java.lang.Object");
    }
}
