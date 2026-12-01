package C;

import F1.C0059f;
import android.view.Choreographer;
import p027k0.C0196c0;
import p033n.AbstractC0274s;
import p033n.AbstractC0278w;

/* JADX INFO: renamed from: C.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0033q0 implements InterfaceC0007d0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f493e;
    public final Object f;

    public C0033q0(Choreographer choreographer, C0196c0 c0196c0) {
        this.f492d = 1;
        this.f493e = choreographer;
        this.f = c0196c0;
    }

    @Override // p035n1.i
    public final p035n1.g k(p035n1.h hVar) {
        switch (this.f492d) {
            case 0:
                break;
        }
        return AbstractC0274s.f(this, hVar);
    }

    @Override // p035n1.i
    public final p035n1.i o(p035n1.h hVar) {
        switch (this.f492d) {
            case 0:
                break;
        }
        return AbstractC0274s.j(this, hVar);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008c  */
    @Override // C.InterfaceC0007d0
    public final Object p(v1.c cVar, p035n1.d dVar) throws Throwable {
        C0031p0 c0031p0;
        boolean z2;
        Object objP;
        switch (this.f492d) {
            case 0:
                if (dVar instanceof C0031p0) {
                    c0031p0 = (C0031p0) dVar;
                    int i2 = c0031p0.f489k;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c0031p0.f489k = i2 - Integer.MIN_VALUE;
                    } else {
                        c0031p0 = new C0031p0(this, dVar);
                    }
                } else {
                    c0031p0 = new C0031p0(this, dVar);
                }
                Object objP2 = c0031p0.f487i;
                o1.a aVar = o1.a.f4158d;
                int i3 = c0031p0.f489k;
                if (i3 != 0) {
                    if (i3 == 1) {
                        cVar = c0031p0.f486h;
                        this = c0031p0.f485g;
                        p000a.a.V(objP2);
                    } else {
                        if (i3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p000a.a.V(objP2);
                    }
                    return objP2;
                }
                p000a.a.V(objP2);
                Y y2 = (Y) this.f;
                c0031p0.f485g = this;
                c0031p0.f486h = cVar;
                c0031p0.f489k = 1;
                synchronized (y2.f431a) {
                    z2 = y2.f434d;
                }
                if (z2) {
                    objP = p025j1.l.f3281a;
                } else {
                    C0059f c0059f = new C0059f(1, AbstractC0278w.k(c0031p0));
                    c0059f.r();
                    synchronized (y2.f431a) {
                        y2.f432b.add(c0059f);
                    }
                    c0059f.t(new C0012g(y2, 1, c0059f));
                    objP = c0059f.p();
                    if (objP != aVar) {
                        objP = p025j1.l.f3281a;
                    }
                }
                if (objP == aVar) {
                    return aVar;
                }
                InterfaceC0007d0 interfaceC0007d0 = (InterfaceC0007d0) this.f493e;
                c0031p0.f485g = null;
                c0031p0.f486h = null;
                c0031p0.f489k = 2;
                objP2 = interfaceC0007d0.p(cVar, c0031p0);
                if (objP2 == aVar) {
                    return aVar;
                }
                return objP2;
            default:
                C0196c0 c0196c0 = (C0196c0) this.f;
                if (c0196c0 == null) {
                    p035n1.g gVarK = dVar.w().k(p035n1.e.f4095d);
                    c0196c0 = gVarK instanceof C0196c0 ? (C0196c0) gVarK : null;
                }
                C0059f c0059f2 = new C0059f(1, AbstractC0278w.k(dVar));
                c0059f2.r();
                H h2 = new H(c0059f2, this, cVar);
                if (c0196c0 == null || !w1.i.a(c0196c0.f, (Choreographer) this.f493e)) {
                    ((Choreographer) this.f493e).postFrameCallback(h2);
                    c0059f2.t(new C0012g(this, 12, h2));
                } else {
                    synchronized (c0196c0.f3494h) {
                        c0196c0.f3496j.add(h2);
                        if (!c0196c0.f3499m) {
                            c0196c0.f3499m = true;
                            c0196c0.f.postFrameCallback(c0196c0.f3500n);
                        }
                        break;
                    }
                    c0059f2.t(new C0012g(c0196c0, 11, h2));
                }
                return c0059f2.p();
        }
    }

    @Override // p035n1.i
    public final Object s(Object obj, v1.e eVar) {
        switch (this.f492d) {
            case 0:
                break;
        }
        return eVar.g(obj, this);
    }

    @Override // p035n1.i
    public final p035n1.i t(p035n1.i iVar) {
        switch (this.f492d) {
            case 0:
                break;
        }
        return AbstractC0274s.k(this, iVar);
    }

    public C0033q0(InterfaceC0007d0 interfaceC0007d0) {
        this.f492d = 0;
        this.f493e = interfaceC0007d0;
        this.f = new Y();
    }
}
