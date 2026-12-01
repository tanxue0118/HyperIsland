package C;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class V0 implements Iterable, x1.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final M0 f422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f423e;
    public final C0006d f;

    public V0(M0 m2, int i2, T t2, C0006d c0006d) {
        this.f422d = m2;
        this.f423e = i2;
        this.f = c0006d;
        t2.getClass();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new S(this.f422d, this.f423e, null, this.f);
    }
}
