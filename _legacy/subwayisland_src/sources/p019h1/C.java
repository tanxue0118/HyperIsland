package p019h1;

import C.InterfaceC0017i0;
import F1.AbstractC0077y;
import F1.InterfaceC0075w;
import com.subwayisland.ui.MainActivity;
import o1.a;
import p016g1.AbstractC0127a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class C extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2776h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MainActivity f2777i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0017i0 f2778j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(MainActivity mainActivity, InterfaceC0017i0 interfaceC0017i0, d dVar) {
        super(2, dVar);
        this.f2777i = mainActivity;
        this.f2778j = interfaceC0017i0;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new C(this.f2777i, this.f2778j, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f2776h;
        if (i2 == 0) {
            p000a.a.V(obj);
            this.f2776h = 1;
            if (AbstractC0077y.d(600L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
        }
        this.f2778j.setValue(AbstractC0127a.g(this.f2777i));
        return l.f3281a;
    }
}
