package M;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: M.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0091d extends C0090c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0090c f1392o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1393p;

    public C0091d(int i2, m mVar, v1.c cVar, v1.c cVar2, C0090c c0090c) {
        super(i2, mVar, cVar, cVar2);
        this.f1392o = c0090c;
        c0090c.k();
    }

    @Override // M.C0090c, M.h
    public final void c() {
        if (this.f1399c) {
            return;
        }
        super.c();
        if (this.f1393p) {
            return;
        }
        this.f1393p = true;
        this.f1392o.l();
    }

    @Override // M.C0090c
    public final u v() {
        C0090c c0090c = this.f1392o;
        if (c0090c.f1391m || c0090c.f1399c) {
            return new i();
        }
        p023j.D d2 = this.f1386h;
        int i2 = this.f1398b;
        HashMap mapC = d2 != null ? p.c(c0090c, this, c0090c.e()) : null;
        Object obj = p.f1419b;
        synchronized (obj) {
            try {
                p.d(this);
                if (d2 == null || d2.f2941d == 0) {
                    a();
                } else {
                    u uVarY = y(this.f1392o.d(), mapC, this.f1392o.e());
                    if (!uVarY.equals(j.f1401b)) {
                        return uVarY;
                    }
                    p023j.D dW = this.f1392o.w();
                    if (dW != null) {
                        dW.i(d2);
                    } else {
                        this.f1392o.A(d2);
                        this.f1386h = null;
                    }
                }
                if (this.f1392o.d() < i2) {
                    this.f1392o.u();
                }
                C0090c c0090c2 = this.f1392o;
                c0090c2.r(c0090c2.e().b(i2).a(this.f1388j));
                this.f1392o.z(i2);
                C0090c c0090c3 = this.f1392o;
                int i3 = this.f1400d;
                this.f1400d = -1;
                if (i3 >= 0) {
                    int[] iArr = c0090c3.f1389k;
                    w1.i.e(iArr, "<this>");
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i3;
                    c0090c3.f1389k = iArrCopyOf;
                } else {
                    c0090c3.getClass();
                }
                C0090c c0090c4 = this.f1392o;
                m mVar = this.f1388j;
                c0090c4.getClass();
                synchronized (obj) {
                    c0090c4.f1388j = c0090c4.f1388j.d(mVar);
                    C0090c c0090c5 = this.f1392o;
                    int[] iArr2 = this.f1389k;
                    c0090c5.getClass();
                    if (iArr2.length != 0) {
                        int[] iArr3 = c0090c5.f1389k;
                        if (iArr3.length != 0) {
                            int length2 = iArr3.length;
                            int length3 = iArr2.length;
                            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                            System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                            w1.i.b(iArrCopyOf2);
                            iArr2 = iArrCopyOf2;
                        }
                        c0090c5.f1389k = iArr2;
                    }
                }
                this.f1391m = true;
                if (!this.f1393p) {
                    this.f1393p = true;
                    this.f1392o.l();
                }
                return j.f1401b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
