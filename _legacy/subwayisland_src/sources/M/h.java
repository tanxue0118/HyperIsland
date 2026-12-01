package M;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f1397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1400d;

    public h(int i2, m mVar) {
        int iA;
        int iNumberOfTrailingZeros;
        this.f1397a = mVar;
        this.f1398b = i2;
        if (i2 != 0) {
            m mVarE = e();
            A0.o oVar = p.f1418a;
            int[] iArr = mVarE.f1414g;
            if (iArr != null) {
                i2 = iArr[0];
            } else {
                long j2 = mVarE.f1413e;
                int i3 = mVarE.f;
                if (j2 != 0) {
                    iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j2);
                } else {
                    long j3 = mVarE.f1412d;
                    if (j3 != 0) {
                        i3 += 64;
                        iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j3);
                    }
                }
                i2 = iNumberOfTrailingZeros + i3;
            }
            synchronized (p.f1419b) {
                iA = p.f1422e.a(i2);
            }
        } else {
            iA = -1;
        }
        this.f1400d = iA;
    }

    public static void p(h hVar) {
        p.f1418a.n(hVar);
    }

    public final void a() {
        synchronized (p.f1419b) {
            b();
            o();
        }
    }

    public void b() {
        p.f1420c = p.f1420c.b(d());
    }

    public abstract void c();

    public int d() {
        return this.f1398b;
    }

    public m e() {
        return this.f1397a;
    }

    public abstract v1.c f();

    public abstract boolean g();

    public int h() {
        return 0;
    }

    public abstract v1.c i();

    public final h j() {
        A0.o oVar = p.f1418a;
        h hVar = (h) oVar.e();
        oVar.n(this);
        return hVar;
    }

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n(z zVar);

    public void o() {
        int i2 = this.f1400d;
        if (i2 >= 0) {
            p.u(i2);
            this.f1400d = -1;
        }
    }

    public void q(int i2) {
        this.f1398b = i2;
    }

    public void r(m mVar) {
        this.f1397a = mVar;
    }

    public void s(int i2) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract h t(v1.c cVar);
}
