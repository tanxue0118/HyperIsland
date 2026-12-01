package androidx.compose.foundation.gestures;

import C.AbstractC0026n;
import I1.i;
import O.n;
import p004b0.c;
import p010d0.D;
import p024j0.O;
import p033n.h0;
import p038p.C0290e;
import p038p.C0297k;
import p038p.InterfaceC0288d;
import p038p.M;
import p038p.i0;
import p038p.j0;
import p038p.q0;

/* JADX INFO: loaded from: classes.dex */
final class ScrollableElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f2081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final M f2082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h0 f2083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2085e;
    public final i f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p040q.i f2086g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final InterfaceC0288d f2087h;

    public ScrollableElement(i iVar, h0 h0Var, InterfaceC0288d interfaceC0288d, M m2, j0 j0Var, p040q.i iVar2, boolean z2, boolean z3) {
        this.f2081a = j0Var;
        this.f2082b = m2;
        this.f2083c = h0Var;
        this.f2084d = z2;
        this.f2085e = z3;
        this.f = iVar;
        this.f2086g = iVar2;
        this.f2087h = interfaceC0288d;
    }

    @Override // p024j0.O
    public final n e() {
        h0 h0Var = this.f2083c;
        M m2 = this.f2082b;
        p040q.i iVar = this.f2086g;
        return new i0(this.f, h0Var, this.f2087h, m2, this.f2081a, iVar, this.f2084d, this.f2085e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollableElement)) {
            return false;
        }
        ScrollableElement scrollableElement = (ScrollableElement) obj;
        return w1.i.a(this.f2081a, scrollableElement.f2081a) && this.f2082b == scrollableElement.f2082b && w1.i.a(this.f2083c, scrollableElement.f2083c) && this.f2084d == scrollableElement.f2084d && this.f2085e == scrollableElement.f2085e && w1.i.a(this.f, scrollableElement.f) && w1.i.a(this.f2086g, scrollableElement.f2086g) && w1.i.a(this.f2087h, scrollableElement.f2087h);
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        boolean z2;
        D d2;
        i0 i0Var = (i0) nVar;
        boolean z3 = i0Var.f4318u;
        boolean z4 = this.f2084d;
        boolean z5 = true;
        boolean z6 = false;
        if (z3 != z4) {
            i0Var.f4311G.f4262e = z4;
            i0Var.f4308D.f4247q = z4;
            z2 = true;
        } else {
            z2 = false;
        }
        i iVar = this.f;
        i iVar2 = iVar == null ? i0Var.f4309E : iVar;
        q0 q0Var = i0Var.f4310F;
        j0 j0Var = q0Var.f4379a;
        j0 j0Var2 = this.f2081a;
        if (!w1.i.a(j0Var, j0Var2)) {
            q0Var.f4379a = j0Var2;
            z6 = true;
        }
        h0 h0Var = this.f2083c;
        q0Var.f4380b = h0Var;
        M m2 = q0Var.f4382d;
        M m3 = this.f2082b;
        if (m2 != m3) {
            q0Var.f4382d = m3;
            z6 = true;
        }
        boolean z7 = q0Var.f4383e;
        boolean z8 = this.f2085e;
        if (z7 != z8) {
            q0Var.f4383e = z8;
            z6 = true;
        }
        q0Var.f4381c = iVar2;
        q0Var.f = i0Var.f4307C;
        C0297k c0297k = i0Var.f4312H;
        c0297k.f4329q = m3;
        c0297k.f4331s = z8;
        c0297k.f4332t = this.f2087h;
        i0Var.f4305A = h0Var;
        i0Var.f4306B = iVar;
        C0290e c0290e = C0290e.f4280g;
        M m4 = q0Var.f4382d;
        M m5 = M.f4233d;
        if (m4 != m5) {
            m5 = M.f4234e;
        }
        i0Var.f4317t = c0290e;
        if (i0Var.f4318u != z4) {
            i0Var.f4318u = z4;
            if (!z4) {
                i0Var.B0();
                D d3 = i0Var.f4323z;
                if (d3 != null) {
                    i0Var.w0(d3);
                }
                i0Var.f4323z = null;
            }
            z6 = true;
        }
        p040q.i iVar3 = i0Var.f4319v;
        p040q.i iVar4 = this.f2086g;
        if (!w1.i.a(iVar3, iVar4)) {
            i0Var.B0();
            i0Var.f4319v = iVar4;
        }
        if (i0Var.f4316s != m5) {
            i0Var.f4316s = m5;
        } else {
            z5 = z6;
        }
        if (z5 && (d2 = i0Var.f4323z) != null) {
            d2.x0();
        }
        if (z2) {
            i0Var.f4314J = null;
            i0Var.f4315K = null;
            c.H(i0Var);
        }
    }

    public final int hashCode() {
        int iHashCode = (this.f2082b.hashCode() + (this.f2081a.hashCode() * 31)) * 31;
        h0 h0Var = this.f2083c;
        int iC = AbstractC0026n.c(AbstractC0026n.c((iHashCode + (h0Var != null ? h0Var.hashCode() : 0)) * 31, 31, this.f2084d), 31, this.f2085e);
        i iVar = this.f;
        int iHashCode2 = (iC + (iVar != null ? iVar.hashCode() : 0)) * 31;
        p040q.i iVar2 = this.f2086g;
        int iHashCode3 = (iHashCode2 + (iVar2 != null ? iVar2.hashCode() : 0)) * 31;
        InterfaceC0288d interfaceC0288d = this.f2087h;
        return iHashCode3 + (interfaceC0288d != null ? interfaceC0288d.hashCode() : 0);
    }
}
