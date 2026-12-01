package p033n;

import p010d0.B;
import p025j1.l;
import p035n1.d;
import p1.h;
import v1.e;

/* JADX INFO: renamed from: n.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0267k extends h implements e {
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f4000g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0269m f4001h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0267k(C0269m c0269m, d dVar) {
        super(dVar);
        this.f4001h = c0269m;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        C0267k c0267k = new C0267k(this.f4001h, dVar);
        c0267k.f4000g = obj;
        return c0267k;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0267k) b((B) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x006f  */
    /* JADX WARN: Code duplicated, block: B:21:0x007a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:29:0x0095  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:44:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x009b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0057 -> B:17:0x005a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:19:0x006f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p1.a
    public final java.lang.Object k(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p033n.C0267k.k(java.lang.Object):java.lang.Object");
    }
}
