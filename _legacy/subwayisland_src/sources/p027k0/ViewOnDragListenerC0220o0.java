package p027k0;

import A0.i;
import O.n;
import R.a;
import R.c;
import R.d;
import R.e;
import android.view.DragEvent;
import android.view.View;
import androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1;
import p023j.C0158b;
import p023j.C0163g;
import p024j0.O;
import p024j0.m0;
import w1.p;

/* JADX INFO: renamed from: k0.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnDragListenerC0220o0 implements View.OnDragListener, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f3566a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0163g f3567b = new C0163g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DragAndDropModifierOnDragListener$modifier$1 f3568c = new O() { // from class: androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1
        @Override // p024j0.O
        public final n e() {
            return this.f2196a.f3566a;
        }

        public final boolean equals(Object obj) {
            return obj == this;
        }

        @Override // p024j0.O
        public final /* bridge */ /* synthetic */ void f(n nVar) {
        }

        public final int hashCode() {
            return this.f2196a.f3566a.hashCode();
        }
    };

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        i iVar = new i(7, dragEvent);
        int action = dragEvent.getAction();
        e eVar = this.f3566a;
        m0 m0Var = m0.f3213d;
        switch (action) {
            case 1:
                p pVar = new p();
                c cVar = new c(iVar, eVar, pVar);
                if (cVar.j(eVar) == m0Var) {
                    p000a.a.Y(eVar, cVar);
                }
                boolean z2 = pVar.f5161d;
                C0163g c0163g = this.f3567b;
                c0163g.getClass();
                C0158b c0158b = new C0158b(c0163g);
                while (c0158b.hasNext()) {
                    ((e) c0158b.next()).z0(iVar);
                }
                return z2;
            case 2:
                eVar.y0(iVar);
                return false;
            case 3:
                return eVar.v0(iVar);
            case 4:
                d dVar = new d(1);
                if (dVar.j(eVar) != m0Var) {
                    return false;
                }
                p000a.a.Y(eVar, dVar);
                return false;
            case 5:
                eVar.w0(iVar);
                return false;
            case 6:
                eVar.x0(iVar);
                return false;
            default:
                return false;
        }
    }
}
