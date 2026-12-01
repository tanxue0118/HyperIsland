package p055x0;

import A0.n;
import C.C0012g;
import F1.AbstractC0077y;
import F1.m0;
import G1.d;
import I1.i;
import V0.p;
import p033n.AbstractC0274s;
import p035n1.j;
import p054x.U;

/* JADX INFO: loaded from: classes.dex */
public final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f5360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f5361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f5362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f5363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f5364e;

    public e(n nVar, a aVar) {
        i iVar = f.f5365a;
        i iVar2 = f.f5365a;
        j jVar = j.f4096d;
        i iVar3 = new i();
        d dVar = A0.j.f34a;
        h hVar = i.f5366a;
        hVar.getClass();
        AbstractC0077y.a(AbstractC0274s.k(hVar, dVar).t(jVar).t(new m0(null)));
        n nVar2 = new n(23, false);
        this.f5360a = nVar;
        this.f5361b = aVar;
        this.f5362c = iVar;
        this.f5363d = iVar3;
        this.f5364e = nVar2;
        new U(2, this);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final t a(s sVar) {
        t tVar;
        i iVar = this.f5362c;
        C0012g c0012g = new C0012g(this, 24, sVar);
        synchronized (((n) iVar.f1145e)) {
            tVar = (t) ((p) iVar.f).a(sVar);
            if (tVar == null) {
                try {
                    tVar = (t) c0012g.j(new C0012g(iVar, 25, sVar));
                    synchronized (((n) iVar.f1145e)) {
                        if (((p) iVar.f).a(sVar) == null && tVar.f5387e) {
                            ((p) iVar.f).b(sVar, tVar);
                        }
                    }
                } catch (Exception e2) {
                    throw new IllegalStateException("Could not load font", e2);
                }
            } else if (!tVar.f5387e) {
                tVar = (t) c0012g.j(new C0012g(iVar, 25, sVar));
                synchronized (((n) iVar.f1145e)) {
                    if (((p) iVar.f).a(sVar) == null) {
                        ((p) iVar.f).b(sVar, tVar);
                    }
                }
            }
        }
        return tVar;
    }

    public final t b(r rVar, l lVar, int i2, int i3) {
        q qVar = this.f5361b;
        qVar.getClass();
        l lVarA = qVar.a(lVar);
        this.f5360a.getClass();
        return a(new s(rVar, lVarA, i2, i3, null));
    }
}
