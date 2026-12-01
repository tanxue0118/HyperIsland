package R;

import A0.i;
import H0.f;
import O.n;
import android.view.DragEvent;
import p024j0.InterfaceC0173h;
import p024j0.n0;
import w1.t;

/* JADX INFO: loaded from: classes.dex */
public final class e extends n implements n0, InterfaceC0173h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public e f1601q;

    @Override // p024j0.n0
    public final Object M() {
        return b.f1599a;
    }

    @Override // O.n
    public final void p0() {
        this.f1601q = null;
    }

    public final boolean v0(i iVar) {
        e eVar = this.f1601q;
        if (eVar == null) {
            return false;
        }
        return eVar.v0(iVar);
    }

    public final void w0(i iVar) {
        e eVar = this.f1601q;
        if (eVar != null) {
            eVar.w0(iVar);
        }
    }

    public final void x0(i iVar) {
        e eVar = this.f1601q;
        if (eVar != null) {
            eVar.x0(iVar);
        }
        this.f1601q = null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    public final void y0(i iVar) {
        n0 n0Var;
        e eVar;
        e eVar2 = this.f1601q;
        if (eVar2 != null) {
            DragEvent dragEvent = (DragEvent) iVar.f33e;
            if (p004b0.c.h(eVar2, p000a.a.b(dragEvent.getX(), dragEvent.getY()))) {
                eVar = eVar2;
            } else {
                if (this.f1546d.f1557p) {
                    t tVar = new t();
                    p000a.a.Y(this, new f(tVar, this, iVar, 2));
                    n0Var = (n0) tVar.f5165d;
                } else {
                    n0Var = null;
                }
                eVar = (e) n0Var;
            }
        } else {
            if (this.f1546d.f1557p) {
                n0Var = null;
            } else {
                t tVar2 = new t();
                p000a.a.Y(this, new f(tVar2, this, iVar, 2));
                n0Var = (n0) tVar2.f5165d;
            }
            eVar = (e) n0Var;
        }
        if (eVar != null && eVar2 == null) {
            eVar.w0(iVar);
            eVar.y0(iVar);
        } else if (eVar == null && eVar2 != null) {
            eVar2.x0(iVar);
        } else if (!w1.i.a(eVar, eVar2)) {
            if (eVar != null) {
                eVar.w0(iVar);
                eVar.y0(iVar);
            }
            if (eVar2 != null) {
                eVar2.x0(iVar);
            }
        } else if (eVar != null) {
            eVar.y0(iVar);
        }
        this.f1601q = eVar;
    }

    public final void z0(i iVar) {
        e eVar = this.f1601q;
        if (eVar != null) {
            eVar.z0(iVar);
        }
    }
}
