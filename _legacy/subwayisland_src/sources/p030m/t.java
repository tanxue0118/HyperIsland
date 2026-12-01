package p030m;

import I1.i;
import P0.b;
import p004b0.c;
import p029l.d;
import p029l.e;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class t implements InterfaceC0247f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f3849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f3850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f3852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f3853e;
    public final p f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f3854g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f3855h;

    /* JADX WARN: Type inference failed for: r1v2, types: [v1.c, w1.j] */
    /* JADX WARN: Type inference failed for: r5v4, types: [v1.c, w1.j] */
    public t(A0.i iVar, i iVar2, Object obj, p pVar) {
        b bVar = new b(3, (A0.i) iVar.f33e);
        this.f3849a = bVar;
        this.f3850b = iVar2;
        this.f3851c = obj;
        p pVar2 = (p) ((j) iVar2.f1145e).j(obj);
        this.f3852d = pVar2;
        this.f3853e = AbstractC0246e.d(pVar);
        if (((p) bVar.f1569h) == null) {
            bVar.f1569h = pVar2.c();
        }
        p pVar3 = (p) bVar.f1569h;
        String str = "targetVector";
        if (pVar3 == null) {
            w1.i.i("targetVector");
            throw null;
        }
        int iB = pVar3.b();
        int i2 = 0;
        while (i2 < iB) {
            p pVar4 = (p) bVar.f1569h;
            if (pVar4 == null) {
                w1.i.i(str);
                throw null;
            }
            float fA = pVar2.a(i2);
            float fA2 = pVar.a(i2);
            d dVar = (d) ((A0.i) bVar.f1567e).f33e;
            double dB = dVar.b(fA2);
            double d2 = e.f3723a;
            float f = dVar.f3721a * dVar.f3722b;
            pVar4.e((Math.signum(fA2) * ((float) (Math.exp((d2 / (d2 - 1.0d)) * dB) * ((double) f)))) + fA, i2);
            i2++;
            pVar2 = pVar2;
            str = str;
        }
        String str2 = str;
        p pVar5 = (p) bVar.f1569h;
        if (pVar5 == null) {
            w1.i.i(str2);
            throw null;
        }
        this.f3854g = ((j) iVar2.f).j(pVar5);
        b bVar2 = this.f3849a;
        p pVar6 = this.f3852d;
        if (((p) bVar2.f1568g) == null) {
            bVar2.f1568g = pVar6.c();
        }
        p pVar7 = (p) bVar2.f1568g;
        if (pVar7 == null) {
            w1.i.i("velocityVector");
            throw null;
        }
        int iB2 = pVar7.b();
        long jMax = 0;
        for (int i3 = 0; i3 < iB2; i3++) {
            pVar6.getClass();
            jMax = Math.max(jMax, ((long) (Math.exp(((d) ((A0.i) bVar2.f1567e).f33e).b(pVar.a(i3)) / (((double) e.f3723a) - 1.0d)) * 1000.0d)) * 1000000);
        }
        this.f3855h = jMax;
        p pVarD = AbstractC0246e.d(this.f3849a.b(jMax, this.f3852d, pVar));
        this.f = pVarD;
        int iB3 = pVarD.b();
        for (int i4 = 0; i4 < iB3; i4++) {
            p pVar8 = this.f;
            float fA3 = pVar8.a(i4);
            this.f3849a.getClass();
            this.f3849a.getClass();
            pVar8.e(c.r(fA3, -0.0f, 0.0f), i4);
        }
    }

    @Override // p030m.InterfaceC0247f
    public final boolean c() {
        return false;
    }

    @Override // p030m.InterfaceC0247f
    public final Object d() {
        return this.f3854g;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [v1.c, w1.j] */
    @Override // p030m.InterfaceC0247f
    public final Object f(long j2) {
        if (e(j2)) {
            return this.f3854g;
        }
        ?? r2 = (j) this.f3850b.f;
        b bVar = this.f3849a;
        p pVar = (p) bVar.f;
        p pVar2 = this.f3852d;
        if (pVar == null) {
            bVar.f = pVar2.c();
        }
        p pVar3 = (p) bVar.f;
        String str = "valueVector";
        if (pVar3 == null) {
            w1.i.i("valueVector");
            throw null;
        }
        int iB = pVar3.b();
        int i2 = 0;
        while (i2 < iB) {
            p pVar4 = (p) bVar.f;
            if (pVar4 == null) {
                w1.i.i(str);
                throw null;
            }
            float fA = pVar2.a(i2);
            long j3 = j2 / 1000000;
            p029l.c cVarA = ((d) ((A0.i) bVar.f1567e).f33e).a(this.f3853e.a(i2));
            String str2 = str;
            long j4 = cVarA.f3720c;
            pVar4.e((Math.signum(cVarA.f3718a) * cVarA.f3719b * p029l.b.a(j4 > 0 ? j3 / j4 : 1.0f).f3715a) + fA, i2);
            i2++;
            str = str2;
        }
        String str3 = str;
        p pVar5 = (p) bVar.f;
        if (pVar5 != null) {
            return r2.j(pVar5);
        }
        w1.i.i(str3);
        throw null;
    }

    @Override // p030m.InterfaceC0247f
    public final p g(long j2) {
        if (e(j2)) {
            return this.f;
        }
        return this.f3849a.b(j2, this.f3852d, this.f3853e);
    }

    @Override // p030m.InterfaceC0247f
    public final long h() {
        return this.f3855h;
    }

    @Override // p030m.InterfaceC0247f
    public final i i() {
        return this.f3850b;
    }
}
