package M;

/* JADX INFO: loaded from: classes.dex */
public final class l extends p1.h implements v1.e {
    public int[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1406g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1407h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1408i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f1409j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ m f1410k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, p035n1.d dVar) {
        super(dVar);
        this.f1410k = mVar;
    }

    @Override // p1.a
    public final p035n1.d b(Object obj, p035n1.d dVar) {
        l lVar = new l(this.f1410k, dVar);
        lVar.f1409j = obj;
        return lVar;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((l) b((D1.h) obj, (p035n1.d) obj2)).k(p025j1.l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0078  */
    /* JADX WARN: Code duplicated, block: B:24:0x0082  */
    /* JADX WARN: Code duplicated, block: B:26:0x0097  */
    /* JADX WARN: Code duplicated, block: B:28:0x009c  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c8  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0097 -> B:27:0x0098). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00c8 -> B:38:0x00c9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p1.a
    public final java.lang.Object k(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: M.l.k(java.lang.Object):java.lang.Object");
    }
}
