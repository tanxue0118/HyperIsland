package p056y;

import F1.InterfaceC0075w;
import o1.a;
import p025j1.l;
import p035n1.d;
import p040q.k;
import p1.i;
import v1.e;

/* JADX INFO: renamed from: y.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0356c extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5414h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p f5415i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0357d f5416j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ k f5417k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0356c(p pVar, C0357d c0357d, k kVar, d dVar) {
        super(2, dVar);
        this.f5415i = pVar;
        this.f5416j = c0357d;
        this.f5417k = kVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new C0356c(this.f5415i, this.f5416j, this.f5417k, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0356c) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f5414h;
        k kVar = this.f5417k;
        C0357d c0357d = this.f5416j;
        try {
            if (i2 == 0) {
                p000a.a.V(obj);
                p pVar = this.f5415i;
                this.f5414h = 1;
                if (pVar.a(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p000a.a.V(obj);
            }
            c0357d.f5418A.g(kVar);
            p000a.a.x(c0357d);
            return l.f3281a;
        } catch (Throwable th) {
            c0357d.f5418A.g(kVar);
            p000a.a.x(c0357d);
            throw th;
        }
    }
}
