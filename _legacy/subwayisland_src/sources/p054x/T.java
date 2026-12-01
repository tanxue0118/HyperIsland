package p054x;

import C.C0029o0;
import U.c;
import p000a.a;
import p018h0.j;
import p050v.e;
import p050v.q;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class T implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f5227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W f5228b;

    public T(boolean z2, W w2) {
        this.f5227a = z2;
        this.f5228b = w2;
    }

    @Override // p050v.q
    public final void a() {
        W w2 = this.f5228b;
        w2.f5251s = true;
        w2.p();
        w2.f5248p.setValue(null);
        w2.f5249q.setValue(null);
    }

    @Override // p050v.q
    public final void b() {
        W w2 = this.f5228b;
        w2.f5251s = true;
        w2.p();
        w2.f5248p.setValue(null);
        w2.f5249q.setValue(null);
    }

    @Override // p050v.q
    public final void c(long j2) {
        W w2 = this.f5228b;
        if (w2.c() == null) {
            return;
        }
        C0344p c0344pE = w2.e();
        i.b(c0344pE);
        boolean z2 = this.f5227a;
        Object objE = w2.f5234a.f5279c.e((z2 ? c0344pE.f5330a : c0344pE.f5331b).f5329c);
        if (objE == null) {
            throw new IllegalStateException("SelectionRegistrar should contain the current selection's selectableIds");
        }
        C0341m c0341m = (C0341m) objE;
        j jVarC = c0341m.c();
        if (jVarC == null) {
            throw new IllegalStateException("Current selectable should have layout coordinates.");
        }
        long jA = c0341m.a(c0344pE, z2);
        if (a.C(jA)) {
            return;
        }
        float f = J.f5197a;
        w2.f5244l.setValue(new c(w2.j().h(jVarC, a.b(c.d(jA), c.e(jA) - 1.0f))));
        w2.f5245m.setValue(new c(0L));
    }

    @Override // p050v.q
    public final void d(long j2) {
        W w2 = this.f5228b;
        if (w2.c() == null) {
            return;
        }
        C0029o0 c0029o0 = w2.f5245m;
        c0029o0.setValue(new c(c.h(((c) c0029o0.getValue()).f1681a, j2)));
        C0029o0 c0029o1 = w2.f5244l;
        long jH = c.h(((c) c0029o1.getValue()).f1681a, ((c) c0029o0.getValue()).f1681a);
        if (w2.o(jH, ((c) c0029o1.getValue()).f1681a, this.f5227a, r.f5338g)) {
            c0029o1.setValue(new c(jH));
            c0029o0.setValue(new c(0L));
        }
    }

    @Override // p050v.q
    public final void e() {
        C0344p c0344pE;
        j jVarC;
        W w2 = this.f5228b;
        boolean z2 = this.f5227a;
        if ((z2 ? (c) w2.f5246n.getValue() : (c) w2.f5247o.getValue()) == null || (c0344pE = w2.e()) == null) {
            return;
        }
        C0341m c0341m = (C0341m) w2.f5234a.f5279c.e((z2 ? c0344pE.f5330a : c0344pE.f5331b).f5329c);
        if (c0341m == null || (jVarC = c0341m.c()) == null) {
            return;
        }
        long jA = c0341m.a(c0344pE, z2);
        if (a.C(jA)) {
            return;
        }
        float f = J.f5197a;
        w2.f5249q.setValue(new c(w2.j().h(jVarC, a.b(c.d(jA), c.e(jA) - 1.0f))));
        w2.f5248p.setValue(z2 ? e.f4967d : e.f4968e);
        w2.f5251s = false;
        w2.p();
    }

    @Override // p050v.q
    public final void onCancel() {
        W w2 = this.f5228b;
        w2.f5251s = true;
        w2.p();
        w2.f5248p.setValue(null);
        w2.f5249q.setValue(null);
    }
}
