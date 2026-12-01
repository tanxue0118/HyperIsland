package p019h1;

import C.InterfaceC0017i0;
import F1.AbstractC0077y;
import F1.InterfaceC0075w;
import com.subwayisland.ui.MainActivity;
import o1.a;
import p016g1.AbstractC0127a;
import p016g1.D;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class B extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2772h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MainActivity f2773i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0017i0 f2774j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0017i0 f2775k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(MainActivity mainActivity, InterfaceC0017i0 interfaceC0017i0, InterfaceC0017i0 interfaceC0017i1, d dVar) {
        super(2, dVar);
        this.f2773i = mainActivity;
        this.f2774j = interfaceC0017i0;
        this.f2775k = interfaceC0017i1;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new B(this.f2773i, this.f2774j, this.f2775k, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((B) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f2772h;
        if (i2 == 0) {
            p000a.a.V(obj);
            if (((Number) this.f2774j.getValue()).intValue() > 0) {
                this.f2772h = 1;
                if (AbstractC0077y.d(1200L, this) == aVar) {
                    return aVar;
                }
            }
            return l.f3281a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p000a.a.V(obj);
        D d2 = D.f2571a;
        MainActivity mainActivity = this.f2773i;
        D.d(mainActivity);
        this.f2775k.setValue(AbstractC0127a.g(mainActivity));
        return l.f3281a;
    }
}
