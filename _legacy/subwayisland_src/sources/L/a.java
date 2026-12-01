package L;

import A0.o;
import p025j1.l;

/* JADX INFO: loaded from: classes.dex */
public final class a extends w1.j implements v1.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f1346e;
    public final /* synthetic */ h f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f1347g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f1348h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f1349i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object[] f1350j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, h hVar, d dVar, String str, Object obj, Object[] objArr) {
        super(0);
        this.f1346e = bVar;
        this.f = hVar;
        this.f1347g = dVar;
        this.f1348h = str;
        this.f1349i = obj;
        this.f1350j = objArr;
    }

    @Override // v1.a
    public final Object d() {
        boolean z2;
        b bVar = this.f1346e;
        d dVar = bVar.f1352e;
        d dVar2 = this.f1347g;
        boolean z3 = true;
        if (dVar != dVar2) {
            bVar.f1352e = dVar2;
            z2 = true;
        } else {
            z2 = false;
        }
        String str = bVar.f;
        String str2 = this.f1348h;
        if (w1.i.a(str, str2)) {
            z3 = z2;
        } else {
            bVar.f = str2;
        }
        bVar.f1351d = this.f;
        bVar.f1353g = this.f1349i;
        bVar.f1354h = this.f1350j;
        c cVar = bVar.f1355i;
        if (cVar != null && z3) {
            ((o) cVar).s();
            bVar.f1355i = null;
            bVar.c();
        }
        return l.f3281a;
    }
}
