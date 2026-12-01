package androidx.compose.foundation;

import C.AbstractC0026n;
import O.n;
import android.view.View;
import p024j0.O;
import p033n.Z;
import p033n.a0;
import p033n.e0;
import p041q0.r;
import p054x.U;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class MagnifierElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U f2058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v1.c f2059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v1.c f2060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f2061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2062e;
    public final long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f2063g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f2064h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2065i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e0 f2066j;

    public MagnifierElement(U u2, v1.c cVar, v1.c cVar2, float f, boolean z2, long j2, float f2, float f3, boolean z3, e0 e0Var) {
        this.f2058a = u2;
        this.f2059b = cVar;
        this.f2060c = cVar2;
        this.f2061d = f;
        this.f2062e = z2;
        this.f = j2;
        this.f2063g = f2;
        this.f2064h = f3;
        this.f2065i = z3;
        this.f2066j = e0Var;
    }

    @Override // p024j0.O
    public final n e() {
        e0 e0Var = this.f2066j;
        return new Z(this.f2058a, this.f2059b, this.f2060c, this.f2061d, this.f2062e, this.f, this.f2063g, this.f2064h, this.f2065i, e0Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MagnifierElement)) {
            return false;
        }
        MagnifierElement magnifierElement = (MagnifierElement) obj;
        return this.f2058a == magnifierElement.f2058a && this.f2059b == magnifierElement.f2059b && this.f2061d == magnifierElement.f2061d && this.f2062e == magnifierElement.f2062e && this.f == magnifierElement.f && E0.e.a(this.f2063g, magnifierElement.f2063g) && E0.e.a(this.f2064h, magnifierElement.f2064h) && this.f2065i == magnifierElement.f2065i && this.f2060c == magnifierElement.f2060c && this.f2066j.equals(magnifierElement.f2066j);
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        Z z2 = (Z) nVar;
        float f = z2.f3936t;
        long j2 = z2.f3938v;
        float f2 = z2.f3939w;
        boolean z3 = z2.f3937u;
        float f3 = z2.f3940x;
        boolean z4 = z2.f3941y;
        e0 e0Var = z2.f3942z;
        View view = z2.f3925A;
        E0.b bVar = z2.f3926B;
        z2.f3933q = this.f2058a;
        z2.f3934r = this.f2059b;
        float f4 = this.f2061d;
        z2.f3936t = f4;
        boolean z5 = this.f2062e;
        z2.f3937u = z5;
        long j3 = this.f;
        z2.f3938v = j3;
        float f5 = this.f2063g;
        z2.f3939w = f5;
        float f6 = this.f2064h;
        z2.f3940x = f6;
        boolean z6 = this.f2065i;
        z2.f3941y = z6;
        z2.f3935s = this.f2060c;
        e0 e0Var2 = this.f2066j;
        z2.f3942z = e0Var2;
        View viewO = p004b0.c.O(z2);
        E0.b bVar2 = p000a.a.L(z2).f3266u;
        if (z2.f3927C != null) {
            r rVar = a0.f3946a;
            if ((!Float.isNaN(f4) || !Float.isNaN(f)) && f4 != f) {
                e0Var2.getClass();
            }
            if (j3 != j2 || !E0.e.a(f5, f2) || !E0.e.a(f6, f3) || z5 != z3 || z6 != z4 || !e0Var2.equals(e0Var) || !viewO.equals(view) || !i.a(bVar2, bVar)) {
                z2.w0();
            }
        }
        z2.x0();
    }

    public final int hashCode() {
        int iHashCode = this.f2058a.hashCode() * 31;
        v1.c cVar = this.f2059b;
        int iC = AbstractC0026n.c(AbstractC0026n.a(this.f2064h, AbstractC0026n.a(this.f2063g, AbstractC0026n.d(this.f, AbstractC0026n.c(AbstractC0026n.a(this.f2061d, (iHashCode + (cVar != null ? cVar.hashCode() : 0)) * 31, 31), 31, this.f2062e), 31), 31), 31), 31, this.f2065i);
        v1.c cVar2 = this.f2060c;
        return this.f2066j.hashCode() + ((iC + (cVar2 != null ? cVar2.hashCode() : 0)) * 31);
    }
}
