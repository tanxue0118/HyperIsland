package F;

import G.c;
import java.util.List;
import p028k1.e;
import p028k1.w;

/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f763e;
    public final int f;

    public a(c cVar, int i2, int i3) {
        this.f762d = cVar;
        this.f763e = i2;
        w.q(i2, i3, cVar.a());
        this.f = i3 - i2;
    }

    @Override // p028k1.a
    public final int a() {
        return this.f;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        w.m(i2, this.f);
        return this.f762d.get(this.f763e + i2);
    }

    @Override // p028k1.e, java.util.List
    public final List subList(int i2, int i3) {
        w.q(i2, i3, this.f);
        int i4 = this.f763e;
        return new a(this.f762d, i2 + i4, i4 + i3);
    }
}
