package p030m;

import p000a.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.c;

/* JADX INFO: renamed from: m.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0244c extends i implements c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0245d f3798h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f3799i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0244c(C0245d c0245d, Object obj, d dVar) {
        super(1, dVar);
        this.f3798h = c0245d;
        this.f3799i = obj;
    }

    @Override // v1.c
    public final Object j(Object obj) throws Throwable {
        C0244c c0244c = new C0244c(this.f3798h, this.f3799i, (d) obj);
        l lVar = l.f3281a;
        c0244c.k(lVar);
        return lVar;
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a.V(obj);
        C0245d c0245d = this.f3798h;
        C0252k c0252k = c0245d.f3802c;
        c0252k.f.d();
        c0252k.f3829g = Long.MIN_VALUE;
        c0245d.f3803d.setValue(Boolean.FALSE);
        Object objA = C0245d.a(c0245d, this.f3799i);
        c0245d.f3802c.f3828e.setValue(objA);
        c0245d.f3804e.setValue(objA);
        return l.f3281a;
    }
}
