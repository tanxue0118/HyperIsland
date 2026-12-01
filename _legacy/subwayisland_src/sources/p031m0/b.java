package p031m0;

import C.C0005c0;
import C.C0006d;
import C.C0029o0;
import C.C0034r0;
import C.G;
import F1.AbstractC0077y;
import F1.C0068o;
import U.d;
import android.R;
import android.view.Menu;
import p025j1.c;
import p025j1.l;
import p030m.AbstractC0248g;
import p033n.d0;
import p038p.C0300n;
import p038p.C0301o;
import p038p.j0;
import p038p.p0;
import v1.a;

/* JADX INFO: loaded from: classes.dex */
public final class b implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f3868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f3869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f3870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f3872e;
    public Object f;

    public b(C0034r0 c0034r0) {
        d dVar = d.f1682e;
        this.f3868a = c0034r0;
        this.f = dVar;
        this.f3869b = null;
        this.f3870c = null;
        this.f3871d = null;
        this.f3872e = null;
    }

    public static void f(int i2, Menu menu) {
        int i3;
        int iB = AbstractC0248g.b(i2);
        int iB2 = AbstractC0248g.b(i2);
        if (iB2 == 0) {
            i3 = R.string.copy;
        } else if (iB2 == 1) {
            i3 = R.string.paste;
        } else if (iB2 == 2) {
            i3 = R.string.cut;
        } else {
            if (iB2 != 3) {
                throw new C0068o();
            }
            i3 = R.string.selectAll;
        }
        menu.add(0, iB, AbstractC0248g.b(i2), i3).setShowAsAction(1);
    }

    public static void g(Menu menu, int i2, a aVar) {
        if (aVar != null && menu.findItem(AbstractC0248g.b(i2)) == null) {
            f(i2, menu);
        } else {
            if (aVar != null || menu.findItem(AbstractC0248g.b(i2)) == null) {
                return;
            }
            menu.removeItem(AbstractC0248g.b(i2));
        }
    }

    @Override // p038p.j0
    public boolean b() {
        return ((Boolean) ((C0029o0) this.f3871d).getValue()).booleanValue();
    }

    @Override // p038p.j0
    public float c(float f) {
        return ((Number) ((G) this.f3868a).j(Float.valueOf(f))).floatValue();
    }

    @Override // p038p.j0
    public Object e(int i2, p0 p0Var, p1.c cVar) {
        Object objC = AbstractC0077y.c(new C0300n(this, i2, p0Var, null), cVar);
        return objC == o1.a.f4158d ? objC : l.f3281a;
    }

    public b(G g2) {
        this.f3868a = g2;
        this.f3869b = new C0301o(this);
        this.f3870c = new d0();
        Boolean bool = Boolean.FALSE;
        C0005c0 c0005c0 = C0005c0.f448i;
        this.f3871d = C0006d.E(bool, c0005c0);
        this.f3872e = C0006d.E(bool, c0005c0);
        this.f = C0006d.E(bool, c0005c0);
    }
}
