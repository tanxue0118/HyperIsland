package p030m;

import java.util.concurrent.CancellationException;
import o1.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.c;
import w1.j;
import w1.p;

/* JADX INFO: renamed from: m.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0243b extends i implements c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0252k f3790h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p f3791i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3792j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0245d f3793k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f3794l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ J f3795m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f3796n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ c f3797o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0243b(C0245d c0245d, Object obj, J j2, long j3, c cVar, d dVar) {
        super(1, dVar);
        this.f3793k = c0245d;
        this.f3794l = obj;
        this.f3795m = j2;
        this.f3796n = j3;
        this.f3797o = cVar;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        J j2 = this.f3795m;
        return new C0243b(this.f3793k, this.f3794l, j2, this.f3796n, this.f3797o, (d) obj).k(l.f3281a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [m.d] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [m.d] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r2v4, types: [v1.c, w1.j] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, m.d] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        ?? r13;
        C0252k c0252k;
        p pVar;
        a aVar = a.f4158d;
        int i2 = this.f3792j;
        int i3 = 1;
        ?? r6 = this.f3793k;
        try {
            if (i2 == 0) {
                p000a.a.V(obj);
                r6.f3802c.f = (p) ((j) r6.f3800a.f1145e).j(this.f3794l);
                J j2 = this.f3795m;
                r6.f3804e.setValue(j2.f3771c);
                r6.f3803d.setValue(Boolean.TRUE);
                C0252k c0252k2 = r6.f3802c;
                C0252k c0252k3 = new C0252k(c0252k2.f3827d, c0252k2.f3828e.getValue(), AbstractC0246e.d(c0252k2.f), c0252k2.f3829g, Long.MIN_VALUE, c0252k2.f3831i);
                p pVar2 = new p();
                long j3 = this.f3796n;
                C0242a c0242a = new C0242a(r6, c0252k3, this.f3797o, pVar2, 0);
                this.f3790h = c0252k3;
                this.f3791i = pVar2;
                this.f3792j = 1;
                r13 = r6;
                C0243b c0243b = this;
                try {
                    if (AbstractC0246e.b(c0252k3, j2, j3, c0242a, c0243b) == aVar) {
                        return aVar;
                    }
                    c0252k = c0252k3;
                    pVar = pVar2;
                    r6 = c0243b;
                    r13 = r13;
                } catch (CancellationException e2) {
                    e = e2;
                    C0252k c0252k4 = r13.f3802c;
                    c0252k4.f.d();
                    c0252k4.f3829g = Long.MIN_VALUE;
                    r13.f3803d.setValue(Boolean.FALSE);
                    throw e;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pVar = this.f3791i;
                c0252k = this.f3790h;
                p000a.a.V(obj);
                r13 = r6;
                r6 = r6;
            }
            if (!pVar.f5161d) {
                i3 = 2;
            }
            C0252k c0252k5 = r13.f3802c;
            c0252k5.f.d();
            c0252k5.f3829g = Long.MIN_VALUE;
            r13.f3803d.setValue(Boolean.FALSE);
            return new C0249h(c0252k, i3);
        } catch (CancellationException e3) {
            e = e3;
            r13 = r6;
        }
    }
}
