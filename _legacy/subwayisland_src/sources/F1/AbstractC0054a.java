package F1;

import java.lang.reflect.InvocationTargetException;
import p030m.AbstractC0248g;
import p033n.AbstractC0278w;

/* JADX INFO: renamed from: F1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0054a extends e0 implements p035n1.d, InterfaceC0075w {
    public final p035n1.i f;

    public AbstractC0054a(p035n1.i iVar, boolean z2) {
        super(z2);
        T((V) iVar.k(C0072t.f843e));
        this.f = iVar.t(this);
    }

    @Override // F1.e0
    public final String H() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // F1.e0
    public final void S(C0068o c0068o) throws IllegalAccessException, InvocationTargetException {
        AbstractC0077y.j(c0068o, this.f);
    }

    @Override // F1.e0
    public final void Y(Object obj) {
        if (!(obj instanceof C0066m)) {
            f0(obj);
        } else {
            C0066m c0066m = (C0066m) obj;
            e0(c0066m.f830a, C0066m.f829b.get(c0066m) != 0);
        }
    }

    @Override // p035n1.d
    public final void e(Object obj) {
        Throwable thA = p025j1.i.a(obj);
        if (thA != null) {
            obj = new C0066m(thA, false);
        }
        Object objV = V(obj);
        if (objV == AbstractC0077y.f849e) {
            return;
        }
        D(objV);
    }

    public void e0(Throwable th, boolean z2) {
    }

    public void f0(Object obj) {
    }

    public final void g0(int i2, AbstractC0054a abstractC0054a, v1.e eVar) {
        int iB = AbstractC0248g.b(i2);
        if (iB == 0) {
            p000a.a.Q(eVar, abstractC0054a, this);
            return;
        }
        if (iB != 1) {
            if (iB == 2) {
                w1.i.e(eVar, "<this>");
                AbstractC0278w.k(AbstractC0278w.d(abstractC0054a, this, eVar)).e(p025j1.l.f3281a);
                return;
            }
            if (iB != 3) {
                throw new C0068o();
            }
            try {
                p035n1.i iVar = this.f;
                Object objM = K1.a.m(iVar, null);
                try {
                    w1.w.d(2, eVar);
                    Object objG = eVar.g(abstractC0054a, this);
                    K1.a.g(iVar, objM);
                    if (objG != o1.a.f4158d) {
                        e(objG);
                    }
                } catch (Throwable th) {
                    K1.a.g(iVar, objM);
                    throw th;
                }
            } catch (Throwable th2) {
                e(p000a.a.k(th2));
            }
        }
    }

    @Override // p035n1.d
    public final p035n1.i w() {
        return this.f;
    }

    @Override // F1.InterfaceC0075w
    public final p035n1.i y() {
        return this.f;
    }
}
