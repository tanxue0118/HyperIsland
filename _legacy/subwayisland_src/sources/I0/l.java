package I0;

/* JADX INFO: loaded from: classes.dex */
public final class l extends w1.j implements v1.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1071e;
    public final /* synthetic */ p018h0.v f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(p018h0.v vVar, int i2) {
        super(1);
        this.f1071e = i2;
        this.f = vVar;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f1071e) {
            case 0:
                p018h0.u.f((p018h0.u) obj, this.f, 0, 0);
                break;
            case 1:
                p018h0.u.g((p018h0.u) obj, this.f, 0, 0);
                break;
            case 2:
                p018h0.u.f((p018h0.u) obj, this.f, 0, 0);
                break;
            case 3:
                p018h0.u uVar = (p018h0.u) obj;
                E0.j jVarB = uVar.b();
                E0.j jVar = E0.j.f732d;
                p018h0.v vVar = this.f;
                if (jVarB == jVar || uVar.c() == 0) {
                    p018h0.u.a(uVar, vVar);
                    vVar.R(E0.g.b(0L, vVar.f2763h), 0.0f, null);
                } else {
                    int i2 = (int) 0;
                    long jD = p004b0.c.d((uVar.c() - vVar.f2760d) - i2, i2);
                    p018h0.u.a(uVar, vVar);
                    vVar.R(E0.g.b(jD, vVar.f2763h), 0.0f, null);
                }
                break;
            case 4:
                p018h0.u.f((p018h0.u) obj, this.f, 0, 0);
                break;
            case 5:
                p018h0.u.f((p018h0.u) obj, this.f, 0, 0);
                break;
            case 6:
                p018h0.u.d((p018h0.u) obj, this.f, 0, 0);
                break;
            default:
                p018h0.u.d((p018h0.u) obj, this.f, 0, 0);
                break;
        }
        return p025j1.l.f3281a;
    }
}
