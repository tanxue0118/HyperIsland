package C;

import F1.C0059f;
import java.util.ArrayList;
import p033n.AbstractC0274s;
import p033n.AbstractC0278w;

/* JADX INFO: renamed from: C.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0014h implements InterfaceC0007d0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0034r0 f461d;
    public Throwable f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f462e = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f463g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f464h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0008e f465i = new C0008e(0);

    public C0014h(C0034r0 c0034r0) {
        this.f461d = c0034r0;
    }

    public final void e(long j2) {
        Object objK;
        synchronized (this.f462e) {
            try {
                ArrayList arrayList = this.f463g;
                this.f463g = this.f464h;
                this.f464h = arrayList;
                this.f465i.set(0);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    C0010f c0010f = (C0010f) arrayList.get(i2);
                    c0010f.getClass();
                    try {
                        objK = c0010f.f457a.j(Long.valueOf(j2));
                    } catch (Throwable th) {
                        objK = p000a.a.k(th);
                    }
                    c0010f.f458b.e(objK);
                }
                arrayList.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p035n1.i
    public final p035n1.g k(p035n1.h hVar) {
        return AbstractC0274s.f(this, hVar);
    }

    @Override // p035n1.i
    public final p035n1.i o(p035n1.h hVar) {
        return AbstractC0274s.j(this, hVar);
    }

    @Override // C.InterfaceC0007d0
    public final Object p(v1.c cVar, p035n1.d dVar) {
        C0059f c0059f = new C0059f(1, AbstractC0278w.k(dVar));
        c0059f.r();
        C0010f c0010f = new C0010f(c0059f, cVar);
        synchronized (this.f462e) {
            Throwable th = this.f;
            if (th != null) {
                c0059f.e(p000a.a.k(th));
            } else {
                boolean zIsEmpty = this.f463g.isEmpty();
                this.f463g.add(c0010f);
                if (zIsEmpty) {
                    this.f465i.set(1);
                }
                c0059f.t(new C0012g(this, 0, c0010f));
                if (zIsEmpty) {
                    try {
                        this.f461d.d();
                    } catch (Throwable th2) {
                        synchronized (this.f462e) {
                            try {
                                if (this.f == null) {
                                    this.f = th2;
                                    ArrayList arrayList = this.f463g;
                                    int size = arrayList.size();
                                    for (int i2 = 0; i2 < size; i2++) {
                                        ((C0010f) arrayList.get(i2)).f458b.e(p000a.a.k(th2));
                                    }
                                    this.f463g.clear();
                                    this.f465i.set(0);
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                }
            }
        }
        return c0059f.p();
    }

    @Override // p035n1.i
    public final Object s(Object obj, v1.e eVar) {
        return eVar.g(obj, this);
    }

    @Override // p035n1.i
    public final p035n1.i t(p035n1.i iVar) {
        return AbstractC0274s.k(this, iVar);
    }
}
