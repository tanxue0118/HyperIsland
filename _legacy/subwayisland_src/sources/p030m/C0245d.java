package p030m;

import C.C0005c0;
import C.C0006d;
import C.C0029o0;
import F1.AbstractC0077y;
import I1.i;
import o1.a;
import p004b0.c;
import p025j1.l;
import p035n1.d;
import w1.j;

/* JADX INFO: renamed from: m.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0245d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f3800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0252k f3802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0029o0 f3803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0029o0 f3804e;
    public final B f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f3805g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p f3806h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p f3807i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p f3808j;

    public C0245d(Object obj, i iVar, Object obj2, int i2) {
        obj2 = (i2 & 4) != 0 ? null : obj2;
        this.f3800a = iVar;
        this.f3801b = obj2;
        C0252k c0252k = new C0252k(iVar, obj, null, 60);
        this.f3802c = c0252k;
        Boolean bool = Boolean.FALSE;
        C0005c0 c0005c0 = C0005c0.f448i;
        this.f3803d = C0006d.E(bool, c0005c0);
        this.f3804e = C0006d.E(obj, c0005c0);
        this.f = new B();
        new E(obj2);
        p pVar = c0252k.f;
        boolean z2 = pVar instanceof C0253l;
        p pVar2 = z2 ? AbstractC0246e.f3813e : pVar instanceof C0254m ? AbstractC0246e.f : pVar instanceof C0255n ? AbstractC0246e.f3814g : AbstractC0246e.f3815h;
        this.f3805g = pVar2;
        p pVar3 = z2 ? AbstractC0246e.f3809a : pVar instanceof C0254m ? AbstractC0246e.f3810b : pVar instanceof C0255n ? AbstractC0246e.f3811c : AbstractC0246e.f3812d;
        this.f3806h = pVar3;
        this.f3807i = pVar2;
        this.f3808j = pVar3;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [v1.c, w1.j] */
    /* JADX WARN: Type inference failed for: r8v3, types: [v1.c, w1.j] */
    public static final Object a(C0245d c0245d, Object obj) {
        p pVar = c0245d.f3805g;
        p pVar2 = c0245d.f3807i;
        boolean zA = w1.i.a(pVar2, pVar);
        p pVar3 = c0245d.f3808j;
        if (zA && w1.i.a(pVar3, c0245d.f3806h)) {
            return obj;
        }
        i iVar = c0245d.f3800a;
        p pVar4 = (p) ((j) iVar.f1145e).j(obj);
        int iB = pVar4.b();
        boolean z2 = false;
        for (int i2 = 0; i2 < iB; i2++) {
            if (pVar4.a(i2) < pVar2.a(i2) || pVar4.a(i2) > pVar3.a(i2)) {
                pVar4.e(c.r(pVar4.a(i2), pVar2.a(i2), pVar3.a(i2)), i2);
                z2 = true;
            }
        }
        return z2 ? ((j) iVar.f).j(pVar4) : obj;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [v1.c, w1.j] */
    /* JADX WARN: Type inference failed for: r1v3, types: [v1.c, w1.j] */
    public static Object b(C0245d c0245d, Object obj, InterfaceC0251j interfaceC0251j, d dVar) {
        Object objJ = ((j) c0245d.f3800a.f).j(c0245d.f3802c.f);
        Object objC = c0245d.c();
        i iVar = c0245d.f3800a;
        C0243b c0243b = new C0243b(c0245d, objJ, new J(interfaceC0251j, iVar, objC, obj, (p) ((j) iVar.f1145e).j(objJ)), c0245d.f3802c.f3829g, null, null);
        B b2 = c0245d.f;
        b2.getClass();
        return AbstractC0077y.c(new A(1, b2, c0243b, null), dVar);
    }

    public final Object c() {
        return this.f3802c.f3828e.getValue();
    }

    public final Object d(Object obj, d dVar) {
        C0244c c0244c = new C0244c(this, obj, null);
        B b2 = this.f;
        b2.getClass();
        Object objC = AbstractC0077y.c(new A(1, b2, c0244c, null), dVar);
        return objC == a.f4158d ? objC : l.f3281a;
    }
}
