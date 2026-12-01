package p030m;

import I1.i;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class J implements InterfaceC0247f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O f3769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f3770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f3772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f3773e;
    public final p f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f3774g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f3775h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p f3776i;

    /* JADX WARN: Type inference failed for: r1v3, types: [v1.c, w1.j] */
    /* JADX WARN: Type inference failed for: r1v7, types: [v1.c, w1.j] */
    public J(InterfaceC0251j interfaceC0251j, i iVar, Object obj, Object obj2, p pVar) {
        this.f3769a = interfaceC0251j.a(iVar);
        this.f3770b = iVar;
        this.f3771c = obj2;
        this.f3772d = obj;
        this.f3773e = (p) ((j) iVar.f1145e).j(obj);
        ?? r2 = (j) iVar.f1145e;
        this.f = (p) r2.j(obj2);
        this.f3774g = pVar != null ? AbstractC0246e.d(pVar) : ((p) r2.j(obj)).c();
        this.f3775h = -1L;
    }

    @Override // p030m.InterfaceC0247f
    public final boolean c() {
        this.f3769a.c();
        return false;
    }

    @Override // p030m.InterfaceC0247f
    public final Object d() {
        return this.f3771c;
    }

    /* JADX WARN: Type inference failed for: r7v4, types: [v1.c, w1.j] */
    @Override // p030m.InterfaceC0247f
    public final Object f(long j2) {
        if (e(j2)) {
            return this.f3771c;
        }
        p pVarI = this.f3769a.i(j2, this.f3773e, this.f, this.f3774g);
        int iB = pVarI.b();
        for (int i2 = 0; i2 < iB; i2++) {
            if (Float.isNaN(pVarI.a(i2))) {
                throw new IllegalStateException("AnimationVector cannot contain a NaN. " + pVarI + ". Animation: " + this + ", playTimeNanos: " + j2);
            }
        }
        return ((j) this.f3770b.f).j(pVarI);
    }

    @Override // p030m.InterfaceC0247f
    public final p g(long j2) {
        if (!e(j2)) {
            return this.f3769a.g(j2, this.f3773e, this.f, this.f3774g);
        }
        p pVarE = this.f3776i;
        if (pVarE == null) {
            pVarE = this.f3769a.e(this.f3773e, this.f, this.f3774g);
            this.f3776i = pVarE;
        }
        return pVarE;
    }

    @Override // p030m.InterfaceC0247f
    public final long h() {
        if (this.f3775h < 0) {
            this.f3775h = this.f3769a.a(this.f3773e, this.f, this.f3774g);
        }
        return this.f3775h;
    }

    @Override // p030m.InterfaceC0247f
    public final i i() {
        return this.f3770b;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.f3772d + " -> " + this.f3771c + ",initial velocity: " + this.f3774g + ", duration: " + (h() / 1000000) + " ms,animationSpec: " + this.f3769a;
    }
}
