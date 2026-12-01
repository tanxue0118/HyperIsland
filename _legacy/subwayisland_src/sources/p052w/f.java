package p052w;

import A0.i;
import p018h0.m;
import p018h0.o;
import p018h0.p;
import p024j0.AbstractC0174i;
import p024j0.B;
import p024j0.InterfaceC0176k;
import p024j0.InterfaceC0177l;
import p024j0.InterfaceC0183s;
import p024j0.K;
import p024j0.X;
import p045s0.C0325e;
import p045s0.F;
import p054x.C0352y;
import p054x.d0;
import p055x0.d;
import v1.c;

/* JADX INFO: loaded from: classes.dex */
public final class f extends AbstractC0174i implements InterfaceC0183s, InterfaceC0176k, InterfaceC0177l {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public h f5081s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final c f5082t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final n f5083u;

    public f(C0325e c0325e, F f, d dVar, c cVar, int i2, boolean z2, int i3, int i4, h hVar, i iVar) {
        this.f5081s = hVar;
        n nVar = new n(c0325e, f, dVar, cVar, i2, z2, i3, i4, null, null, hVar, iVar, null);
        v0(nVar);
        this.f5083u = nVar;
        if (this.f5081s == null) {
            throw new IllegalArgumentException("Do not use SelectionCapableStaticTextModifier unless selectionController != null");
        }
    }

    @Override // p024j0.InterfaceC0183s
    public final int E(K k2, m mVar, int i2) {
        return this.f5083u.E(k2, mVar, i2);
    }

    @Override // p024j0.InterfaceC0183s
    public final int N(K k2, m mVar, int i2) {
        return this.f5083u.N(k2, mVar, i2);
    }

    @Override // p024j0.InterfaceC0183s
    public final int Y(K k2, m mVar, int i2) {
        return this.f5083u.Y(k2, mVar, i2);
    }

    @Override // p024j0.InterfaceC0176k
    public final void b(B b2) {
        this.f5083u.b(b2);
    }

    @Override // p024j0.InterfaceC0183s
    public final o g(p pVar, m mVar, long j2) {
        return this.f5083u.g(pVar, mVar, j2);
    }

    @Override // p024j0.InterfaceC0177l
    public final void h0(X x2) {
        h hVar = this.f5081s;
        if (hVar != null) {
            hVar.f5087g = k.a(hVar.f5087g, x2, null, 2);
            d0 d0Var = (d0) hVar.f5086e;
            d0Var.f5277a = false;
            C0352y c0352y = d0Var.f5281e;
            if (c0352y != null) {
                c0352y.j(Long.valueOf(hVar.f5085d));
            }
        }
    }

    @Override // p024j0.InterfaceC0183s
    public final int o(K k2, m mVar, int i2) {
        return this.f5083u.o(k2, mVar, i2);
    }
}
