package p038p;

import p010d0.B;
import p025j1.l;
import p035n1.d;
import p035n1.i;
import p1.h;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class L extends h implements e {
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f4230g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i f4231h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h f4232i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public L(i iVar, e eVar, d dVar) {
        super(dVar);
        this.f4231h = iVar;
        this.f4232i = (h) eVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [p1.h, v1.e] */
    @Override // p1.a
    public final d b(Object obj, d dVar) {
        L l2 = new L(this.f4231h, this.f4232i, dVar);
        l2.f4230g = obj;
        return l2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((L) b((B) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [d0.B, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3, types: [d0.B, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [p1.h, v1.e] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0057 -> B:12:0x0028). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x006c -> B:12:0x0028). Please report as a decompilation issue!!! */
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
            int r1 = r8.f
            n1.i r2 = r8.f4231h
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L34
            if (r1 == r5) goto L2c
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            java.lang.Object r1 = r8.f4230g
            d0.B r1 = (p010d0.B) r1
            p000a.a.V(r9)
            goto L28
        L19:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L21:
            java.lang.Object r1 = r8.f4230g
            d0.B r1 = (p010d0.B) r1
            p000a.a.V(r9)     // Catch: java.util.concurrent.CancellationException -> L2a
        L28:
            r9 = r1
            goto L3b
        L2a:
            r9 = move-exception
            goto L5e
        L2c:
            java.lang.Object r1 = r8.f4230g
            d0.B r1 = (p010d0.B) r1
            p000a.a.V(r9)     // Catch: java.util.concurrent.CancellationException -> L2a
            goto L4f
        L34:
            p000a.a.V(r9)
            java.lang.Object r9 = r8.f4230g
            d0.B r9 = (p010d0.B) r9
        L3b:
            boolean r1 = F1.AbstractC0077y.m(r2)
            if (r1 == 0) goto L70
            p1.h r1 = r8.f4232i     // Catch: java.util.concurrent.CancellationException -> L5a
            r8.f4230g = r9     // Catch: java.util.concurrent.CancellationException -> L5a
            r8.f = r5     // Catch: java.util.concurrent.CancellationException -> L5a
            java.lang.Object r1 = r1.g(r9, r8)     // Catch: java.util.concurrent.CancellationException -> L5a
            if (r1 != r0) goto L4e
            return r0
        L4e:
            r1 = r9
        L4f:
            r8.f4230g = r1     // Catch: java.util.concurrent.CancellationException -> L2a
            r8.f = r4     // Catch: java.util.concurrent.CancellationException -> L2a
            java.lang.Object r9 = p032m1.b.c(r1, r8)     // Catch: java.util.concurrent.CancellationException -> L2a
            if (r9 != r0) goto L28
            return r0
        L5a:
            r1 = move-exception
            r7 = r1
            r1 = r9
            r9 = r7
        L5e:
            boolean r6 = F1.AbstractC0077y.m(r2)
            if (r6 == 0) goto L6f
            r8.f4230g = r1
            r8.f = r3
            java.lang.Object r9 = p032m1.b.c(r1, r8)
            if (r9 != r0) goto L28
            return r0
        L6f:
            throw r9
        L70:
            j1.l r8 = p025j1.l.f3281a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p038p.L.k(java.lang.Object):java.lang.Object");
    }
}
