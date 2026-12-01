package p045s0;

import D0.c;
import D0.h;
import D0.j;
import D0.k;
import F1.C0068o;
import V.AbstractC0106m;
import V.G;
import V.H;
import V.K;
import V.q;
import p000a.a;
import p028k1.w;
import p055x0.l;
import p055x0.r;
import p059z0.b;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f4699a = a.w(14);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f4700b = a.w(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f4701c = q.f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f4702d;

    static {
        long j2 = q.f1770b;
        f4702d = j2 != 16 ? new c(j2) : j.f668a;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0113  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    public static final z a(z zVar, long j2, AbstractC0106m abstractC0106m, float f, long j3, l lVar, p055x0.j jVar, p055x0.k kVar, r rVar, String str, long j4, D0.a aVar, D0.l lVar2, b bVar, long j5, h hVar, H h2, X.c cVar) {
        D0.l lVar3;
        long j6;
        X.c cVar2;
        k cVar3;
        D0.a aVar2 = aVar;
        if (!a.B(j3) && !E0.l.a(j3, zVar.f4865b)) {
            lVar3 = lVar2;
            j6 = j5;
            cVar2 = cVar;
        } else if ((abstractC0106m != null || j2 == 16 || q.c(j2, zVar.f4864a.a())) && ((jVar == null || jVar.equals(zVar.f4867d)) && ((lVar == null || lVar.equals(zVar.f4866c)) && ((rVar == null || rVar == zVar.f) && (a.B(j4) || E0.l.a(j4, zVar.f4870h)))))) {
            if ((hVar == null || hVar.equals(zVar.f4875m)) && i.a(abstractC0106m, zVar.f4864a.b()) && ((abstractC0106m == null || f == zVar.f4864a.c()) && ((kVar == null || kVar.equals(zVar.f4868e)) && ((str == null || str.equals(zVar.f4869g)) && (aVar2 == null || aVar2.equals(zVar.f4871i)))))) {
                lVar3 = lVar2;
                if ((lVar3 == null || lVar3.equals(zVar.f4872j)) && (bVar == null || bVar.equals(zVar.f4873k))) {
                    j6 = j5;
                    if ((j6 == 16 || q.c(j6, zVar.f4874l)) && (h2 == null || h2.equals(zVar.f4876n))) {
                        cVar2 = cVar;
                        if (cVar2 == null || cVar2.equals(zVar.f4877o)) {
                            return zVar;
                        }
                    }
                }
                cVar2 = cVar;
            } else {
                lVar3 = lVar2;
            }
            j6 = j5;
            cVar2 = cVar;
        } else {
            lVar3 = lVar2;
            j6 = j5;
            cVar2 = cVar;
        }
        j jVar2 = j.f668a;
        if (abstractC0106m != null) {
            if (abstractC0106m instanceof K) {
                long jK = w.K(f, ((K) abstractC0106m).f1742b);
                if (jK != 16) {
                    cVar3 = new c(jK);
                } else {
                    cVar3 = jVar2;
                }
            } else {
                if (!(abstractC0106m instanceof G)) {
                    throw new C0068o();
                }
                cVar3 = new D0.b((G) abstractC0106m, f);
            }
        } else if (j2 != 16) {
            cVar3 = new c(j2);
        } else {
            cVar3 = jVar2;
        }
        k kVar2 = zVar.f4864a;
        kVar2.getClass();
        boolean z2 = cVar3 instanceof D0.b;
        if (z2 && (kVar2 instanceof D0.b)) {
            D0.b bVar2 = (D0.b) cVar3;
            float fC = ((D0.b) cVar3).f653b;
            if (Float.isNaN(fC)) {
                fC = kVar2.c();
            }
            cVar3 = new D0.b(bVar2.f652a, fC);
        } else if ((!z2 || (kVar2 instanceof D0.b)) && ((!z2 && (kVar2 instanceof D0.b)) || cVar3.equals(jVar2))) {
            cVar3 = kVar2;
        }
        r rVar2 = rVar == null ? zVar.f : rVar;
        long j7 = !a.B(j3) ? j3 : zVar.f4865b;
        l lVar4 = lVar == null ? zVar.f4866c : lVar;
        p055x0.j jVar3 = jVar == null ? zVar.f4867d : jVar;
        p055x0.k kVar3 = kVar == null ? zVar.f4868e : kVar;
        String str2 = str == null ? zVar.f4869g : str;
        long j8 = !a.B(j4) ? j4 : zVar.f4870h;
        if (aVar2 == null) {
            aVar2 = zVar.f4871i;
        }
        if (lVar3 == null) {
            lVar3 = zVar.f4872j;
        }
        b bVar3 = bVar == null ? zVar.f4873k : bVar;
        if (j6 == 16) {
            j6 = zVar.f4874l;
        }
        long j9 = j6;
        h hVar2 = hVar == null ? zVar.f4875m : hVar;
        H h3 = h2 == null ? zVar.f4876n : h2;
        if (cVar2 == null) {
            cVar2 = zVar.f4877o;
        }
        return new z(cVar3, j7, lVar4, jVar3, kVar3, rVar2, str2, j8, aVar2, lVar3, bVar3, j9, hVar2, h3, cVar2);
    }
}
