package p038p;

import p010d0.B;
import p010d0.i;
import p025j1.l;
import p035n1.d;
import p1.h;
import v1.e;
import w1.t;

/* JADX INFO: renamed from: p.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0308w extends h implements e {
    public i f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4410g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4411h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f4412i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ t f4413j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ t f4414k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0308w(t tVar, t tVar2, d dVar) {
        super(dVar);
        this.f4413j = tVar;
        this.f4414k = tVar2;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        C0308w c0308w = new C0308w(this.f4413j, this.f4414k, dVar);
        c0308w.f4412i = obj;
        return c0308w;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0308w) b((B) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    /* JADX WARN: Code duplicated, block: B:20:0x0066 A[LOOP:2: B:16:0x0057->B:20:0x0066, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:70:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x006a A[EDGE_INSN: B:71:0x006a->B:22:0x006a BREAK  A[LOOP:2: B:16:0x0057->B:20:0x0066], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a4 -> B:35:0x00a7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p1.a
    public final java.lang.Object k(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p038p.C0308w.k(java.lang.Object):java.lang.Object");
    }
}
