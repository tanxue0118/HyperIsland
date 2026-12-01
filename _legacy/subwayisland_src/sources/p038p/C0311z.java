package p038p;

import p010d0.B;
import p025j1.l;
import p035n1.d;
import p1.h;
import v1.a;
import v1.c;
import v1.e;
import v1.f;
import w1.j;
import w1.s;

/* JADX INFO: renamed from: p.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0311z extends h implements e {
    public Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f4429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f4430h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s f4431i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public B0 f4432j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p010d0.s f4433k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4434l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f4435m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4436n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f4437o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ j f4438p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ s f4439q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ M f4440r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ j f4441s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ j f4442t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ j f4443u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ j f4444v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0311z(a aVar, s sVar, M m2, f fVar, e eVar, a aVar2, c cVar, d dVar) {
        super(dVar);
        this.f4438p = (j) aVar;
        this.f4439q = sVar;
        this.f4440r = m2;
        this.f4441s = (j) fVar;
        this.f4442t = (j) eVar;
        this.f4443u = (j) aVar2;
        this.f4444v = (j) cVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [v1.a, w1.j] */
    /* JADX WARN: Type inference failed for: r4v0, types: [v1.f, w1.j] */
    /* JADX WARN: Type inference failed for: r5v0, types: [v1.e, w1.j] */
    /* JADX WARN: Type inference failed for: r6v0, types: [v1.a, w1.j] */
    /* JADX WARN: Type inference failed for: r7v0, types: [v1.c, w1.j] */
    @Override // p1.a
    public final d b(Object obj, d dVar) {
        ?? r6 = this.f4443u;
        ?? r7 = this.f4444v;
        C0311z c0311z = new C0311z(this.f4438p, this.f4439q, this.f4440r, this.f4441s, this.f4442t, r6, r7, dVar);
        c0311z.f4437o = obj;
        return c0311z;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0311z) b((B) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:177:0x0185 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x016c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0188 A[LOOP:2: B:40:0x016a->B:44:0x0188, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [v1.e, w1.j] */
    /* JADX WARN: Type inference failed for: r0v41, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v53, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v54 */
    /* JADX WARN: Type inference failed for: r0v56, types: [v1.c, w1.j] */
    /* JADX WARN: Type inference failed for: r0v57, types: [v1.a, w1.j] */
    /* JADX WARN: Type inference failed for: r0v58, types: [v1.e] */
    /* JADX WARN: Type inference failed for: r0v61 */
    /* JADX WARN: Type inference failed for: r0v62 */
    /* JADX WARN: Type inference failed for: r0v63 */
    /* JADX WARN: Type inference failed for: r0v64 */
    /* JADX WARN: Type inference failed for: r0v65 */
    /* JADX WARN: Type inference failed for: r0v66 */
    /* JADX WARN: Type inference failed for: r10v14, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [v1.f, w1.j] */
    /* JADX WARN: Type inference failed for: r2v4, types: [v1.a, w1.j] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:102:0x02cc -> B:104:0x02cf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:120:0x0350 -> B:122:0x0353). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0109 -> B:107:0x02d8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p1.a
    public final java.lang.Object k(java.lang.Object r25) {
        /*
            Method dump skipped, instruction units count: 1046
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p038p.C0311z.k(java.lang.Object):java.lang.Object");
    }
}
