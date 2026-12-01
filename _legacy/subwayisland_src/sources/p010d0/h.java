package p010d0;

import E.d;
import F1.InterfaceC0058e;
import T.t;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import p018h0.j;
import p023j.o;
import p025j1.l;
import p038p.C0294h;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f2444a;

    public h(int i2) {
        switch (i2) {
            case 1:
                this.f2444a = new d(new C0294h[16]);
                break;
            default:
                this.f2444a = new d(new g[16]);
                break;
        }
    }

    public boolean a(o oVar, j jVar, t tVar, boolean z2) {
        d dVar = this.f2444a;
        int i2 = dVar.f;
        if (i2 <= 0) {
            return false;
        }
        Object[] objArr = dVar.f706d;
        int i3 = 0;
        boolean z3 = false;
        do {
            z3 = ((g) objArr[i3]).a(oVar, jVar, tVar, z2) || z3;
            i3++;
        } while (i3 < i2);
        return z3;
    }

    public void b(CancellationException cancellationException) {
        d dVar = this.f2444a;
        int i2 = dVar.f;
        InterfaceC0058e[] interfaceC0058eArr = new InterfaceC0058e[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            interfaceC0058eArr[i3] = ((C0294h) dVar.f706d[i3]).f4295b;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            interfaceC0058eArr[i4].A(cancellationException);
        }
        if (!dVar.j()) {
            throw new IllegalStateException("uncancelled requests present");
        }
    }

    public void c(t tVar) {
        d dVar = this.f2444a;
        int i2 = dVar.f;
        while (true) {
            i2--;
            if (-1 >= i2) {
                return;
            }
            if (((g) dVar.f706d[i2]).f2438c.f902a == 0) {
                dVar.m(i2);
            }
        }
    }

    public void d() {
        int i2 = 0;
        while (true) {
            d dVar = this.f2444a;
            if (i2 >= dVar.f) {
                return;
            }
            g gVar = (g) dVar.f706d[i2];
            if (gVar.f2437b.f1557p) {
                i2++;
                gVar.d();
            } else {
                gVar.f();
                dVar.m(i2);
            }
        }
    }

    public void e() throws IllegalAccessException, InvocationTargetException {
        d dVar = this.f2444a;
        int i2 = 0;
        int i3 = new B1.d(0, dVar.f - 1, 1).f262e;
        if (i3 >= 0) {
            while (true) {
                ((C0294h) dVar.f706d[i2]).f4295b.e(l.f3281a);
                if (i2 == i3) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        dVar.g();
    }
}
