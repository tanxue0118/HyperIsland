package W0;

import A0.n;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f1923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1925d;

    public c() {
        if (n.f38e == null) {
            n.f38e = new n(12, false);
        }
    }

    public final int a(int i2) {
        if (i2 < this.f1925d) {
            return this.f1923b.getShort(this.f1924c + i2);
        }
        return 0;
    }
}
