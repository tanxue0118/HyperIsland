package p027k0;

import C.C0050z0;
import C.G0;
import F1.InterfaceC0075w;
import I1.w;
import android.view.View;
import com.subwayisland.R;
import o1.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class R0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3424h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ G0 f3425i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ View f3426j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R0(G0 g0, View view, d dVar) {
        super(2, dVar);
        this.f3425i = g0;
        this.f3426j = view;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new R0(this.f3425i, this.f3426j, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((R0) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f3424h;
        l lVar = l.f3281a;
        G0 g0 = this.f3425i;
        View view = this.f3426j;
        try {
            if (i2 == 0) {
                p000a.a.V(obj);
                this.f3424h = 1;
                Object objD = w.d(g0.f323r, new C0050z0(2, null), this);
                if (objD != aVar) {
                    objD = lVar;
                }
                if (objD == aVar) {
                    return aVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p000a.a.V(obj);
            }
            if (b1.b(view) == g0) {
                view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
            }
            return lVar;
        } catch (Throwable th) {
            if (b1.b(view) == g0) {
                view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
            }
            throw th;
        }
    }
}
