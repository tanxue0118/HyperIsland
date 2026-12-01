package p023j;

import p025j1.l;
import p035n1.d;
import p1.h;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class B extends h implements e {
    public D1.e f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public D f2925g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long[] f2926h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2927i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2928j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2929k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2930l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f2931m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2932n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f2933o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ D f2934p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ D1.e f2935q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(D d2, D1.e eVar, d dVar) {
        super(dVar);
        this.f2934p = d2;
        this.f2935q = eVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        B b2 = new B(this.f2934p, this.f2935q, dVar);
        b2.f2933o = obj;
        return b2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((B) b((D1.h) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0052  */
    /* JADX WARN: Code duplicated, block: B:20:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0096  */
    /* JADX WARN: Code duplicated, block: B:23:0x009e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0050 -> B:22:0x009c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0052 -> B:14:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006e -> B:19:0x0091). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p1.a
    public final java.lang.Object k(java.lang.Object r22) {
        /*
            r21 = this;
            r0 = r21
            o1.a r1 = o1.a.f4158d
            int r2 = r0.f2932n
            r3 = 1
            r4 = 0
            r5 = 8
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            int r2 = r0.f2930l
            int r6 = r0.f2929k
            long r7 = r0.f2931m
            int r9 = r0.f2928j
            int r10 = r0.f2927i
            long[] r11 = r0.f2926h
            j.D r12 = r0.f2925g
            D1.e r13 = r0.f
            java.lang.Object r14 = r0.f2933o
            D1.h r14 = (D1.h) r14
            p000a.a.V(r22)
            goto L91
        L27:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2f:
            p000a.a.V(r22)
            java.lang.Object r2 = r0.f2933o
            D1.h r2 = (D1.h) r2
            j.D r6 = r0.f2934p
            long[] r7 = r6.f2938a
            int r8 = r7.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto La1
            D1.e r9 = r0.f2935q
            r10 = r4
        L42:
            r11 = r7[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto L9c
            int r13 = r10 - r8
            int r13 = ~r13
            int r13 = r13 >>> 31
            int r13 = 8 - r13
            r14 = r2
            r2 = r4
            r19 = r11
            r12 = r6
            r11 = r7
            r6 = r13
            r13 = r9
            r9 = r10
            r10 = r8
            r7 = r19
        L65:
            if (r2 >= r6) goto L94
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r7
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L91
            int r4 = r9 << 3
            int r4 = r4 + r2
            r13.f = r4
            java.lang.Object[] r5 = r12.f2939b
            r4 = r5[r4]
            r0.f2933o = r14
            r0.f = r13
            r0.f2925g = r12
            r0.f2926h = r11
            r0.f2927i = r10
            r0.f2928j = r9
            r0.f2931m = r7
            r0.f2929k = r6
            r0.f2930l = r2
            r0.f2932n = r3
            r14.b(r4, r0)
            return r1
        L91:
            long r7 = r7 >> r5
            int r2 = r2 + r3
            goto L65
        L94:
            if (r6 != r5) goto La1
            r8 = r10
            r7 = r11
            r6 = r12
            r2 = r14
            r10 = r9
            r9 = r13
        L9c:
            if (r10 == r8) goto La1
            int r10 = r10 + 1
            goto L42
        La1:
            j1.l r0 = p025j1.l.f3281a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p023j.B.k(java.lang.Object):java.lang.Object");
    }
}
