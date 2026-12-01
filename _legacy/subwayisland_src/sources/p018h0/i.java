package p018h0;

import E0.j;
import java.util.Map;
import p000a.a;
import v1.c;

/* JADX INFO: loaded from: classes.dex */
public final class i implements p, g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f2749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f2750e;

    public i(g gVar, j jVar) {
        this.f2749d = jVar;
        this.f2750e = gVar;
    }

    @Override // E0.b
    public final float C() {
        return this.f2750e.C();
    }

    @Override // E0.b
    public final long G(float f) {
        return this.f2750e.G(f);
    }

    @Override // p018h0.p
    public final o I(int i2, int i3, Map map, c cVar) {
        if (i2 < 0) {
            i2 = 0;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        if ((i2 & (-16777216)) == 0 && ((-16777216) & i3) == 0) {
            return new h(i2, i3, map);
        }
        a.T("Size(" + i2 + " x " + i3 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    @Override // E0.b
    public final float V(long j2) {
        return this.f2750e.V(j2);
    }

    @Override // E0.b
    public final float W(float f) {
        return this.f2750e.W(f);
    }

    @Override // E0.b
    public final long Z(long j2) {
        return this.f2750e.Z(j2);
    }

    @Override // E0.b
    public final float c() {
        return this.f2750e.c();
    }

    @Override // E0.b
    public final float d(long j2) {
        return this.f2750e.d(j2);
    }

    @Override // E0.b
    public final long d0(float f) {
        return this.f2750e.d0(f);
    }

    @Override // E0.b
    public final long f0(long j2) {
        return this.f2750e.f0(j2);
    }

    @Override // p018h0.g
    public final j getLayoutDirection() {
        return this.f2749d;
    }

    @Override // E0.b
    public final float j0(float f) {
        return this.f2750e.j0(f);
    }

    @Override // E0.b
    public final int l(float f) {
        return this.f2750e.l(f);
    }
}
