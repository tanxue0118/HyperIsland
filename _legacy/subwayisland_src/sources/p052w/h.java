package p052w;

import C.H0;
import O.o;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierElement;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import p010d0.i;
import p010d0.y;
import p023j.v;
import p054x.C0341m;
import p054x.E;
import p054x.b0;
import p054x.d0;

/* JADX INFO: loaded from: classes.dex */
public final class h implements H0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b0 f5086e;
    public final long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k f5087g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0341m f5088h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final o f5089i;

    public h(long j2, b0 b0Var, long j3) {
        k kVar = k.f5099c;
        this.f5085d = j2;
        this.f5086e = b0Var;
        this.f = j3;
        this.f5087g = kVar;
        g gVar = new g(this, 0);
        i iVar = new i(gVar, b0Var, j2);
        j jVar = new j(gVar, b0Var, j2);
        E e2 = new E(jVar, iVar, null);
        i iVar2 = y.f2491a;
        this.f5089i = new SuspendPointerInputElement(jVar, iVar, e2, 4).d(new PointerHoverIconModifierElement(false));
    }

    @Override // C.H0
    public final void a() {
        C0341m c0341m = this.f5088h;
        if (c0341m != null) {
            ((d0) this.f5086e).d(c0341m);
            this.f5088h = null;
        }
    }

    @Override // C.H0
    public final void b() {
        g gVar = new g(this, 1);
        g gVar2 = new g(this, 2);
        long j2 = this.f5085d;
        C0341m c0341m = new C0341m(j2, gVar, gVar2);
        d0 d0Var = (d0) this.f5086e;
        if (j2 == 0) {
            throw new IllegalArgumentException(("The selectable contains an invalid id: " + j2).toString());
        }
        v vVar = d0Var.f5279c;
        if (vVar.b(j2)) {
            throw new IllegalArgumentException(("Another selectable with the id: " + c0341m + ".selectableId has already subscribed.").toString());
        }
        int iC = vVar.c(j2);
        vVar.f3001b[iC] = j2;
        vVar.f3002c[iC] = c0341m;
        d0Var.f5278b.add(c0341m);
        d0Var.f5277a = false;
        this.f5088h = c0341m;
    }

    @Override // C.H0
    public final void d() {
        C0341m c0341m = this.f5088h;
        if (c0341m != null) {
            ((d0) this.f5086e).d(c0341m);
            this.f5088h = null;
        }
    }
}
