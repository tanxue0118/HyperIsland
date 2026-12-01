package p042r;

import p018h0.p;
import p018h0.u;
import p018h0.v;
import p025j1.l;
import v1.c;
import w1.i;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class r extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v[] f4655e;
    public final /* synthetic */ s f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f4656g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p f4657h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int[] f4658i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(v[] vVarArr, s sVar, int i2, p pVar, int[] iArr) {
        super(1);
        this.f4655e = vVarArr;
        this.f = sVar;
        this.f4656g = i2;
        this.f4657h = pVar;
        this.f4658i = iArr;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        u uVar = (u) obj;
        v[] vVarArr = this.f4655e;
        int length = vVarArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            v vVar = vVarArr[i2];
            int i4 = i3 + 1;
            i.b(vVar);
            boolean z2 = vVar.H() instanceof B;
            E0.j layoutDirection = this.f4657h.getLayoutDirection();
            this.f.getClass();
            float f = (this.f4656g - vVar.f2760d) / 2.0f;
            float f2 = -1.0f;
            if (layoutDirection != E0.j.f732d) {
                f2 = (-1.0f) * (-1);
            }
            u.d(uVar, vVar, Math.round((1 + f2) * f), this.f4658i[i3]);
            i2++;
            i3 = i4;
        }
        return l.f3281a;
    }
}
