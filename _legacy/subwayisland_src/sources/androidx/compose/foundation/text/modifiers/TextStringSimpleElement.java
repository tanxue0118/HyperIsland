package androidx.compose.foundation.text.modifiers;

import A0.i;
import C.AbstractC0026n;
import O.n;
import p000a.a;
import p004b0.c;
import p024j0.O;
import p028k1.w;
import p045s0.F;
import p052w.e;
import p052w.q;
import p055x0.d;

/* JADX INFO: loaded from: classes.dex */
public final class TextStringSimpleElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F f2139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f2140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2142e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2143g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f2144h;

    public TextStringSimpleElement(String str, F f, d dVar, int i2, boolean z2, int i3, int i4, i iVar) {
        this.f2138a = str;
        this.f2139b = f;
        this.f2140c = dVar;
        this.f2141d = i2;
        this.f2142e = z2;
        this.f = i3;
        this.f2143g = i4;
        this.f2144h = iVar;
    }

    @Override // p024j0.O
    public final n e() {
        q qVar = new q();
        qVar.f5131q = this.f2138a;
        qVar.f5132r = this.f2139b;
        qVar.f5133s = this.f2140c;
        qVar.f5134t = this.f2141d;
        qVar.f5135u = this.f2142e;
        qVar.f5136v = this.f;
        qVar.f5137w = this.f2143g;
        qVar.f5138x = this.f2144h;
        return qVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextStringSimpleElement)) {
            return false;
        }
        TextStringSimpleElement textStringSimpleElement = (TextStringSimpleElement) obj;
        return w1.i.a(this.f2144h, textStringSimpleElement.f2144h) && w1.i.a(this.f2138a, textStringSimpleElement.f2138a) && w1.i.a(this.f2139b, textStringSimpleElement.f2139b) && w1.i.a(this.f2140c, textStringSimpleElement.f2140c) && a.n(this.f2141d, textStringSimpleElement.f2141d) && this.f2142e == textStringSimpleElement.f2142e && this.f == textStringSimpleElement.f && this.f2143g == textStringSimpleElement.f2143g;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    @Override // p024j0.O
    public final void f(n nVar) {
        boolean z2;
        boolean z3;
        boolean z4;
        q qVar = (q) nVar;
        i iVar = qVar.f5138x;
        i iVar2 = this.f2144h;
        boolean zA = w1.i.a(iVar2, iVar);
        qVar.f5138x = iVar2;
        boolean z5 = true;
        F f = this.f2139b;
        if (zA) {
            F f2 = qVar.f5132r;
            if (f == f2) {
                f.getClass();
            } else if (!f.f4725a.b(f2.f4725a)) {
                z2 = true;
            }
            z2 = false;
        } else {
            z2 = true;
        }
        String str = qVar.f5131q;
        String str2 = this.f2138a;
        if (w1.i.a(str, str2)) {
            z3 = false;
        } else {
            qVar.f5131q = str2;
            qVar.f5130B = null;
            z3 = true;
        }
        F f3 = qVar.f5132r;
        f3.getClass();
        if (f3 != f) {
            if (w1.i.a(f3.f4726b, f.f4726b) && f3.f4725a.a(f.f4725a)) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = true;
        }
        boolean z6 = !z4;
        qVar.f5132r = f;
        int i2 = qVar.f5137w;
        int i3 = this.f2143g;
        if (i2 != i3) {
            qVar.f5137w = i3;
            z6 = true;
        }
        int i4 = qVar.f5136v;
        int i5 = this.f;
        if (i4 != i5) {
            qVar.f5136v = i5;
            z6 = true;
        }
        boolean z7 = qVar.f5135u;
        boolean z8 = this.f2142e;
        if (z7 != z8) {
            qVar.f5135u = z8;
            z6 = true;
        }
        d dVar = qVar.f5133s;
        d dVar2 = this.f2140c;
        if (!w1.i.a(dVar, dVar2)) {
            qVar.f5133s = dVar2;
            z6 = true;
        }
        int i6 = qVar.f5134t;
        int i7 = this.f2141d;
        if (a.n(i6, i7)) {
            z5 = z6;
        } else {
            qVar.f5134t = i7;
        }
        if (z3 || z5) {
            e eVarV0 = qVar.v0();
            String str3 = qVar.f5131q;
            F f4 = qVar.f5132r;
            d dVar3 = qVar.f5133s;
            int i8 = qVar.f5134t;
            boolean z9 = qVar.f5135u;
            int i9 = qVar.f5136v;
            int i10 = qVar.f5137w;
            eVarV0.f5064a = str3;
            eVarV0.f5065b = f4;
            eVarV0.f5066c = dVar3;
            eVarV0.f5067d = i8;
            eVarV0.f5068e = z9;
            eVarV0.f = i9;
            eVarV0.f5069g = i10;
            eVarV0.f5072j = null;
            eVarV0.f5076n = null;
            eVarV0.f5077o = null;
            eVarV0.f5079q = -1;
            eVarV0.f5080r = -1;
            eVarV0.f5078p = c.y(0, 0, 0, 0);
            eVarV0.f5074l = w.b(0, 0);
            eVarV0.f5073k = false;
        }
        if (qVar.f1557p) {
            if (z3 || (z2 && qVar.f5129A != null)) {
                c.H(qVar);
            }
            if (z3 || z5) {
                a.y(qVar);
                a.x(qVar);
            }
            if (z2) {
                a.x(qVar);
            }
        }
    }

    public final int hashCode() {
        int iC = (((AbstractC0026n.c(AbstractC0026n.b(this.f2141d, (this.f2140c.hashCode() + ((this.f2139b.hashCode() + (this.f2138a.hashCode() * 31)) * 31)) * 31, 31), 31, this.f2142e) + this.f) * 31) + this.f2143g) * 31;
        i iVar = this.f2144h;
        return iC + (iVar != null ? iVar.hashCode() : 0);
    }
}
