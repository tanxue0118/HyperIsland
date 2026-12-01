package p045s0;

import C.AbstractC0026n;
import D0.a;
import D0.e;
import D0.g;
import D0.h;
import D0.k;
import D0.m;
import D0.n;
import V.H;
import V.q;
import X.c;
import p055x0.j;
import p055x0.l;
import p055x0.r;
import p059z0.b;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final F f4724d = new F(0, 0, null, 0, 0, 0, 16777215);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f4725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f4726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f4727c;

    public F(z zVar, r rVar, u uVar) {
        this.f4725a = zVar;
        this.f4726b = rVar;
        this.f4727c = uVar;
    }

    public static F a(F f, long j2, l lVar, r rVar, long j3, long j4, u uVar, e eVar, int i2) {
        k cVar;
        long jA = f.f4725a.f4864a.a();
        long j5 = (i2 & 2) != 0 ? f.f4725a.f4865b : j2;
        l lVar2 = (i2 & 4) != 0 ? f.f4725a.f4866c : lVar;
        z zVar = f.f4725a;
        j jVar = zVar.f4867d;
        p055x0.k kVar = zVar.f4868e;
        r rVar2 = (i2 & 32) != 0 ? zVar.f : rVar;
        String str = zVar.f4869g;
        long j6 = (i2 & 128) != 0 ? zVar.f4870h : j3;
        a aVar = zVar.f4871i;
        D0.l lVar3 = zVar.f4872j;
        b bVar = zVar.f4873k;
        long j7 = j6;
        long j8 = zVar.f4874l;
        h hVar = zVar.f4875m;
        H h2 = zVar.f4876n;
        c cVar2 = zVar.f4877o;
        r rVar3 = f.f4726b;
        int i3 = rVar3.f4788a;
        int i4 = rVar3.f4789b;
        long j9 = (i2 & 131072) != 0 ? rVar3.f4790c : j4;
        m mVar = rVar3.f4791d;
        u uVar2 = (524288 & i2) != 0 ? f.f4727c : uVar;
        e eVar2 = (i2 & 1048576) != 0 ? rVar3.f : eVar;
        int i5 = rVar3.f4793g;
        int i6 = rVar3.f4794h;
        n nVar = rVar3.f4795i;
        if (q.c(jA, zVar.f4864a.a())) {
            cVar = zVar.f4864a;
        } else {
            cVar = jA != 16 ? new D0.c(jA) : D0.j.f668a;
        }
        return new F(new z(cVar, j5, lVar2, jVar, kVar, rVar2, str, j7, aVar, lVar3, bVar, j8, hVar, h2, cVar2), new r(i3, i4, j9, mVar, uVar2 != null ? uVar2.f4798a : null, eVar2, i5, i6, nVar), uVar2);
    }

    public static F d(F f, long j2, long j3, l lVar, j jVar, r rVar, long j4, h hVar, int i2, long j5, int i3) {
        long j6 = (i3 & 2) != 0 ? E0.l.f736c : j3;
        l lVar2 = (i3 & 4) != 0 ? null : lVar;
        j jVar2 = (i3 & 8) != 0 ? null : jVar;
        r rVar2 = (i3 & 32) != 0 ? null : rVar;
        long j7 = (i3 & 128) != 0 ? E0.l.f736c : j4;
        long j8 = q.f1774g;
        h hVar2 = (i3 & 4096) != 0 ? null : hVar;
        int i4 = (32768 & i3) != 0 ? Integer.MIN_VALUE : i2;
        long j9 = (i3 & 131072) != 0 ? E0.l.f736c : j5;
        z zVarA = A.a(f.f4725a, j2, null, Float.NaN, j6, lVar2, jVar2, null, rVar2, null, j7, null, null, null, j8, hVar2, null, null);
        r rVarA = s.a(f.f4726b, i4, Integer.MIN_VALUE, j9, null, null, null, 0, Integer.MIN_VALUE, null);
        return (f.f4725a == zVarA && f.f4726b == rVarA) ? f : new F(zVarA, rVarA);
    }

    public final long b() {
        return this.f4725a.f4864a.a();
    }

    public final F c(F f) {
        return (f == null || f.equals(f4724d)) ? this : new F(this.f4725a.c(f.f4725a), this.f4726b.a(f.f4726b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f = (F) obj;
        return i.a(this.f4725a, f.f4725a) && i.a(this.f4726b, f.f4726b) && i.a(this.f4727c, f.f4727c);
    }

    public final int hashCode() {
        int iHashCode = (this.f4726b.hashCode() + (this.f4725a.hashCode() * 31)) * 31;
        u uVar = this.f4727c;
        return iHashCode + (uVar != null ? uVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append((Object) q.i(b()));
        sb.append(", brush=");
        z zVar = this.f4725a;
        sb.append(zVar.f4864a.b());
        sb.append(", alpha=");
        sb.append(zVar.f4864a.c());
        sb.append(", fontSize=");
        sb.append((Object) E0.l.d(zVar.f4865b));
        sb.append(", fontWeight=");
        sb.append(zVar.f4866c);
        sb.append(", fontStyle=");
        sb.append(zVar.f4867d);
        sb.append(", fontSynthesis=");
        sb.append(zVar.f4868e);
        sb.append(", fontFamily=");
        sb.append(zVar.f);
        sb.append(", fontFeatureSettings=");
        sb.append(zVar.f4869g);
        sb.append(", letterSpacing=");
        sb.append((Object) E0.l.d(zVar.f4870h));
        sb.append(", baselineShift=");
        sb.append(zVar.f4871i);
        sb.append(", textGeometricTransform=");
        sb.append(zVar.f4872j);
        sb.append(", localeList=");
        sb.append(zVar.f4873k);
        sb.append(", background=");
        AbstractC0026n.l(zVar.f4874l, sb, ", textDecoration=");
        sb.append(zVar.f4875m);
        sb.append(", shadow=");
        sb.append(zVar.f4876n);
        sb.append(", drawStyle=");
        sb.append(zVar.f4877o);
        sb.append(", textAlign=");
        r rVar = this.f4726b;
        sb.append((Object) g.b(rVar.f4788a));
        sb.append(", textDirection=");
        sb.append((Object) D0.i.b(rVar.f4789b));
        sb.append(", lineHeight=");
        sb.append((Object) E0.l.d(rVar.f4790c));
        sb.append(", textIndent=");
        sb.append(rVar.f4791d);
        sb.append(", platformStyle=");
        sb.append(this.f4727c);
        sb.append(", lineHeightStyle=");
        sb.append(rVar.f);
        sb.append(", lineBreak=");
        sb.append((Object) p004b0.c.T(rVar.f4793g));
        sb.append(", hyphens=");
        sb.append((Object) p004b0.c.S(rVar.f4794h));
        sb.append(", textMotion=");
        sb.append(rVar.f4795i);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public F(z zVar, r rVar) {
        zVar.getClass();
        t tVar = rVar.f4792e;
        this(zVar, rVar, tVar == null ? null : new u(tVar));
    }

    public F(long j2, long j3, l lVar, long j4, int i2, long j5, int i3) {
        this(new z((i3 & 1) != 0 ? q.f1774g : j2, (i3 & 2) != 0 ? E0.l.f736c : j3, (i3 & 4) != 0 ? null : lVar, (j) null, (p055x0.k) null, (r) null, (String) null, (i3 & 128) != 0 ? E0.l.f736c : j4, (a) null, (D0.l) null, (b) null, q.f1774g, (h) null, (H) null, (c) null), new r((32768 & i3) != 0 ? Integer.MIN_VALUE : i2, Integer.MIN_VALUE, (i3 & 131072) != 0 ? E0.l.f736c : j5, null, null, null, 0, Integer.MIN_VALUE, null), null);
    }
}
