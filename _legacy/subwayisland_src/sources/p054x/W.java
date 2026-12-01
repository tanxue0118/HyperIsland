package p054x;

import A0.i;
import C.C0005c0;
import C.C0006d;
import C.C0029o0;
import D0.h;
import E0.l;
import T.o;
import U.c;
import U.d;
import V.H;
import V.q;
import Z.a;
import Z.b;
import android.content.ClipData;
import android.os.Parcel;
import android.text.Annotation;
import android.text.SpannableString;
import android.util.Base64;
import android.view.ActionMode;
import java.util.ArrayList;
import java.util.List;
import p023j.m;
import p023j.u;
import p023j.v;
import p025j1.f;
import p027k0.C0205h;
import p027k0.F0;
import p027k0.G0;
import p027k0.InterfaceC0206h0;
import p027k0.Y;
import p045s0.C;
import p045s0.C0322b;
import p045s0.C0323c;
import p045s0.C0324d;
import p045s0.C0325e;
import p045s0.z;
import p050v.e;
import p055x0.k;
import w1.j;
import w1.p;

/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f5234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0029o0 f5235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0029o0 f5236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f5237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f5238e;
    public InterfaceC0206h0 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public F0 f5239g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o f5240h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0029o0 f5241i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f5242j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p018h0.j f5243k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0029o0 f5244l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0029o0 f5245m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0029o0 f5246n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0029o0 f5247o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0029o0 f5248p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C0029o0 f5249q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public K f5250r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f5251s;

    public W(d0 d0Var) {
        this.f5234a = d0Var;
        C0005c0 c0005c0 = C0005c0.f448i;
        this.f5235b = C0006d.E(null, c0005c0);
        this.f5236c = C0006d.E(Boolean.TRUE, c0005c0);
        this.f5237d = new C0352y(this, 8);
        this.f5240h = new o();
        this.f5241i = C0006d.E(Boolean.FALSE, c0005c0);
        this.f5244l = C0006d.E(new c(0L), c0005c0);
        this.f5245m = C0006d.E(new c(0L), c0005c0);
        this.f5246n = C0006d.E(null, c0005c0);
        this.f5247o = C0006d.E(null, c0005c0);
        this.f5248p = C0006d.E(null, c0005c0);
        this.f5249q = C0006d.E(null, c0005c0);
        d0Var.f5281e = new C0352y(this, 1);
        d0Var.f = new A0.c(this);
        d0Var.f5282g = new Q(this);
        d0Var.f5283h = new C0350w(this, 2);
        d0Var.f5284i = new C0352y(this, 2);
        d0Var.f5285j = new C0352y(this, 3);
    }

    public static final long a(W w2, p018h0.j jVar, long j2) {
        p018h0.j jVar2 = w2.f5243k;
        if (jVar2 == null || !jVar2.F()) {
            return 9205357640488583168L;
        }
        return w2.j().h(jVar, j2);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ba  */
    public final void b() {
        C0325e c0325e;
        InterfaceC0206h0 interfaceC0206h0;
        byte b2;
        if (e() != null) {
            d0 d0Var = this.f5234a;
            if (d0Var.a().f3004e == 0) {
                c0325e = null;
            } else {
                C0323c c0323c = new C0323c();
                ArrayList arrayListC = d0Var.c(j());
                int size = arrayListC.size();
                for (int i2 = 0; i2 < size; i2++) {
                    C0341m c0341m = (C0341m) arrayListC.get(i2);
                    C0344p c0344p = (C0344p) d0Var.a().e(c0341m.f5317a);
                    if (c0344p != null) {
                        C0325e c0325eD = c0341m.d();
                        boolean z2 = c0344p.f5332c;
                        C0343o c0343o = c0344p.f5330a;
                        C0343o c0343o2 = c0344p.f5331b;
                        c0323c.a(z2 ? c0325eD.subSequence(c0343o2.f5328b, c0343o.f5328b) : c0325eD.subSequence(c0343o.f5328b, c0343o2.f5328b));
                    }
                }
                StringBuilder sb = c0323c.f4739a;
                String string = sb.toString();
                ArrayList arrayList = c0323c.f4740b;
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size2 = arrayList.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    arrayList2.add(((C0322b) arrayList.get(i3)).a(sb.length()));
                }
                if (arrayList2.isEmpty()) {
                    arrayList2 = null;
                }
                ArrayList arrayList3 = c0323c.f4741c;
                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                int size3 = arrayList3.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    arrayList4.add(((C0322b) arrayList3.get(i4)).a(sb.length()));
                }
                if (arrayList4.isEmpty()) {
                    arrayList4 = null;
                }
                ArrayList arrayList5 = c0323c.f4742d;
                ArrayList arrayList6 = new ArrayList(arrayList5.size());
                int size4 = arrayList5.size();
                for (int i5 = 0; i5 < size4; i5++) {
                    arrayList6.add(((C0322b) arrayList5.get(i5)).a(sb.length()));
                }
                if (arrayList6.isEmpty()) {
                    arrayList6 = null;
                }
                c0325e = new C0325e(string, arrayList2, arrayList4, arrayList6);
            }
        } else {
            c0325e = null;
        }
        if (c0325e != null) {
            C0325e c0325e2 = c0325e.f4747a.length() > 0 ? c0325e : null;
            if (c0325e2 == null || (interfaceC0206h0 = this.f) == null) {
                return;
            }
            C0205h c0205h = (C0205h) interfaceC0206h0;
            boolean zIsEmpty = c0325e2.a().isEmpty();
            CharSequence charSequence = c0325e2.f4747a;
            if (!zIsEmpty) {
                SpannableString spannableString = new SpannableString(charSequence);
                i iVar = new i(18, false);
                iVar.f33e = Parcel.obtain();
                List listA = c0325e2.a();
                int size5 = listA.size();
                for (int i6 = 0; i6 < size5; i6++) {
                    C0324d c0324d = (C0324d) listA.get(i6);
                    z zVar = (z) c0324d.f4743a;
                    ((Parcel) iVar.f33e).recycle();
                    iVar.f33e = Parcel.obtain();
                    long jA = zVar.f4864a.a();
                    long j2 = q.f1774g;
                    if (!q.c(jA, j2)) {
                        iVar.q((byte) 1);
                        ((Parcel) iVar.f33e).writeLong(zVar.f4864a.a());
                    }
                    long j3 = l.f736c;
                    long j4 = zVar.f4865b;
                    if (!l.a(j4, j3)) {
                        iVar.q((byte) 2);
                        iVar.s(j4);
                    }
                    p055x0.l lVar = zVar.f4866c;
                    if (lVar != null) {
                        iVar.q((byte) 3);
                        ((Parcel) iVar.f33e).writeInt(lVar.f5373d);
                    }
                    p055x0.j jVar = zVar.f4867d;
                    if (jVar != null) {
                        iVar.q((byte) 4);
                        int i7 = jVar.f5367a;
                        iVar.q((!p055x0.j.a(i7, 0) && p055x0.j.a(i7, 1)) ? (byte) 1 : (byte) 0);
                    }
                    k kVar = zVar.f4868e;
                    if (kVar != null) {
                        iVar.q((byte) 5);
                        int i8 = kVar.f5368a;
                        if (k.a(i8, 0)) {
                            b2 = 0;
                        } else if (k.a(i8, 1)) {
                            b2 = 1;
                        } else if (k.a(i8, 2)) {
                            b2 = 2;
                        } else if (k.a(i8, 3)) {
                            b2 = 3;
                        } else {
                            b2 = 0;
                        }
                        iVar.q(b2);
                    }
                    String str = zVar.f4869g;
                    if (str != null) {
                        iVar.q((byte) 6);
                        ((Parcel) iVar.f33e).writeString(str);
                    }
                    long j5 = zVar.f4870h;
                    if (!l.a(j5, j3)) {
                        iVar.q((byte) 7);
                        iVar.s(j5);
                    }
                    D0.a aVar = zVar.f4871i;
                    if (aVar != null) {
                        iVar.q((byte) 8);
                        iVar.r(aVar.f651a);
                    }
                    D0.l lVar2 = zVar.f4872j;
                    if (lVar2 != null) {
                        iVar.q((byte) 9);
                        iVar.r(lVar2.f670a);
                        iVar.r(lVar2.f671b);
                    }
                    long j6 = zVar.f4874l;
                    if (!q.c(j6, j2)) {
                        iVar.q((byte) 10);
                        ((Parcel) iVar.f33e).writeLong(j6);
                    }
                    h hVar = zVar.f4875m;
                    if (hVar != null) {
                        iVar.q((byte) 11);
                        ((Parcel) iVar.f33e).writeInt(hVar.f666a);
                    }
                    H h2 = zVar.f4876n;
                    if (h2 != null) {
                        iVar.q((byte) 12);
                        ((Parcel) iVar.f33e).writeLong(h2.f1722a);
                        long j7 = h2.f1723b;
                        iVar.r(c.d(j7));
                        iVar.r(c.e(j7));
                        iVar.r(h2.f1724c);
                    }
                    spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(((Parcel) iVar.f33e).marshall(), 0)), c0324d.f4744b, c0324d.f4745c, 33);
                }
                charSequence = spannableString;
            }
            c0205h.f3522a.setPrimaryClip(ClipData.newPlainText("plain text", charSequence));
        }
    }

    public final e c() {
        return (e) this.f5248p.getValue();
    }

    public final boolean d() {
        return ((Boolean) this.f5241i.getValue()).booleanValue();
    }

    public final C0344p e() {
        return (C0344p) this.f5235b.getValue();
    }

    public final boolean f() {
        C0344p c0344p;
        p018h0.j jVarJ = j();
        d0 d0Var = this.f5234a;
        ArrayList arrayListC = d0Var.c(jVarJ);
        if (arrayListC.isEmpty()) {
            return true;
        }
        int size = arrayListC.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0341m c0341m = (C0341m) arrayListC.get(i2);
            C0325e c0325eD = c0341m.d();
            if (c0325eD.f4747a.length() != 0 && ((c0344p = (C0344p) d0Var.a().e(c0341m.f5317a)) == null || Math.abs(c0344p.f5330a.f5328b - c0344p.f5331b.f5328b) != c0325eD.f4747a.length())) {
                return false;
            }
        }
        return true;
    }

    public final boolean g() {
        return ((Boolean) this.f5236c.getValue()).booleanValue();
    }

    public final boolean h() {
        C0344p c0344pE = e();
        if (c0344pE == null) {
            return false;
        }
        C0343o c0343o = c0344pE.f5330a;
        C0343o c0343o2 = c0344pE.f5331b;
        if (w1.i.a(c0343o, c0343o2)) {
            return false;
        }
        if (c0343o.f5329c == c0343o2.f5329c) {
            return true;
        }
        p018h0.j jVarJ = j();
        d0 d0Var = this.f5234a;
        ArrayList arrayListC = d0Var.c(jVarJ);
        int size = arrayListC.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0344p c0344p = (C0344p) d0Var.a().e(((C0341m) arrayListC.get(i2)).f5317a);
            if (c0344p != null && c0344p.f5330a.f5328b != c0344p.f5331b.f5328b) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [v1.c, w1.j] */
    public final void i() {
        a aVar;
        v vVar = m.f2970a;
        w1.i.c(vVar, "null cannot be cast to non-null type androidx.collection.LongObjectMap<V of androidx.collection.LongObjectMapKt.emptyLongObjectMap>");
        this.f5234a.f5286k.setValue(vVar);
        this.f5251s = false;
        p();
        if (e() != null) {
            this.f5237d.j(null);
            if (!g() || (aVar = this.f5238e) == null) {
                return;
            }
            ((b) aVar).f1996a.performHapticFeedback(9);
        }
    }

    public final p018h0.j j() {
        p018h0.j jVar = this.f5243k;
        if (jVar == null) {
            throw new IllegalArgumentException("null coordinates");
        }
        if (jVar.F()) {
            return jVar;
        }
        throw new IllegalArgumentException("unattached coordinates");
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [v1.c, w1.j] */
    public final void k() {
        C0344p c0344p;
        p018h0.j jVarJ = j();
        d0 d0Var = this.f5234a;
        ArrayList arrayListC = d0Var.c(jVarJ);
        if (arrayListC.isEmpty()) {
            return;
        }
        v vVar = m.f2970a;
        v vVar2 = new v();
        int size = arrayListC.size();
        int i2 = 0;
        C0344p c0344p2 = null;
        C0344p c0344p3 = null;
        while (i2 < size) {
            C0341m c0341m = (C0341m) arrayListC.get(i2);
            C c2 = (C) c0341m.f5319c.d();
            long j2 = c0341m.f5317a;
            if (c2 == null) {
                c0344p = null;
            } else {
                int length = c2.f4712a.f4703a.f4747a.length();
                c0344p = new C0344p(new C0343o(c2.a(0), 0, j2), new C0343o(c2.a(Math.max(length - 1, 0)), length, j2), false);
            }
            if (c0344p != null) {
                if (c0344p2 == null) {
                    c0344p2 = c0344p;
                }
                int iC = vVar2.c(j2);
                Object[] objArr = vVar2.f3002c;
                Object obj = objArr[iC];
                vVar2.f3001b[iC] = j2;
                objArr[iC] = c0344p;
                c0344p3 = c0344p;
            }
            i2++;
            arrayListC = arrayListC;
        }
        if (vVar2.f3004e == 0) {
            return;
        }
        if (c0344p2 != c0344p3) {
            w1.i.b(c0344p2);
            w1.i.b(c0344p3);
            c0344p2 = new C0344p(c0344p2.f5330a, c0344p3.f5331b, false);
        }
        d0Var.f5286k.setValue(vVar2);
        this.f5237d.j(c0344p2);
        this.f5250r = null;
    }

    public final void l(boolean z2) {
        C0029o0 c0029o0 = this.f5236c;
        if (((Boolean) c0029o0.getValue()).booleanValue() != z2) {
            c0029o0.setValue(Boolean.valueOf(z2));
            p();
        }
    }

    public final void m(C0344p c0344p) {
        this.f5235b.setValue(c0344p);
        if (c0344p != null) {
            n();
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007a  */
    public final void n() {
        c cVar;
        C0343o c0343o;
        C0343o c0343o2;
        C0344p c0344pE = e();
        p018h0.j jVar = this.f5243k;
        d0 d0Var = this.f5234a;
        c cVar2 = null;
        C0341m c0341m = (c0344pE == null || (c0343o2 = c0344pE.f5330a) == null) ? null : (C0341m) d0Var.f5279c.e(c0343o2.f5329c);
        C0341m c0341m2 = (c0344pE == null || (c0343o = c0344pE.f5331b) == null) ? null : (C0341m) d0Var.f5279c.e(c0343o.f5329c);
        p018h0.j jVarC = c0341m != null ? c0341m.c() : null;
        p018h0.j jVarC2 = c0341m2 != null ? c0341m2.c() : null;
        C0029o0 c0029o0 = this.f5247o;
        C0029o0 c0029o1 = this.f5246n;
        if (c0344pE == null || jVar == null || !jVar.F() || (jVarC == null && jVarC2 == null)) {
            c0029o1.setValue(null);
            c0029o0.setValue(null);
            return;
        }
        d dVarU = Y.u(jVar);
        if (jVarC != null) {
            long jA = c0341m.a(c0344pE, true);
            if (p000a.a.C(jA)) {
                cVar = null;
            } else {
                long jH = jVar.h(jVarC, jA);
                cVar = new c(jH);
                if (c() != e.f4967d && !Y.p(dVarU, jH)) {
                    cVar = null;
                }
            }
        } else {
            cVar = null;
        }
        c0029o1.setValue(cVar);
        if (jVarC2 != null) {
            long jA2 = c0341m2.a(c0344pE, false);
            if (!p000a.a.C(jA2)) {
                long jH2 = jVar.h(jVarC2, jA2);
                c cVar3 = new c(jH2);
                if (c() == e.f4968e || Y.p(dVarU, jH2)) {
                    cVar2 = cVar3;
                }
            }
        }
        c0029o0.setValue(cVar2);
    }

    /* JADX WARN: Code duplicated, block: B:144:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:164:0x0339  */
    /* JADX WARN: Type inference failed for: r3v10, types: [v1.c, w1.j] */
    public final boolean o(long j2, long j3, boolean z2, C0345q c0345q) {
        ArrayList arrayList;
        K g0Var;
        int i2;
        C0344p c0344p;
        d0 d0Var;
        C0343o c0343oL;
        C0343o c0343o;
        C0343o c0343o2;
        boolean z3;
        C c2;
        int iN;
        int i3;
        int i4;
        int i5;
        int i6;
        ArrayList arrayList2;
        int i7;
        int i8;
        int i9;
        C0343o c0343o3;
        int i10;
        C0343o c0343o4;
        int i11;
        int i12 = 2;
        int i13 = 1;
        this.f5248p.setValue(z2 ? e.f4967d : e.f4968e);
        this.f5249q.setValue(new c(j2));
        p018h0.j jVarJ = j();
        d0 d0Var2 = this.f5234a;
        ArrayList arrayListC = d0Var2.c(jVarJ);
        int i14 = p023j.l.f2969a;
        u uVar = new u(6);
        int size = arrayListC.size();
        for (int i15 = 0; i15 < size; i15++) {
            uVar.d(((C0341m) arrayListC.get(i15)).f5317a, i15);
        }
        L l2 = l;
        ArrayList arrayList3 = arrayListC;
        L l3 = new L(j2, j3, jVarJ, z2, p000a.a.C(j3) ? null : e(), new p027k0.H(i12, uVar));
        int size2 = arrayList3.size();
        int i16 = 0;
        while (true) {
            arrayList = l2.f5206h;
            if (i16 >= size2) {
                break;
            }
            ArrayList arrayList4 = arrayList3;
            C0341m c0341m = (C0341m) arrayList4.get(i16);
            p018h0.j jVarC = c0341m.c();
            if (jVarC == null || (c2 = (C) c0341m.f5319c.d()) == null) {
                i11 = i13;
                size2 = size2;
                i16 = i16;
                d0Var2 = d0Var2;
            } else {
                long jH = l2.f5202c.h(jVarC, 0L);
                long jG = c.g(l2.f5200a, jH);
                long j4 = l2.f5201b;
                long jG2 = p000a.a.C(j4) ? 9205357640488583168L : c.g(j4, jH);
                long j5 = c2.f4714c;
                float f = (int) (j5 & 4294967295L);
                int i17 = c.d(jG) < 0.0f ? 1 : c.d(jG) > ((int) (j5 >> 32)) ? 3 : 2;
                int i18 = c.e(jG) < 0.0f ? 1 : c.e(jG) > f ? 3 : 2;
                boolean z4 = r12.f5203d;
                long j6 = c0341m.f5317a;
                C0344p c0344p2 = r12.f5204e;
                if (z4) {
                    iN = Y.n(i17, i18, r12, j6, c0344p2 != null ? c0344p2.f5331b : null);
                    i3 = iN;
                    i5 = i3;
                    i4 = i17;
                    i6 = i18;
                } else {
                    iN = Y.n(i17, i18, r12, j6, c0344p2 != null ? c0344p2.f5330a : null);
                    i3 = i17;
                    i4 = iN;
                    i5 = i18;
                    i6 = i4;
                }
                int iT = Y.t(i17, i18);
                if (iT == 2 || iT != iN) {
                    int length = c2.f4712a.f4703a.f4747a.length();
                    p027k0.H h2 = r12.f;
                    if (z4) {
                        int iR = Y.r(jG, c2);
                        if (c0344p2 == null || (c0343o4 = c0344p2.f5331b) == null) {
                            arrayList2 = arrayList;
                            i10 = iR;
                        } else {
                            arrayList2 = arrayList;
                            int iCompare = h2.compare(Long.valueOf(c0343o4.f5329c), Long.valueOf(j6));
                            i10 = iCompare < 0 ? 0 : iCompare > 0 ? length : c0343o4.f5328b;
                        }
                        i9 = iR;
                        i8 = i10;
                    } else {
                        arrayList2 = arrayList;
                        int iR2 = Y.r(jG, c2);
                        if (c0344p2 == null || (c0343o3 = c0344p2.f5330a) == null) {
                            i7 = iR2;
                        } else {
                            int iCompare2 = h2.compare(Long.valueOf(c0343o3.f5329c), Long.valueOf(j6));
                            i7 = iCompare2 < 0 ? 0 : iCompare2 > 0 ? length : c0343o3.f5328b;
                        }
                        i8 = iR2;
                        i9 = i7;
                    }
                    int iR3 = p000a.a.C(jG2) ? -1 : Y.r(jG2, c2);
                    int i19 = r12.f5209k + 2;
                    r12.f5209k = i19;
                    C0342n c0342n = new C0342n(j6, i19, i9, i8, iR3, c2);
                    r12.f5207i = r12.a(r12.f5207i, i4, i6);
                    r12.f5208j = r12.a(r12.f5208j, i3, i5);
                    r12.f5205g.d(j6, arrayList2.size());
                    arrayList2.add(c0342n);
                }
                i11 = 1;
            }
            i16++;
            size2 = size2;
            l2 = l2;
            arrayList3 = arrayList4;
            d0Var2 = d0Var2;
            i13 = i11;
        }
        int i20 = i13;
        d0 d0Var3 = d0Var2;
        L l4 = l2;
        int i21 = l4.f5209k + i20;
        int size3 = arrayList.size();
        if (size3 == 0) {
            throw new IllegalStateException("SelectionLayout must not be empty.");
        }
        if (size3 != i20) {
            int i22 = l4.f5207i;
            int i23 = i22 == -1 ? i21 : i22;
            int i24 = l4.f5208j;
            g0Var = new C0340l(l4.f5205g, arrayList, i23, i24 == -1 ? i21 : i24, l4.f5203d, l4.f5204e);
        } else {
            C0342n c0342n2 = (C0342n) p028k1.l.p0(arrayList);
            int i25 = l4.f5207i;
            int i26 = i25 == -1 ? i21 : i25;
            int i27 = l4.f5208j;
            g0Var = new g0(l4.f5203d, i26, i27 == -1 ? i21 : i27, l4.f5204e, c0342n2);
        }
        if (!g0Var.f(this.f5250r)) {
            return false;
        }
        switch (c0345q.f5333a) {
            case 0:
                i2 = 0;
                c0344p = new C0344p(g0Var.c().a(g0Var.c().f5324c), g0Var.k().a(g0Var.k().f5325d), g0Var.e() == 1);
                break;
            case 1:
                i2 = 0;
                c0344p = Y.g(g0Var, r.f5335c);
                break;
            case 2:
                i2 = 0;
                c0344p = Y.g(g0Var, r.f5334b);
                break;
            default:
                c0344p = g0Var.g();
                if (c0344p != null) {
                    boolean zA = g0Var.a();
                    C0343o c0343o5 = c0344p.f5331b;
                    C0343o c0343o6 = c0344p.f5330a;
                    if (zA) {
                        c0343oL = Y.l(g0Var, g0Var.c(), c0343o6);
                        c0343o = c0343oL;
                        c0343o2 = c0343o5;
                        c0343o5 = c0343o6;
                    } else {
                        c0343oL = Y.l(g0Var, g0Var.k(), c0343o5);
                        c0343o = c0343o6;
                        c0343o2 = c0343oL;
                    }
                    if (!w1.i.a(c0343oL, c0343o5)) {
                        C0344p c0344p3 = new C0344p(c0343o, c0343o2, g0Var.e() == 1 || (g0Var.e() == 3 && c0343o.f5328b > c0343o2.f5328b));
                        C0343o c0343o7 = c0344p3.f5331b;
                        C0343o c0343o8 = c0344p3.f5330a;
                        if (c0343o8.f5329c != c0343o7.f5329c) {
                            boolean z5 = c0344p3.f5332c;
                            if ((z5 ? c0343o8 : c0343o7).f5328b != 0) {
                                z3 = false;
                            } else if (g0Var.l().f.f4712a.f4703a.f4747a.length() != (z5 ? c0343o7 : c0343o8).f5328b) {
                                z3 = false;
                            } else {
                                p pVar = new p();
                                pVar.f5161d = true;
                                g0Var.m(new R.c(pVar, 2));
                                z3 = pVar.f5161d;
                            }
                        } else if (c0343o8.f5328b == c0343o7.f5328b) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            String str = g0Var.b().f.f4712a.f4703a.f4747a;
                            if (g0Var.j() > 1 || g0Var.g() == null) {
                                i2 = 0;
                                c0344p = c0344p3;
                            } else if (str.length() == 0) {
                                i2 = 0;
                                c0344p = c0344p3;
                            } else {
                                C0342n c0342nB = g0Var.b();
                                String str2 = c0342nB.f.f4712a.f4703a.f4747a;
                                int length2 = str2.length();
                                int i28 = c0342nB.f5324c;
                                if (i28 == 0) {
                                    i2 = 0;
                                    int iD = p050v.i.d(str2, 0);
                                    c0344p = g0Var.a() ? C0344p.a(c0344p3, Y.o(c0343o8, c0342nB, iD), null, true, 2) : C0344p.a(c0344p3, null, Y.o(c0343o7, c0342nB, iD), false, 1);
                                } else {
                                    i2 = 0;
                                    if (i28 == length2) {
                                        int iE = p050v.i.e(str2, length2);
                                        c0344p = g0Var.a() ? C0344p.a(c0344p3, Y.o(c0343o8, c0342nB, iE), null, false, 2) : C0344p.a(c0344p3, null, Y.o(c0343o7, c0342nB, iE), true, 1);
                                    } else {
                                        C0344p c0344pG = g0Var.g();
                                        boolean z6 = c0344pG != null && c0344pG.f5332c;
                                        int iE2 = g0Var.a() ^ z6 ? p050v.i.e(str2, i28) : p050v.i.d(str2, i28);
                                        c0344p = g0Var.a() ? C0344p.a(c0344p3, Y.o(c0343o8, c0342nB, iE2), null, z6, 2) : C0344p.a(c0344p3, null, Y.o(c0343o7, c0342nB, iE2), z6, 1);
                                    }
                                }
                            }
                        } else {
                            c0344p = c0344p3;
                        }
                    }
                } else {
                    c0344p = Y.g(g0Var, r.f5335c);
                }
                i2 = 0;
                break;
        }
        if (!w1.i.a(c0344p, e())) {
            if (g()) {
                d0Var = d0Var3;
                ArrayList arrayList5 = d0Var.f5278b;
                int size4 = arrayList5.size();
                while (i2 < size4) {
                    if (((C0341m) arrayList5.get(i2)).d().f4747a.length() > 0) {
                        a aVar = this.f5238e;
                        if (aVar != null) {
                            ((b) aVar).f1996a.performHapticFeedback(9);
                        }
                    } else {
                        i2++;
                    }
                }
            } else {
                d0Var = d0Var3;
            }
            d0Var.f5286k.setValue(g0Var.i(c0344p));
            this.f5237d.j(c0344p);
        }
        this.f5250r = g0Var;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001f  */
    public final void p() {
        F0 f1;
        p018h0.j jVar;
        List list;
        F0 f2;
        d dVar;
        d dVar2;
        d dVar3;
        p018h0.j jVarC;
        int[] iArr;
        C0341m c0341m;
        d dVar4;
        d dVarB;
        d dVar5;
        if (d() && (f1 = this.f5239g) != null) {
            int i2 = 1;
            if (!this.f5251s || !g()) {
                Y y2 = (Y) f1;
                if (y2.f3461d == 1) {
                    y2.f3461d = 2;
                    ActionMode actionMode = y2.f3459b;
                    if (actionMode != null) {
                        actionMode.finish();
                    }
                    y2.f3459b = null;
                    return;
                }
                return;
            }
            if (e() == null || (jVar = this.f5243k) == null || !jVar.F()) {
                f2 = f1;
                dVar5 = null;
            } else {
                p018h0.j jVarJ = j();
                d0 d0Var = this.f5234a;
                ArrayList arrayListC = d0Var.c(jVarJ);
                ArrayList arrayList = new ArrayList(arrayListC.size());
                int size = arrayListC.size();
                for (int i3 = 0; i3 < size; i3++) {
                    C0341m c0341m2 = (C0341m) arrayListC.get(i3);
                    C0344p c0344p = (C0344p) d0Var.a().e(c0341m2.f5317a);
                    f fVar = c0344p != null ? new f(c0341m2, c0344p) : null;
                    if (fVar != null) {
                        arrayList.add(fVar);
                    }
                }
                int size2 = arrayList.size();
                List listY = arrayList;
                listY = arrayList;
                if (size2 != 0 && size2 != 1) {
                    listY = p028k1.m.Y(p028k1.l.g0(arrayList), p028k1.l.l0(arrayList));
                }
                if (listY.isEmpty()) {
                    f2 = f1;
                } else {
                    boolean zIsEmpty = listY.isEmpty();
                    d dVar6 = Y.f5253a;
                    if (zIsEmpty) {
                        dVar = dVar6;
                        dVar2 = dVar;
                        f2 = f1;
                    } else {
                        int size3 = listY.size();
                        float fMax = Float.NEGATIVE_INFINITY;
                        int i4 = 0;
                        float fMin = Float.POSITIVE_INFINITY;
                        float fMin2 = Float.POSITIVE_INFINITY;
                        float fMax2 = Float.NEGATIVE_INFINITY;
                        while (i4 < size3) {
                            f fVar2 = (f) list.get(i4);
                            C0341m c0341m3 = (C0341m) fVar2.f3275d;
                            C0344p c0344p2 = (C0344p) fVar2.f3276e;
                            int i5 = c0344p2.f5330a.f5328b;
                            int i6 = c0344p2.f5331b.f5328b;
                            if (i5 == i6 || (jVarC = c0341m3.c()) == null) {
                                list = listY;
                                list = listY;
                                dVar3 = dVar6;
                                list = list;
                            } else {
                                int iMin = Math.min(i5, i6);
                                int iMax = Math.max(i5, i6) - i2;
                                if (iMin == iMax) {
                                    list = listY;
                                    iArr = new int[i2];
                                    iArr[0] = iMin;
                                } else {
                                    list = listY;
                                    iArr = new int[]{iMin, iMax};
                                }
                                int length = iArr.length;
                                float fMin3 = Float.POSITIVE_INFINITY;
                                int i7 = 0;
                                float fMax3 = Float.NEGATIVE_INFINITY;
                                float fMax4 = Float.NEGATIVE_INFINITY;
                                float fMin4 = Float.POSITIVE_INFINITY;
                                while (i7 < length) {
                                    int i8 = length;
                                    int i9 = iArr[i7];
                                    int[] iArr2 = iArr;
                                    C c2 = (C) c0341m3.f5319c.d();
                                    d dVar7 = d.f1682e;
                                    if (c2 == null) {
                                        dVar4 = dVar6;
                                        c0341m = c0341m3;
                                    } else {
                                        c0341m = c0341m3;
                                        int length2 = c2.f4712a.f4703a.f4747a.length();
                                        dVar4 = dVar6;
                                        if (length2 >= 1) {
                                            dVarB = c2.b(p004b0.c.s(i9, 0, length2 - 1));
                                        }
                                        fMin3 = Math.min(fMin3, dVarB.f1683a);
                                        fMin4 = Math.min(fMin4, dVarB.f1684b);
                                        fMax3 = Math.max(fMax3, dVarB.f1685c);
                                        fMax4 = Math.max(fMax4, dVarB.f1686d);
                                        i7++;
                                        length = i8;
                                        iArr = iArr2;
                                        c0341m3 = c0341m;
                                        dVar6 = dVar4;
                                    }
                                    dVarB = dVar7;
                                    fMin3 = Math.min(fMin3, dVarB.f1683a);
                                    fMin4 = Math.min(fMin4, dVarB.f1684b);
                                    fMax3 = Math.max(fMax3, dVarB.f1685c);
                                    fMax4 = Math.max(fMax4, dVarB.f1686d);
                                    i7++;
                                    length = i8;
                                    iArr = iArr2;
                                    c0341m3 = c0341m;
                                    dVar6 = dVar4;
                                }
                                dVar3 = dVar6;
                                long jB = p000a.a.b(fMin3, fMin4);
                                long jB2 = p000a.a.b(fMax3, fMax4);
                                long jH = jVar.h(jVarC, jB);
                                long jH2 = jVar.h(jVarC, jB2);
                                fMin = Math.min(fMin, c.d(jH));
                                fMin2 = Math.min(fMin2, c.e(jH));
                                fMax2 = Math.max(fMax2, c.d(jH2));
                                fMax = Math.max(fMax, c.e(jH2));
                            }
                            i4++;
                            size3 = size3;
                            list = list;
                            f1 = f1;
                            dVar6 = dVar3;
                            i2 = 1;
                        }
                        list = listY;
                        f2 = f1;
                        dVar = new d(fMin, fMin2, fMax2, fMax);
                        dVar2 = dVar6;
                    }
                    if (!dVar.equals(dVar2)) {
                        d dVarD = Y.u(jVar).d(dVar);
                        if (dVarD.c() >= 0.0f && dVarD.b() >= 0.0f) {
                            d dVarF = dVarD.f(jVar.n(0L));
                            dVar5 = new d(dVarF.f1683a, dVarF.f1684b, dVarF.f1685c, (J.f5198b * 4) + dVarF.f1686d);
                        }
                    }
                }
                dVar5 = null;
            }
            if (dVar5 == null) {
                return;
            }
            T.e eVar = h() ? new T.e(0, this, W.class, "toolbarCopy", "toolbarCopy()V", 0, 4) : null;
            T.e eVar2 = f() ? null : new T.e(0, this, W.class, "selectAll", "selectAll$foundation_release()V", 0, 5);
            Y y3 = (Y) f2;
            p031m0.b bVar = y3.f3460c;
            bVar.f = dVar5;
            bVar.f3869b = eVar;
            bVar.f3871d = null;
            bVar.f3870c = null;
            bVar.f3872e = eVar2;
            ActionMode actionMode2 = y3.f3459b;
            if (actionMode2 != null) {
                actionMode2.invalidate();
            } else {
                y3.f3461d = 1;
                y3.f3459b = G0.f3324a.b(y3.f3458a, new p031m0.a(bVar), 1);
            }
        }
    }
}
