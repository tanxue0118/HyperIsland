package p019h1;

import F1.InterfaceC0075w;
import com.subwayisland.ui.MainActivity;
import p000a.a;
import p016g1.AbstractC0127a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class y extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MainActivity f2895h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(MainActivity mainActivity, d dVar) {
        super(2, dVar);
        this.f2895h = mainActivity;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new y(this.f2895h, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((y) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a.V(obj);
        return AbstractC0127a.s(this.f2895h);
    }
}
