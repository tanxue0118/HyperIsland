package p027k0;

import A0.o;
import C.AbstractC0039u;
import C.C0045x;
import C.G;
import F1.AbstractC0077y;
import H1.b;
import H1.i;
import K.a;
import M.p;
import android.view.View;
import android.view.ViewGroup;
import com.subwayisland.R;
import java.util.ArrayList;
import java.util.List;
import p024j0.C0190z;
import p028k1.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ViewGroup.LayoutParams f3523a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0098  */
    /* JADX WARN: Code duplicated, block: B:25:0x009d  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ba  */
    public static final f1 a(AbstractC0191a abstractC0191a, AbstractC0039u abstractC0039u, a aVar) {
        C0234w c0234w;
        C0045x c0045x;
        f1 f1Var;
        if (AbstractC0225r0.f3576a.compareAndSet(false, true)) {
            b bVarA = i.a(1, 0, 6);
            AbstractC0077y.o(AbstractC0077y.a((p035n1.i) C0196c0.f3491p.getValue()), null, 0, new C0224q0(bVarA, null), 3);
            G g2 = new G(16, bVarA);
            synchronized (p.f1419b) {
                p.f1424h = l.o0((List) p.f1424h, g2);
            }
            p.a();
        }
        if (abstractC0191a.getChildCount() > 0) {
            View childAt = abstractC0191a.getChildAt(0);
            if (childAt instanceof C0234w) {
                c0234w = (C0234w) childAt;
            }
            if (c0234w == null) {
                c0234w = new C0234w(abstractC0191a.getContext(), abstractC0039u.h());
                abstractC0191a.addView(c0234w.getView(), f3523a);
            }
            C0190z root = c0234w.getRoot();
            o oVar = new o();
            oVar.f40a = root;
            oVar.f41b = new ArrayList();
            oVar.f42c = root;
            c0045x = new C0045x(abstractC0039u, oVar);
            Object tag = c0234w.getView().getTag(R.id.wrapped_composition_tag);
            f1Var = tag instanceof f1 ? (f1) tag : null;
            if (f1Var == null) {
                f1Var = new f1(c0234w, c0045x);
                c0234w.getView().setTag(R.id.wrapped_composition_tag, f1Var);
            }
            f1Var.f(aVar);
            if (!w1.i.a(c0234w.getCoroutineContext(), abstractC0039u.h())) {
                c0234w.setCoroutineContext(abstractC0039u.h());
            }
            return f1Var;
        }
        abstractC0191a.removeAllViews();
        c0234w = null;
        if (c0234w == null) {
            c0234w = new C0234w(abstractC0191a.getContext(), abstractC0039u.h());
            abstractC0191a.addView(c0234w.getView(), f3523a);
        }
        C0190z root2 = c0234w.getRoot();
        o oVar2 = new o();
        oVar2.f40a = root2;
        oVar2.f41b = new ArrayList();
        oVar2.f42c = root2;
        c0045x = new C0045x(abstractC0039u, oVar2);
        Object tag2 = c0234w.getView().getTag(R.id.wrapped_composition_tag);
        if (tag2 instanceof f1) {
        }
        if (f1Var == null) {
            f1Var = new f1(c0234w, c0045x);
            c0234w.getView().setTag(R.id.wrapped_composition_tag, f1Var);
        }
        f1Var.f(aVar);
        if (!w1.i.a(c0234w.getCoroutineContext(), abstractC0039u.h())) {
            c0234w.setCoroutineContext(abstractC0039u.h());
        }
        return f1Var;
    }
}
