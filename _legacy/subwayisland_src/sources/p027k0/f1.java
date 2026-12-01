package p027k0;

import C.AbstractC0018j;
import C.C0006d;
import C.C0012g;
import C.C0043w;
import C.C0045x;
import C.InterfaceC0037t;
import C.O0;
import D.C0051a;
import K.a;
import androidx.lifecycle.EnumC0121n;
import androidx.lifecycle.r;
import androidx.lifecycle.t;
import androidx.lifecycle.v;
import com.subwayisland.R;

/* JADX INFO: loaded from: classes.dex */
public final class f1 implements InterfaceC0037t, r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0234w f3515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0045x f3516e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public v f3517g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f3518h = AbstractC0208i0.f3525a;

    public f1(C0234w c0234w, C0045x c0045x) {
        this.f3515d = c0234w;
        this.f3516e = c0045x;
    }

    @Override // androidx.lifecycle.r
    public final void d(t tVar, EnumC0121n enumC0121n) {
        if (enumC0121n == EnumC0121n.ON_DESTROY) {
            e();
        } else {
            if (enumC0121n != EnumC0121n.ON_CREATE || this.f) {
                return;
            }
            f(this.f3518h);
        }
    }

    public final void e() {
        if (!this.f) {
            this.f = true;
            this.f3515d.getView().setTag(R.id.wrapped_composition_tag, null);
            v vVar = this.f3517g;
            if (vVar != null) {
                vVar.f(this);
            }
        }
        C0045x c0045x = this.f3516e;
        synchronized (c0045x.f560g) {
            try {
                C.r rVar = c0045x.f573t;
                if (rVar.f496C) {
                    C0006d.N("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                    throw null;
                }
                if (!c0045x.f574u) {
                    c0045x.f574u = true;
                    a aVar = AbstractC0018j.f470b;
                    C0051a c0051a = rVar.f502I;
                    if (c0051a != null) {
                        c0045x.e(c0051a);
                    }
                    boolean z2 = c0045x.f562i.f362e > 0;
                    if (z2 || !c0045x.f561h.f2936d.g()) {
                        C0043w c0043w = new C0043w(c0045x.f561h);
                        if (z2) {
                            O0 o0D = c0045x.f562i.d();
                            try {
                                C0006d.I(o0D, c0043w);
                                o0D.e(true);
                                c0045x.f559e.b();
                                c0045x.f559e.l();
                                c0043w.e();
                            } catch (Throwable th) {
                                o0D.e(false);
                                throw th;
                            }
                        }
                        c0043w.d();
                    }
                    c0045x.f573t.n();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        c0045x.f558d.o(c0045x);
    }

    public final void f(a aVar) {
        this.f3515d.setOnViewTreeOwnersAvailable(new C0012g(this, 13, aVar));
    }
}
