package p054x;

import C.AbstractC0026n;
import F1.C0068o;
import H0.f;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import p023j.m;
import p023j.u;
import p023j.v;
import p030m.AbstractC0248g;
import v1.c;
import w1.i;

/* JADX INFO: renamed from: x.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0340l implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f5312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5316e;
    public final C0344p f;

    public C0340l(u uVar, ArrayList arrayList, int i2, int i3, boolean z2, C0344p c0344p) {
        this.f5312a = uVar;
        this.f5313b = arrayList;
        this.f5314c = i2;
        this.f5315d = i3;
        this.f5316e = z2;
        this.f = c0344p;
        if (arrayList.size() > 1) {
            return;
        }
        throw new IllegalStateException(("MultiSelectionLayout requires an infoList size greater than 1, was " + arrayList.size() + '.').toString());
    }

    public static void n(v vVar, C0344p c0344p, C0342n c0342n, int i2, int i3) {
        C0344p c0344p2;
        if (c0344p.f5332c) {
            c0344p2 = new C0344p(c0342n.a(i3), c0342n.a(i2), i3 > i2);
        } else {
            c0344p2 = new C0344p(c0342n.a(i2), c0342n.a(i3), i2 > i3);
        }
        if (i2 > i3) {
            throw new IllegalStateException(("minOffset should be less than or equal to maxOffset: " + c0344p2).toString());
        }
        long j2 = c0342n.f5322a;
        int iC = vVar.c(j2);
        Object[] objArr = vVar.f3002c;
        Object obj = objArr[iC];
        vVar.f3001b[iC] = j2;
        objArr[iC] = c0344p2;
    }

    @Override // p054x.K
    public final boolean a() {
        return this.f5316e;
    }

    @Override // p054x.K
    public final C0342n b() {
        return this.f5316e ? c() : k();
    }

    @Override // p054x.K
    public final C0342n c() {
        return (C0342n) this.f5313b.get(p(this.f5314c, true));
    }

    @Override // p054x.K
    public final int d() {
        return this.f5314c;
    }

    @Override // p054x.K
    public final int e() {
        int i2 = this.f5314c;
        int i3 = this.f5315d;
        if (i2 < i3) {
            return 2;
        }
        if (i2 > i3) {
            return 1;
        }
        return ((C0342n) this.f5313b.get(i2 / 2)).b();
    }

    @Override // p054x.K
    public final boolean f(K k2) {
        if (this.f != null && k2 != null && (k2 instanceof C0340l)) {
            C0340l c0340l = (C0340l) k2;
            if (this.f5316e == c0340l.f5316e && this.f5314c == c0340l.f5314c && this.f5315d == c0340l.f5315d) {
                ArrayList arrayList = this.f5313b;
                int size = arrayList.size();
                ArrayList arrayList2 = c0340l.f5313b;
                if (size == arrayList2.size()) {
                    int size2 = arrayList.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        C0342n c0342n = (C0342n) arrayList.get(i2);
                        C0342n c0342n2 = (C0342n) arrayList2.get(i2);
                        c0342n.getClass();
                        if (c0342n.f5322a == c0342n2.f5322a && c0342n.f5324c == c0342n2.f5324c && c0342n.f5325d == c0342n2.f5325d) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override // p054x.K
    public final C0344p g() {
        return this.f;
    }

    @Override // p054x.K
    public final int h() {
        return this.f5315d;
    }

    @Override // p054x.K
    public final v i(C0344p c0344p) {
        C0343o c0343o = c0344p.f5330a;
        long j2 = c0343o.f5329c;
        C0343o c0343o2 = c0344p.f5331b;
        long j3 = c0343o2.f5329c;
        boolean z2 = c0344p.f5332c;
        if (j2 != j3) {
            v vVar = m.f2970a;
            v vVar2 = new v();
            C0343o c0343o3 = c0344p.f5330a;
            n(vVar2, c0344p, l(), (z2 ? c0343o2 : c0343o3).f5328b, l().f.f4712a.f4703a.f4747a.length());
            m(new f(this, vVar2, c0344p, 7));
            if (z2) {
                c0343o2 = c0343o3;
            }
            n(vVar2, c0344p, e() == 1 ? c() : k(), 0, c0343o2.f5328b);
            return vVar2;
        }
        int i2 = c0343o.f5328b;
        int i3 = c0343o2.f5328b;
        if ((!z2 || i2 < i3) && (z2 || i2 > i3)) {
            throw new IllegalStateException(("unexpectedly miss-crossed selection: " + c0344p).toString());
        }
        v vVar3 = m.f2970a;
        v vVar4 = new v();
        int iC = vVar4.c(j2);
        vVar4.f3001b[iC] = j2;
        vVar4.f3002c[iC] = c0344p;
        return vVar4;
    }

    @Override // p054x.K
    public final int j() {
        return this.f5313b.size();
    }

    @Override // p054x.K
    public final C0342n k() {
        return (C0342n) this.f5313b.get(p(this.f5315d, false));
    }

    @Override // p054x.K
    public final C0342n l() {
        return e() == 1 ? k() : c();
    }

    @Override // p054x.K
    public final void m(c cVar) {
        int iO = o(l().f5322a);
        int iO2 = o((e() == 1 ? c() : k()).f5322a);
        int i2 = iO + 1;
        if (i2 >= iO2) {
            return;
        }
        while (i2 < iO2) {
            cVar.j(this.f5313b.get(i2));
            i2++;
        }
    }

    public final int o(long j2) {
        try {
            return this.f5312a.b(j2);
        } catch (NoSuchElementException e2) {
            throw new IllegalStateException("Invalid selectableId: " + j2, e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int p(int i2, boolean z2) {
        int iB = AbstractC0248g.b(e());
        boolean z3 = z2;
        if (iB == 0) {
            z3 = !z2 ? 1 : 0;
        } else if (iB != 1) {
            if (iB != 2) {
                throw new C0068o();
            }
        }
        return (i2 - (!z3)) / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MultiSelectionLayout(isStartHandle=");
        sb.append(this.f5316e);
        sb.append(", startPosition=");
        boolean z2 = true;
        float f = 2;
        sb.append((this.f5314c + 1) / f);
        sb.append(", endPosition=");
        sb.append((this.f5315d + 1) / f);
        sb.append(", crossed=");
        sb.append(AbstractC0026n.r(e()));
        sb.append(", infos=");
        StringBuilder sb2 = new StringBuilder("[\n\t");
        ArrayList arrayList = this.f5313b;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            C0342n c0342n = (C0342n) arrayList.get(i2);
            if (z2) {
                z2 = false;
            } else {
                sb2.append(",\n\t");
            }
            StringBuilder sb3 = new StringBuilder();
            i2++;
            sb3.append(i2);
            sb3.append(" -> ");
            sb3.append(c0342n);
            sb2.append(sb3.toString());
        }
        sb2.append("\n]");
        String string = sb2.toString();
        i.d(string, "StringBuilder().apply(builderAction).toString()");
        sb.append(string);
        sb.append(')');
        return sb.toString();
    }
}
