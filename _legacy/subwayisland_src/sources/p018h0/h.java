package p018h0;

import P0.b;
import java.util.Map;
import p030m.N;
import p030m.p;
import p030m.u;
import p030m.y;
import v1.c;

/* JADX INFO: loaded from: classes.dex */
public final class h implements o, N {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2748e;
    public final Object f;

    public h(int i2, int i3, Map map) {
        this.f2747d = i2;
        this.f2748e = i3;
        this.f = map;
    }

    @Override // p018h0.o
    public Map b() {
        return (Map) this.f;
    }

    @Override // p018h0.o
    public c d() {
        return null;
    }

    @Override // p018h0.o
    public void f() {
    }

    @Override // p030m.O
    public p g(long j2, p pVar, p pVar2, p pVar3) {
        return ((b) this.f).g(j2, pVar, pVar2, pVar3);
    }

    @Override // p018h0.o
    public int h() {
        return this.f2747d;
    }

    @Override // p030m.O
    public p i(long j2, p pVar, p pVar2, p pVar3) {
        return ((b) this.f).i(j2, pVar, pVar2, pVar3);
    }

    @Override // p030m.N
    public int j() {
        return this.f2748e;
    }

    @Override // p018h0.o
    public int k() {
        return this.f2748e;
    }

    @Override // p030m.N
    public int l() {
        return this.f2747d;
    }

    public h(int i2, int i3, u uVar) {
        this.f2747d = i2;
        this.f2748e = i3;
        this.f = new b(new y(i2, i3, uVar));
    }
}
