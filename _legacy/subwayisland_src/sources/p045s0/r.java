package p045s0;

import C.AbstractC0026n;
import D0.e;
import D0.g;
import D0.i;
import D0.m;
import D0.n;
import E0.l;
import p004b0.c;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f4791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f4792e;
    public final e f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4793g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4794h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n f4795i;

    public r(int i2, int i3, long j2, m mVar, t tVar, e eVar, int i4, int i5, n nVar) {
        this.f4788a = i2;
        this.f4789b = i3;
        this.f4790c = j2;
        this.f4791d = mVar;
        this.f4792e = tVar;
        this.f = eVar;
        this.f4793g = i4;
        this.f4794h = i5;
        this.f4795i = nVar;
        if (l.a(j2, l.f736c) || l.c(j2) >= 0.0f) {
            return;
        }
        throw new IllegalStateException(("lineHeight can't be negative (" + l.c(j2) + ')').toString());
    }

    public final r a(r rVar) {
        if (rVar == null) {
            return this;
        }
        return s.a(this, rVar.f4788a, rVar.f4789b, rVar.f4790c, rVar.f4791d, rVar.f4792e, rVar.f, rVar.f4793g, rVar.f4794h, rVar.f4795i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return g.a(this.f4788a, rVar.f4788a) && i.a(this.f4789b, rVar.f4789b) && l.a(this.f4790c, rVar.f4790c) && w1.i.a(this.f4791d, rVar.f4791d) && w1.i.a(this.f4792e, rVar.f4792e) && w1.i.a(this.f, rVar.f) && this.f4793g == rVar.f4793g && c.z(this.f4794h, rVar.f4794h) && w1.i.a(this.f4795i, rVar.f4795i);
    }

    public final int hashCode() {
        int iB = AbstractC0026n.b(this.f4789b, Integer.hashCode(this.f4788a) * 31, 31);
        E0.m[] mVarArr = l.f735b;
        int iD = AbstractC0026n.d(this.f4790c, iB, 31);
        m mVar = this.f4791d;
        int iHashCode = (iD + (mVar != null ? mVar.hashCode() : 0)) * 31;
        t tVar = this.f4792e;
        int iHashCode2 = (iHashCode + (tVar != null ? tVar.hashCode() : 0)) * 31;
        e eVar = this.f;
        int iB2 = AbstractC0026n.b(this.f4794h, AbstractC0026n.b(this.f4793g, (iHashCode2 + (eVar != null ? eVar.hashCode() : 0)) * 31, 31), 31);
        n nVar = this.f4795i;
        return iB2 + (nVar != null ? nVar.hashCode() : 0);
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) g.b(this.f4788a)) + ", textDirection=" + ((Object) i.b(this.f4789b)) + ", lineHeight=" + ((Object) l.d(this.f4790c)) + ", textIndent=" + this.f4791d + ", platformStyle=" + this.f4792e + ", lineHeightStyle=" + this.f + ", lineBreak=" + ((Object) c.T(this.f4793g)) + ", hyphens=" + ((Object) c.S(this.f4794h)) + ", textMotion=" + this.f4795i + ')';
    }
}
