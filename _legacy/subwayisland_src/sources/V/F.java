package V;

/* JADX INFO: loaded from: classes.dex */
public final class F implements E0.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1700e;
    public float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1701g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1702h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1703i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1704j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f1705k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f1706l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f1707m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f1708n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f1709o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f1710p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f1711q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public I f1712r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1713s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1714t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f1715u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public E0.b f1716v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public E0.j f1717w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public C f1718x;

    @Override // E0.b
    public final float C() {
        return this.f1716v.C();
    }

    public final void b(long j2) {
        if (q.c(this.f1705k, j2)) {
            return;
        }
        this.f1699d |= 64;
        this.f1705k = j2;
    }

    @Override // E0.b
    public final float c() {
        return this.f1716v.c();
    }

    public final void e(float f) {
        if (this.f1704j == f) {
            return;
        }
        this.f1699d |= 32;
        this.f1704j = f;
    }

    public final void f(I i2) {
        if (w1.i.a(this.f1712r, i2)) {
            return;
        }
        this.f1699d |= 8192;
        this.f1712r = i2;
    }

    public final void g(long j2) {
        if (q.c(this.f1706l, j2)) {
            return;
        }
        this.f1699d |= 128;
        this.f1706l = j2;
    }
}
