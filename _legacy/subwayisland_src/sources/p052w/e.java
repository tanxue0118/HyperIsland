package p052w;

import E0.b;
import E0.j;
import p000a.a;
import p004b0.c;
import p028k1.t;
import p028k1.w;
import p033n.AbstractC0278w;
import p045s0.C0321a;
import p045s0.F;
import p045s0.q;
import p050v.i;
import p055x0.d;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f5064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public F f5065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f5066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5068e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5069g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f5071i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C0321a f5072j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5073k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public b f5075m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public q f5076n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public j f5077o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f5070h = a.f5038a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f5074l = w.b(0, 0);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f5078p = c.y(0, 0, 0, 0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5079q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5080r = -1;

    public e(String str, F f, d dVar, int i2, boolean z2, int i3, int i4) {
        this.f5064a = str;
        this.f5065b = f;
        this.f5066c = dVar;
        this.f5067d = i2;
        this.f5068e = z2;
        this.f = i3;
        this.f5069g = i4;
    }

    public final int a(int i2, j jVar) {
        int i3 = this.f5079q;
        int i4 = this.f5080r;
        if (i2 == i3 && i3 != -1) {
            return i4;
        }
        int iC = i.c(b(c.a(0, i2, 0, Integer.MAX_VALUE), jVar).b());
        this.f5079q = i2;
        this.f5080r = iC;
        return iC;
    }

    public final C0321a b(long j2, j jVar) {
        int i2;
        q qVarD = d(jVar);
        long jH = p032m1.b.h(j2, this.f5068e, this.f5067d, qVarD.c());
        boolean z2 = this.f5068e;
        int i3 = this.f5067d;
        int i4 = this.f;
        if (z2 || !a.n(i3, 2)) {
            if (i4 < 1) {
                i4 = 1;
            }
            i2 = i4;
        } else {
            i2 = 1;
        }
        return new C0321a((A0.d) qVarD, i2, a.n(this.f5067d, 2), jH);
    }

    public final void c(b bVar) {
        long jA;
        b bVar2 = this.f5071i;
        if (bVar != null) {
            int i2 = a.f5039b;
            jA = a.a(bVar.c(), bVar.C());
        } else {
            jA = a.f5038a;
        }
        if (bVar2 == null) {
            this.f5071i = bVar;
            this.f5070h = jA;
            return;
        }
        if (bVar == null || this.f5070h != jA) {
            this.f5071i = bVar;
            this.f5070h = jA;
            this.f5072j = null;
            this.f5076n = null;
            this.f5077o = null;
            this.f5079q = -1;
            this.f5080r = -1;
            this.f5078p = c.y(0, 0, 0, 0);
            this.f5074l = w.b(0, 0);
            this.f5073k = false;
        }
    }

    public final q d(j jVar) {
        q dVar = this.f5076n;
        if (dVar == null || jVar != this.f5077o || dVar.b()) {
            this.f5077o = jVar;
            String str = this.f5064a;
            F fM = AbstractC0278w.m(this.f5065b, jVar);
            b bVar = this.f5071i;
            w1.i.b(bVar);
            d dVar2 = this.f5066c;
            t tVar = t.f3712d;
            dVar = new A0.d(str, fM, tVar, tVar, dVar2, bVar);
        }
        this.f5076n = dVar;
        return dVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphLayoutCache(paragraph=");
        sb.append(this.f5072j != null ? "<paragraph>" : "null");
        sb.append(", lastDensity=");
        long j2 = this.f5070h;
        int i2 = a.f5039b;
        sb.append((Object) ("InlineDensity(density=" + Float.intBitsToFloat((int) (j2 >> 32)) + ", fontScale=" + Float.intBitsToFloat((int) (j2 & 4294967295L)) + ')'));
        sb.append(')');
        return sb.toString();
    }
}
