package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: androidx.lifecycle.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0114g implements r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2253d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f2254e;
    public final Object f;

    public C0114g(InterfaceC0112e interfaceC0112e, r rVar) {
        w1.i.e(interfaceC0112e, "defaultLifecycleObserver");
        this.f2254e = interfaceC0112e;
        this.f = rVar;
    }

    @Override // androidx.lifecycle.r
    public final void d(t tVar, EnumC0121n enumC0121n) {
        switch (this.f2253d) {
            case 0:
                int i2 = AbstractC0113f.f2252a[enumC0121n.ordinal()];
                InterfaceC0112e interfaceC0112e = (InterfaceC0112e) this.f2254e;
                switch (i2) {
                    case 1:
                        interfaceC0112e.getClass();
                        break;
                    case 2:
                        interfaceC0112e.c(tVar);
                        break;
                    case 3:
                        interfaceC0112e.a(tVar);
                        break;
                    case 4:
                        interfaceC0112e.getClass();
                        break;
                    case 5:
                        interfaceC0112e.b(tVar);
                        break;
                    case 6:
                        interfaceC0112e.getClass();
                        break;
                    case 7:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                }
                r rVar = (r) this.f;
                if (rVar != null) {
                    rVar.d(tVar, enumC0121n);
                    return;
                }
                return;
            case 1:
                if (enumC0121n == EnumC0121n.ON_START) {
                    ((v) this.f2254e).f(this);
                    ((p005b1.e) this.f).c();
                    return;
                }
                return;
            default:
                HashMap map = ((C0108a) this.f).f2243a;
                List list = (List) map.get(enumC0121n);
                s sVar = (s) this.f2254e;
                C0108a.a(list, tVar, enumC0121n, sVar);
                C0108a.a((List) map.get(EnumC0121n.ON_ANY), tVar, enumC0121n, sVar);
                return;
        }
    }

    public C0114g(s sVar) {
        this.f2254e = sVar;
        C0110c c0110c = C0110c.f2247c;
        Class<?> cls = sVar.getClass();
        C0108a c0108a = (C0108a) c0110c.f2248a.get(cls);
        this.f = c0108a == null ? c0110c.a(cls, null) : c0108a;
    }

    public C0114g(v vVar, p005b1.e eVar) {
        this.f2254e = vVar;
        this.f = eVar;
    }
}
