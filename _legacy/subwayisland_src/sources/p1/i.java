package p1;

import w1.u;
import w1.v;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends c implements w1.f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4498g;

    public i(int i2, p035n1.d dVar) {
        super(dVar);
        this.f4498g = i2;
    }

    @Override // w1.f
    public final int i() {
        return this.f4498g;
    }

    @Override // p1.a
    public final String toString() {
        if (this.f4492d != null) {
            return super.toString();
        }
        u.f5166a.getClass();
        String strA = v.a(this);
        w1.i.d(strA, "renderLambdaToString(...)");
        return strA;
    }
}
