package w1;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class j implements f, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5158d;

    public j(int i2) {
        this.f5158d = i2;
    }

    @Override // w1.f
    public final int i() {
        return this.f5158d;
    }

    public final String toString() {
        u.f5166a.getClass();
        String strA = v.a(this);
        i.d(strA, "renderLambdaToString(...)");
        return strA;
    }
}
