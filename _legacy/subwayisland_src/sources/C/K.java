package C;

/* JADX INFO: loaded from: classes.dex */
public final class K extends w1.j implements v1.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f340e = 0;
    public final /* synthetic */ int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f341g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f342h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f343i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(L l2, K.b bVar, p023j.y yVar, int i2) {
        super(1);
        this.f341g = l2;
        this.f342h = bVar;
        this.f343i = yVar;
        this.f = i2;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f340e) {
            case 0:
                if (obj == ((L) this.f341g)) {
                    throw new IllegalStateException("A derived state calculation cannot read itself");
                }
                if (obj instanceof M.z) {
                    int i2 = ((K.b) this.f342h).f1288a - this.f;
                    p023j.y yVar = (p023j.y) this.f343i;
                    int iC = yVar.c(obj);
                    int iMin = Math.min(i2, iC >= 0 ? yVar.f3017c[iC] : Integer.MAX_VALUE);
                    int iB = yVar.b(obj);
                    if (iB < 0) {
                        iB = ~iB;
                    }
                    yVar.f3016b[iB] = obj;
                    yVar.f3017c[iB] = iMin;
                }
                return p025j1.l.f3281a;
            default:
                p018h0.u uVar = (p018h0.u) obj;
                p018h0.v[] vVarArr = (p018h0.v[]) this.f341g;
                int length = vVarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    p018h0.v vVar = vVarArr[i3];
                    w1.i.b(vVar);
                    boolean z2 = vVar.H() instanceof p042r.B;
                    p042r.D d2 = (p042r.D) this.f342h;
                    d2.getClass();
                    p018h0.u.d(uVar, vVar, ((int[]) this.f343i)[i4], Math.round((1 + d2.f4605b.f1537a) * ((this.f - vVar.f2761e) / 2.0f)));
                    i3++;
                    i4++;
                }
                return p025j1.l.f3281a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(p018h0.v[] vVarArr, p042r.D d2, int i2, int[] iArr) {
        super(1);
        this.f341g = vVarArr;
        this.f342h = d2;
        this.f = i2;
        this.f343i = iArr;
    }
}
