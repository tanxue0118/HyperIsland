package p018h0;

import E0.a;

/* JADX INFO: loaded from: classes.dex */
public final class d implements m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f2743e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2744g;

    public /* synthetic */ d(m mVar, int i2, int i3, int i4) {
        this.f2742d = i4;
        this.f2743e = mVar;
        this.f = i2;
        this.f2744g = i3;
    }

    @Override // p018h0.m
    public final Object H() {
        switch (this.f2742d) {
            case 0:
                break;
        }
        return this.f2743e.H();
    }

    @Override // p018h0.m
    public final int J(int i2) {
        switch (this.f2742d) {
            case 0:
                break;
        }
        return this.f2743e.J(i2);
    }

    @Override // p018h0.m
    public final int L(int i2) {
        switch (this.f2742d) {
            case 0:
                break;
        }
        return this.f2743e.L(i2);
    }

    @Override // p018h0.m
    public final v f(long j2) {
        switch (this.f2742d) {
            case 0:
                int i2 = this.f2744g;
                int i3 = this.f;
                m mVar = this.f2743e;
                if (i2 == 1) {
                    return new e(i3 == 2 ? mVar.J(a.g(j2)) : mVar.q(a.g(j2)), a.c(j2) ? a.g(j2) : 32767, 0);
                }
                return new e(a.d(j2) ? a.h(j2) : 32767, i3 == 2 ? mVar.g(a.h(j2)) : mVar.L(a.h(j2)), 0);
            default:
                int i4 = this.f2744g;
                int i5 = this.f;
                m mVar2 = this.f2743e;
                if (i4 == 1) {
                    return new e(i5 == 2 ? mVar2.J(a.g(j2)) : mVar2.q(a.g(j2)), a.c(j2) ? a.g(j2) : 32767, 1);
                }
                return new e(a.d(j2) ? a.h(j2) : 32767, i5 == 2 ? mVar2.g(a.h(j2)) : mVar2.L(a.h(j2)), 1);
        }
    }

    @Override // p018h0.m
    public final int g(int i2) {
        switch (this.f2742d) {
            case 0:
                break;
        }
        return this.f2743e.g(i2);
    }

    @Override // p018h0.m
    public final int q(int i2) {
        switch (this.f2742d) {
            case 0:
                break;
        }
        return this.f2743e.q(i2);
    }
}
