package E1;

/* JADX INFO: loaded from: classes.dex */
public final class r extends w1.j implements v1.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f761e;
    public final /* synthetic */ String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(String str, int i2) {
        super(1);
        this.f761e = i2;
        this.f = str;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        String str = this.f;
        switch (this.f761e) {
            case 0:
                B1.d dVar = (B1.d) obj;
                w1.i.e(dVar, "it");
                w1.i.e(str, "<this>");
                return str.subSequence(dVar.f261d, dVar.f262e + 1).toString();
            default:
                C1.c[] cVarArr = p041q0.q.f4596a;
                ((p041q0.h) obj).c(p041q0.o.f4570a, p004b0.c.L(str));
                return p025j1.l.f3281a;
        }
    }
}
