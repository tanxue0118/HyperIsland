package p027k0;

import C.C0005c0;
import C.C0006d;
import C.C0024m;
import C.M0;
import C.O0;
import C.r;
import K.a;
import K.f;
import N.b;
import android.view.View;
import com.subwayisland.R;
import java.util.Set;
import p025j1.l;
import v1.e;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class e1 extends j implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3511e;
    public final /* synthetic */ f1 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a f3512g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e1(f1 f1Var, a aVar, int i2) {
        super(2);
        this.f3511e = i2;
        this.f = f1Var;
        this.f3512g = aVar;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        switch (this.f3511e) {
            case 0:
                r rVar = (r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.y()) {
                    rVar.L();
                } else {
                    X.a(this.f.f3515d, this.f3512g, rVar, 0);
                }
                break;
            default:
                r rVar2 = (r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.y()) {
                    rVar2.L();
                } else {
                    f1 f1Var = this.f;
                    Object tag = f1Var.f3515d.getTag(R.id.inspection_slot_table_set);
                    Set set = (tag instanceof Set) && (!(tag instanceof x1.a) || (tag instanceof x1.e)) ? (Set) tag : null;
                    C0234w c0234w = f1Var.f3515d;
                    if (set == null) {
                        Object parent = c0234w.getParent();
                        View view = parent instanceof View ? (View) parent : null;
                        Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                        set = (!(tag2 instanceof Set) || ((tag2 instanceof x1.a) && !(tag2 instanceof x1.e))) ? null : (Set) tag2;
                    }
                    if (set != null) {
                        set.add(rVar2.f510c);
                        rVar2.f522p = true;
                        rVar2.f532z = true;
                        rVar2.f510c.b();
                        rVar2.f498E.b();
                        O0 o2 = rVar2.f499F;
                        M0 m2 = o2.f372a;
                        o2.f376e = m2.f368l;
                        o2.f = m2.f369m;
                    }
                    boolean zH = rVar2.h(f1Var);
                    Object objH = rVar2.H();
                    C0005c0 c0005c0 = C0024m.f475a;
                    if (zH || objH == c0005c0) {
                        objH = new c1(f1Var, null);
                        rVar2.Y(objH);
                    }
                    C0006d.d(rVar2, c0234w, (e) objH);
                    boolean zH2 = rVar2.h(f1Var);
                    Object objH2 = rVar2.H();
                    if (zH2 || objH2 == c0005c0) {
                        objH2 = new d1(f1Var, null);
                        rVar2.Y(objH2);
                    }
                    C0006d.d(rVar2, c0234w, (e) objH2);
                    C0006d.a(b.f1499a.a(set), f.b(-1193460702, new e1(f1Var, this.f3512g, 0), rVar2), rVar2, 56);
                }
                break;
        }
        return l.f3281a;
    }
}
