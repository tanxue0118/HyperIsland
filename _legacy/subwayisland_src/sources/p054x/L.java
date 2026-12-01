package p054x;

import F1.C0068o;
import java.util.ArrayList;
import p018h0.j;
import p023j.l;
import p023j.u;
import p027k0.H;
import p030m.AbstractC0248g;

/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f5202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0344p f5204e;
    public final H f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u f5205g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f5206h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5207i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5208j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5209k;

    public L(long j2, long j3, j jVar, boolean z2, C0344p c0344p, H h2) {
        this.f5200a = j2;
        this.f5201b = j3;
        this.f5202c = jVar;
        this.f5203d = z2;
        this.f5204e = c0344p;
        this.f = h2;
        int i2 = l.f2969a;
        this.f5205g = new u(6);
        this.f5206h = new ArrayList();
        this.f5207i = -1;
        this.f5208j = -1;
        this.f5209k = -1;
    }

    public final int a(int i2, int i3, int i4) {
        if (i2 != -1) {
            return i2;
        }
        int iB = AbstractC0248g.b(Y.t(i3, i4));
        if (iB == 0) {
            return this.f5209k - 1;
        }
        if (iB == 1) {
            return this.f5209k;
        }
        if (iB == 2) {
            return i2;
        }
        throw new C0068o();
    }
}
