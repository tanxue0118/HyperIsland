package P0;

import V0.s;
import V0.t;
import android.graphics.Typeface;
import android.util.Base64;
import java.util.Iterator;
import java.util.List;
import p029l.d;
import p030m.O;
import p030m.p;
import p030m.q;
import p030m.w;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class b implements O {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f1567e;
    public Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f1568g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f1569h;

    public /* synthetic */ b(int i2, Object obj) {
        this.f1566d = i2;
        this.f1567e = obj;
    }

    @Override // p030m.O
    public long a(p pVar, p pVar2, p pVar3) {
        Iterator it = p004b0.c.V(0, pVar.b()).iterator();
        long jMax = 0;
        while (((B1.c) it).f) {
            int iA = ((B1.c) it).a();
            jMax = Math.max(jMax, ((q) this.f1567e).get(iA).e(pVar.a(iA), pVar2.a(iA), pVar3.a(iA)));
        }
        return jMax;
    }

    public p b(long j2, p pVar, p pVar2) {
        if (((p) this.f1568g) == null) {
            this.f1568g = pVar.c();
        }
        p pVar3 = (p) this.f1568g;
        if (pVar3 == null) {
            i.i("velocityVector");
            throw null;
        }
        int iB = pVar3.b();
        for (int i2 = 0; i2 < iB; i2++) {
            p pVar4 = (p) this.f1568g;
            if (pVar4 == null) {
                i.i("velocityVector");
                throw null;
            }
            pVar.getClass();
            long j3 = j2 / 1000000;
            p029l.c cVarA = ((d) ((A0.i) this.f1567e).f33e).a(pVar2.a(i2));
            long j4 = cVarA.f3720c;
            pVar4.e((((Math.signum(cVarA.f3718a) * p029l.b.a(j4 > 0 ? j3 / j4 : 1.0f).f3716b) * cVarA.f3719b) / j4) * 1000.0f, i2);
        }
        p pVar5 = (p) this.f1568g;
        if (pVar5 != null) {
            return pVar5;
        }
        i.i("velocityVector");
        throw null;
    }

    @Override // p030m.O
    public p e(p pVar, p pVar2, p pVar3) {
        if (((p) this.f1569h) == null) {
            this.f1569h = pVar3.c();
        }
        p pVar4 = (p) this.f1569h;
        if (pVar4 == null) {
            i.i("endVelocityVector");
            throw null;
        }
        int iB = pVar4.b();
        for (int i2 = 0; i2 < iB; i2++) {
            p pVar5 = (p) this.f1569h;
            if (pVar5 == null) {
                i.i("endVelocityVector");
                throw null;
            }
            pVar5.e(((q) this.f1567e).get(i2).d(pVar.a(i2), pVar2.a(i2), pVar3.a(i2)), i2);
        }
        p pVar6 = (p) this.f1569h;
        if (pVar6 != null) {
            return pVar6;
        }
        i.i("endVelocityVector");
        throw null;
    }

    @Override // p030m.O
    public p g(long j2, p pVar, p pVar2, p pVar3) {
        if (((p) this.f1568g) == null) {
            this.f1568g = pVar3.c();
        }
        p pVar4 = (p) this.f1568g;
        if (pVar4 == null) {
            i.i("velocityVector");
            throw null;
        }
        int iB = pVar4.b();
        for (int i2 = 0; i2 < iB; i2++) {
            p pVar5 = (p) this.f1568g;
            if (pVar5 == null) {
                i.i("velocityVector");
                throw null;
            }
            pVar5.e(((q) this.f1567e).get(i2).c(j2, pVar.a(i2), pVar2.a(i2), pVar3.a(i2)), i2);
        }
        p pVar6 = (p) this.f1568g;
        if (pVar6 != null) {
            return pVar6;
        }
        i.i("velocityVector");
        throw null;
    }

    @Override // p030m.O
    public p i(long j2, p pVar, p pVar2, p pVar3) {
        if (((p) this.f) == null) {
            this.f = pVar.c();
        }
        p pVar4 = (p) this.f;
        if (pVar4 == null) {
            i.i("valueVector");
            throw null;
        }
        int iB = pVar4.b();
        for (int i2 = 0; i2 < iB; i2++) {
            p pVar5 = (p) this.f;
            if (pVar5 == null) {
                i.i("valueVector");
                throw null;
            }
            pVar5.e(((q) this.f1567e).get(i2).b(j2, pVar.a(i2), pVar2.a(i2), pVar3.a(i2)), i2);
        }
        p pVar6 = (p) this.f;
        if (pVar6 != null) {
            return pVar6;
        }
        i.i("valueVector");
        throw null;
    }

    public String toString() {
        switch (this.f1566d) {
            case 0:
                StringBuilder sb = new StringBuilder();
                sb.append("FontRequest {mProviderAuthority: " + ((String) this.f1567e) + ", mProviderPackage: " + ((String) this.f) + ", mQuery: " + ((String) this.f1568g) + ", mCertificates:");
                int i2 = 0;
                while (true) {
                    List list = (List) this.f1569h;
                    if (i2 >= list.size()) {
                        sb.append("}mCertificatesArray: 0");
                        return sb.toString();
                    }
                    sb.append(" [");
                    List list2 = (List) list.get(i2);
                    for (int i3 = 0; i3 < list2.size(); i3++) {
                        sb.append(" \"");
                        sb.append(Base64.encodeToString((byte[]) list2.get(i3), 0));
                        sb.append("\"");
                    }
                    sb.append(" ]");
                    i2++;
                }
                break;
            default:
                return super.toString();
        }
    }

    public b(String str, String str2, String str3, List list) {
        this.f1566d = 0;
        str.getClass();
        this.f1567e = str;
        str2.getClass();
        this.f = str2;
        this.f1568g = str3;
        list.getClass();
        this.f1569h = list;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("-");
        sb.append(str2);
        sb.append("-");
        sb.append(str3);
    }

    public b(Typeface typeface, W0.b bVar) {
        int i2;
        int i3;
        this.f1566d = 1;
        this.f1569h = typeface;
        this.f1567e = bVar;
        this.f1568g = new s(1024);
        int iA = bVar.a(6);
        if (iA != 0) {
            int i4 = iA + bVar.f1922a;
            i2 = bVar.f1923b.getInt(bVar.f1923b.getInt(i4) + i4);
        } else {
            i2 = 0;
        }
        this.f = new char[i2 * 2];
        int iA2 = bVar.a(6);
        if (iA2 != 0) {
            int i5 = iA2 + bVar.f1922a;
            i3 = bVar.f1923b.getInt(bVar.f1923b.getInt(i5) + i5);
        } else {
            i3 = 0;
        }
        for (int i6 = 0; i6 < i3; i6++) {
            t tVar = new t(this, i6);
            W0.a aVarC = tVar.c();
            int iA3 = aVarC.a(4);
            Character.toChars(iA3 != 0 ? aVarC.f1923b.getInt(iA3 + aVarC.f1922a) : 0, (char[]) this.f, i6 * 2);
            if (tVar.b() > 0) {
                ((s) this.f1568g).a(tVar, 0, tVar.b() - 1);
            } else {
                throw new IllegalArgumentException("invalid metadata codepoint length");
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(w wVar) {
        this(2, new A0.i(22, wVar));
        this.f1566d = 2;
    }
}
