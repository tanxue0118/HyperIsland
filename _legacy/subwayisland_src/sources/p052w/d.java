package p052w;

import E0.b;
import E0.j;
import java.util.List;
import p000a.a;
import p004b0.c;
import p028k1.t;
import p028k1.w;
import p033n.AbstractC0278w;
import p045s0.B;
import p045s0.C;
import p045s0.C0325e;
import p045s0.F;
import p045s0.l;
import p045s0.n;
import p050v.i;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0325e f5049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public F f5050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p055x0.d f5051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5053e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5054g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f5055h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f5056i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b f5058k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public n f5059l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public j f5060m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C f5061n;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f5057j = a.f5038a;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5062o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5063p = -1;

    public d(C0325e c0325e, F f, p055x0.d dVar, int i2, boolean z2, int i3, int i4, List list) {
        this.f5049a = c0325e;
        this.f5050b = f;
        this.f5051c = dVar;
        this.f5052d = i2;
        this.f5053e = z2;
        this.f = i3;
        this.f5054g = i4;
        this.f5055h = list;
    }

    public final int a(int i2, j jVar) {
        int i3 = this.f5062o;
        int i4 = this.f5063p;
        if (i2 == i3 && i3 != -1) {
            return i4;
        }
        int iC = i.c(b(c.a(0, i2, 0, Integer.MAX_VALUE), jVar).f4770e);
        this.f5062o = i2;
        this.f5063p = iC;
        return iC;
    }

    public final l b(long j2, j jVar) {
        n nVarD = d(jVar);
        long jH = p032m1.b.h(j2, this.f5053e, this.f5052d, nVarD.c());
        boolean z2 = this.f5053e;
        int i2 = this.f5052d;
        int i3 = this.f;
        int i4 = 1;
        if (z2 || !a.n(i2, 2)) {
            if (i3 < 1) {
                i3 = 1;
            }
            i4 = i3;
        }
        return new l(nVarD, jH, i4, a.n(this.f5052d, 2));
    }

    public final void c(b bVar) {
        long jA;
        b bVar2 = this.f5058k;
        if (bVar != null) {
            int i2 = a.f5039b;
            jA = a.a(bVar.c(), bVar.C());
        } else {
            jA = a.f5038a;
        }
        if (bVar2 == null) {
            this.f5058k = bVar;
            this.f5057j = jA;
        } else if (bVar == null || this.f5057j != jA) {
            this.f5058k = bVar;
            this.f5057j = jA;
            this.f5059l = null;
            this.f5061n = null;
            this.f5063p = -1;
            this.f5062o = -1;
        }
    }

    public final n d(j jVar) {
        n nVar = this.f5059l;
        if (nVar == null || jVar != this.f5060m || nVar.b()) {
            this.f5060m = jVar;
            C0325e c0325e = this.f5049a;
            F fM = AbstractC0278w.m(this.f5050b, jVar);
            b bVar = this.f5058k;
            w1.i.b(bVar);
            p055x0.d dVar = this.f5051c;
            List list = this.f5055h;
            if (list == null) {
                list = t.f3712d;
            }
            nVar = new n(c0325e, fM, list, bVar, dVar);
        }
        this.f5059l = nVar;
        return nVar;
    }

    public final C e(j jVar, long j2, l lVar) {
        float fMin = Math.min(lVar.f4766a.c(), lVar.f4769d);
        C0325e c0325e = this.f5049a;
        F f = this.f5050b;
        List list = this.f5055h;
        if (list == null) {
            list = t.f3712d;
        }
        int i2 = this.f;
        boolean z2 = this.f5053e;
        int i3 = this.f5052d;
        b bVar = this.f5058k;
        w1.i.b(bVar);
        return new C(new B(c0325e, f, list, i2, z2, i3, bVar, jVar, this.f5051c, j2), lVar, c.u(j2, w.b(i.c(fMin), i.c(lVar.f4770e))));
    }
}
