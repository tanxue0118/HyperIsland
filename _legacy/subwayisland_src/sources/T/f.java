package T;

import p023j.D;
import p023j.G;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H0.q f1637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f1638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D f1639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D f1640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D f1641e;
    public final D f;

    public f(H0.q qVar, e eVar) {
        this.f1637a = qVar;
        this.f1638b = eVar;
        int i2 = G.f2945a;
        this.f1639c = new D();
        this.f1640d = new D();
        this.f1641e = new D();
        this.f = new D();
    }

    public final boolean a() {
        return this.f1639c.h() || this.f1641e.h() || this.f1640d.h();
    }

    public final void b(D d2, Object obj) {
        if (d2.a(obj) && this.f1639c.f2941d + this.f1640d.f2941d + this.f1641e.f2941d == 1) {
            this.f1637a.j(new e(0, this, f.class, "invalidateNodes", "invalidateNodes()V", 0, 0));
        }
    }
}
