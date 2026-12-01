package p028k1;

import C.AbstractC0026n;
import java.util.RandomAccess;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f3704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3705e;
    public final int f;

    public d(e eVar, int i2, int i3) {
        i.e(eVar, "list");
        this.f3704d = eVar;
        this.f3705e = i2;
        w.p(i2, i3, eVar.a());
        this.f = i3 - i2;
    }

    @Override // p028k1.a
    public final int a() {
        return this.f;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        int i3 = this.f;
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException(AbstractC0026n.g("index: ", i2, ", size: ", i3));
        }
        return this.f3704d.get(this.f3705e + i2);
    }
}
