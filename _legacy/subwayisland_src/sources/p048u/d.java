package p048u;

import E0.b;
import E0.j;
import U.e;
import U.f;
import V.A;
import V.B;
import V.C;
import V.I;
import p004b0.c;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class d implements I {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f4945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f4946e;
    public final a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f4947g;

    public d(a aVar, a aVar2, a aVar3, a aVar4) {
        this.f4945d = aVar;
        this.f4946e = aVar2;
        this.f = aVar3;
        this.f4947g = aVar4;
    }

    public static d a(d dVar, b bVar, b bVar2, b bVar3, int i2) {
        a aVar = bVar;
        if ((i2 & 1) != 0) {
            aVar = dVar.f4945d;
        }
        a aVar2 = dVar.f4946e;
        a aVar3 = bVar2;
        if ((i2 & 4) != 0) {
            aVar3 = dVar.f;
        }
        dVar.getClass();
        return new d(aVar, aVar2, aVar3, bVar3);
    }

    @Override // V.I
    public final C b(long j2, j jVar, b bVar) {
        float fA = this.f4945d.a(j2, bVar);
        float fA2 = this.f4946e.a(j2, bVar);
        float fA3 = this.f.a(j2, bVar);
        float fA4 = this.f4947g.a(j2, bVar);
        float fC = f.c(j2);
        float f = fA + fA4;
        if (f > fC) {
            float f2 = fC / f;
            fA *= f2;
            fA4 *= f2;
        }
        float f3 = fA2 + fA3;
        if (f3 > fC) {
            float f4 = fC / f3;
            fA2 *= f4;
            fA3 *= f4;
        }
        if (fA < 0.0f || fA2 < 0.0f || fA3 < 0.0f || fA4 < 0.0f) {
            throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + fA + ", topEnd = " + fA2 + ", bottomEnd = " + fA3 + ", bottomStart = " + fA4 + ")!").toString());
        }
        if (fA + fA2 + fA3 + fA4 == 0.0f) {
            return new A(c.e(0L, j2));
        }
        U.d dVarE = c.e(0L, j2);
        j jVar2 = j.f732d;
        float f5 = jVar == jVar2 ? fA : fA2;
        long jC = c.c(f5, f5);
        if (jVar == jVar2) {
            fA = fA2;
        }
        long jC2 = c.c(fA, fA);
        float f6 = jVar == jVar2 ? fA3 : fA4;
        long jC3 = c.c(f6, f6);
        if (jVar != jVar2) {
            fA4 = fA3;
        }
        return new B(new e(dVarE.f1683a, dVarE.f1684b, dVarE.f1685c, dVarE.f1686d, jC, jC2, jC3, c.c(fA4, fA4)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (!i.a(this.f4945d, dVar.f4945d)) {
            return false;
        }
        if (!i.a(this.f4946e, dVar.f4946e)) {
            return false;
        }
        if (i.a(this.f, dVar.f)) {
            return i.a(this.f4947g, dVar.f4947g);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4947g.hashCode() + ((this.f.hashCode() + ((this.f4946e.hashCode() + (this.f4945d.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.f4945d + ", topEnd = " + this.f4946e + ", bottomEnd = " + this.f + ", bottomStart = " + this.f4947g + ')';
    }
}
