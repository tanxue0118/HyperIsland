package p038p;

import F1.InterfaceC0075w;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;
import w1.t;

/* JADX INFO: loaded from: classes.dex */
public final class J extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t f4222h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public t f4223i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4224j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f4225k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ i0 f4226l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(i0 i0Var, d dVar) {
        super(2, dVar);
        this.f4226l = i0Var;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        J j2 = new J(this.f4226l, dVar);
        j2.f4225k = obj;
        return j2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((J) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0059 A[PHI: r7
  0x0059: PHI (r7v8 F1.w) = (r7v0 F1.w), (r7v3 F1.w), (r7v3 F1.w), (r7v3 F1.w), (r7v6 F1.w), (r7v9 F1.w) binds: [B:18:0x0051, B:48:0x00d6, B:50:0x00e3, B:44:0x00cf, B:30:0x0084, B:11:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0068  */
    /* JADX WARN: Code duplicated, block: B:25:0x0077 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0078  */
    /* JADX WARN: Code duplicated, block: B:28:0x007c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0086  */
    /* JADX WARN: Code duplicated, block: B:33:0x0096 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0097  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00bd A[Catch: CancellationException -> 0x00d2, TryCatch #0 {CancellationException -> 0x00d2, blocks: (B:41:0x00b7, B:43:0x00bd, B:47:0x00d4, B:49:0x00d8), top: B:57:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d4 A[Catch: CancellationException -> 0x00d2, TryCatch #0 {CancellationException -> 0x00d2, blocks: (B:41:0x00b7, B:43:0x00bd, B:47:0x00d4, B:49:0x00d8), top: B:57:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d8 A[Catch: CancellationException -> 0x00d2, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x00d2, blocks: (B:41:0x00b7, B:43:0x00bd, B:47:0x00d4, B:49:0x00d8), top: B:57:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x00f4 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0084 -> B:19:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00cf -> B:19:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00d6 -> B:19:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00e3 -> B:19:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00f1 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:19:0x0059
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p1.a
    public final java.lang.Object k(java.lang.Object r10) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p038p.J.k(java.lang.Object):java.lang.Object");
    }
}
