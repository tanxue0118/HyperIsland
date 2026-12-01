package p1;

import w1.u;
import w1.v;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends g implements w1.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4497e;

    public h(p035n1.d dVar) {
        super(dVar);
        this.f4497e = 2;
    }

    @Override // w1.f
    public final int i() {
        return this.f4497e;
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
