package p019h1;

import C.InterfaceC0017i0;
import F1.AbstractC0077y;
import F1.E;
import F1.InterfaceC0075w;
import M1.c;
import com.subwayisland.ui.MainActivity;
import o1.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class z extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC0017i0 f2896h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2897i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ MainActivity f2898j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0017i0 f2899k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(MainActivity mainActivity, InterfaceC0017i0 interfaceC0017i0, d dVar) {
        super(2, dVar);
        this.f2898j = mainActivity;
        this.f2899k = interfaceC0017i0;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new z(this.f2898j, this.f2899k, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((z) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        InterfaceC0017i0 interfaceC0017i0;
        a aVar = a.f4158d;
        int i2 = this.f2897i;
        if (i2 == 0) {
            p000a.a.V(obj);
            c cVar = E.f772b;
            y yVar = new y(this.f2898j, null);
            InterfaceC0017i0 interfaceC0017i1 = this.f2899k;
            this.f2896h = interfaceC0017i1;
            this.f2897i = 1;
            obj = AbstractC0077y.v(cVar, yVar, this);
            if (obj == aVar) {
                return aVar;
            }
            interfaceC0017i0 = interfaceC0017i1;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC0017i0 = this.f2896h;
            p000a.a.V(obj);
        }
        interfaceC0017i0.setValue((String) obj);
        return l.f3281a;
    }
}
