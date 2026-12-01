package p045s0;

import C.AbstractC0026n;
import D0.a;
import D0.h;
import D0.k;
import E0.m;
import V.AbstractC0106m;
import V.H;
import V.q;
import X.c;
import p055x0.j;
import p055x0.l;
import p055x0.r;
import p059z0.b;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f4864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f4866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f4867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p055x0.k f4868e;
    public final r f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f4869g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f4870h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f4871i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final D0.l f4872j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f4873k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f4874l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final h f4875m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final H f4876n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final c f4877o;

    public z(long j2, long j3, l lVar, j jVar, p055x0.k kVar, r rVar, String str, long j4, a aVar, D0.l lVar2, b bVar, long j5, h hVar, H h2, c cVar) {
        this(j2 != 16 ? new D0.c(j2) : D0.j.f668a, j3, lVar, jVar, kVar, rVar, str, j4, aVar, lVar2, bVar, j5, hVar, h2, cVar);
    }

    public final boolean a(z zVar) {
        if (this == zVar) {
            return true;
        }
        return E0.l.a(this.f4865b, zVar.f4865b) && i.a(this.f4866c, zVar.f4866c) && i.a(this.f4867d, zVar.f4867d) && i.a(this.f4868e, zVar.f4868e) && i.a(this.f, zVar.f) && i.a(this.f4869g, zVar.f4869g) && E0.l.a(this.f4870h, zVar.f4870h) && i.a(this.f4871i, zVar.f4871i) && i.a(this.f4872j, zVar.f4872j) && i.a(this.f4873k, zVar.f4873k) && q.c(this.f4874l, zVar.f4874l) && i.a(null, null);
    }

    public final boolean b(z zVar) {
        return i.a(this.f4864a, zVar.f4864a) && i.a(this.f4875m, zVar.f4875m) && i.a(this.f4876n, zVar.f4876n) && i.a(this.f4877o, zVar.f4877o);
    }

    public final z c(z zVar) {
        if (zVar == null) {
            return this;
        }
        k kVar = zVar.f4864a;
        return A.a(this, kVar.a(), kVar.b(), kVar.c(), zVar.f4865b, zVar.f4866c, zVar.f4867d, zVar.f4868e, zVar.f, zVar.f4869g, zVar.f4870h, zVar.f4871i, zVar.f4872j, zVar.f4873k, zVar.f4874l, zVar.f4875m, zVar.f4876n, zVar.f4877o);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return a(zVar) && b(zVar);
    }

    public final int hashCode() {
        k kVar = this.f4864a;
        long jA = kVar.a();
        int i2 = q.f1775h;
        int iHashCode = Long.hashCode(jA) * 31;
        AbstractC0106m abstractC0106mB = kVar.b();
        int iHashCode2 = (Float.hashCode(kVar.c()) + ((iHashCode + (abstractC0106mB != null ? abstractC0106mB.hashCode() : 0)) * 31)) * 31;
        m[] mVarArr = E0.l.f735b;
        int iD = AbstractC0026n.d(this.f4865b, iHashCode2, 31);
        l lVar = this.f4866c;
        int i3 = (iD + (lVar != null ? lVar.f5373d : 0)) * 31;
        j jVar = this.f4867d;
        int iHashCode3 = (i3 + (jVar != null ? Integer.hashCode(jVar.f5367a) : 0)) * 31;
        p055x0.k kVar2 = this.f4868e;
        int iHashCode4 = (iHashCode3 + (kVar2 != null ? Integer.hashCode(kVar2.f5368a) : 0)) * 31;
        r rVar = this.f;
        int iHashCode5 = (iHashCode4 + (rVar != null ? rVar.hashCode() : 0)) * 31;
        String str = this.f4869g;
        int iD2 = AbstractC0026n.d(this.f4870h, (iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31);
        a aVar = this.f4871i;
        int iHashCode6 = (iD2 + (aVar != null ? Float.hashCode(aVar.f651a) : 0)) * 31;
        D0.l lVar2 = this.f4872j;
        int iHashCode7 = (iHashCode6 + (lVar2 != null ? lVar2.hashCode() : 0)) * 31;
        b bVar = this.f4873k;
        int iD3 = AbstractC0026n.d(this.f4874l, (iHashCode7 + (bVar != null ? bVar.f5701d.hashCode() : 0)) * 31, 31);
        h hVar = this.f4875m;
        int i4 = (iD3 + (hVar != null ? hVar.f666a : 0)) * 31;
        H h2 = this.f4876n;
        int iHashCode8 = (i4 + (h2 != null ? h2.hashCode() : 0)) * 961;
        c cVar = this.f4877o;
        return iHashCode8 + (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        k kVar = this.f4864a;
        sb.append((Object) q.i(kVar.a()));
        sb.append(", brush=");
        sb.append(kVar.b());
        sb.append(", alpha=");
        sb.append(kVar.c());
        sb.append(", fontSize=");
        sb.append((Object) E0.l.d(this.f4865b));
        sb.append(", fontWeight=");
        sb.append(this.f4866c);
        sb.append(", fontStyle=");
        sb.append(this.f4867d);
        sb.append(", fontSynthesis=");
        sb.append(this.f4868e);
        sb.append(", fontFamily=");
        sb.append(this.f);
        sb.append(", fontFeatureSettings=");
        sb.append(this.f4869g);
        sb.append(", letterSpacing=");
        sb.append((Object) E0.l.d(this.f4870h));
        sb.append(", baselineShift=");
        sb.append(this.f4871i);
        sb.append(", textGeometricTransform=");
        sb.append(this.f4872j);
        sb.append(", localeList=");
        sb.append(this.f4873k);
        sb.append(", background=");
        AbstractC0026n.l(this.f4874l, sb, ", textDecoration=");
        sb.append(this.f4875m);
        sb.append(", shadow=");
        sb.append(this.f4876n);
        sb.append(", platformStyle=null, drawStyle=");
        sb.append(this.f4877o);
        sb.append(')');
        return sb.toString();
    }

    public z(k kVar, long j2, l lVar, j jVar, p055x0.k kVar2, r rVar, String str, long j3, a aVar, D0.l lVar2, b bVar, long j4, h hVar, H h2, c cVar) {
        this.f4864a = kVar;
        this.f4865b = j2;
        this.f4866c = lVar;
        this.f4867d = jVar;
        this.f4868e = kVar2;
        this.f = rVar;
        this.f4869g = str;
        this.f4870h = j3;
        this.f4871i = aVar;
        this.f4872j = lVar2;
        this.f4873k = bVar;
        this.f4874l = j4;
        this.f4875m = hVar;
        this.f4876n = h2;
        this.f4877o = cVar;
    }

    public z(long j2, long j3, l lVar, j jVar, p055x0.k kVar, r rVar, String str, long j4, a aVar, D0.l lVar2, b bVar, long j5, h hVar, H h2, int i2) {
        this((i2 & 1) != 0 ? q.f1774g : j2, (i2 & 2) != 0 ? E0.l.f736c : j3, (i2 & 4) != 0 ? null : lVar, (i2 & 8) != 0 ? null : jVar, (i2 & 16) != 0 ? null : kVar, (i2 & 32) != 0 ? null : rVar, (i2 & 64) != 0 ? null : str, (i2 & 128) != 0 ? E0.l.f736c : j4, (i2 & 256) != 0 ? null : aVar, (i2 & 512) != 0 ? null : lVar2, (i2 & 1024) != 0 ? null : bVar, (i2 & 2048) != 0 ? q.f1774g : j5, (i2 & 4096) != 0 ? null : hVar, (i2 & 8192) != 0 ? null : h2, (c) null);
    }
}
