package p038p;

import F1.InterfaceC0075w;
import java.util.concurrent.CancellationException;
import o1.a;
import p025j1.l;
import p030m.AbstractC0246e;
import p030m.C0242a;
import p030m.C0252k;
import p030m.C0253l;
import p030m.M;
import p030m.t;
import p035n1.d;
import p1.i;
import v1.e;
import w1.j;
import w1.q;

/* JADX INFO: renamed from: p.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0298l extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public q f4343h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0252k f4344i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4345j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ float f4346k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ I1.i f4347l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ l0 f4348m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0298l(float f, I1.i iVar, l0 l0Var, d dVar) {
        super(2, dVar);
        this.f4346k = f;
        this.f4347l = iVar;
        this.f4348m = l0Var;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new C0298l(this.f4346k, this.f4347l, this.f4348m, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0298l) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [v1.c, w1.j] */
    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        float f;
        C0252k c0252k;
        q qVar;
        Object obj2 = a.f4158d;
        int i2 = this.f4345j;
        if (i2 == 0) {
            p000a.a.V(obj);
            f = this.f4346k;
            if (Math.abs(f) > 1.0f) {
                q qVar2 = new q();
                qVar2.f5162d = f;
                q qVar3 = new q();
                I1.i iVar = M.f3784a;
                C0252k c0252k2 = new C0252k(iVar, Float.valueOf(0.0f), new C0253l(f), Long.MIN_VALUE, Long.MIN_VALUE, false);
                try {
                    I1.i iVar2 = this.f4347l;
                    A0.i iVar3 = (A0.i) iVar2.f1145e;
                    C0242a c0242a = new C0242a(qVar3, this.f4348m, qVar2, iVar2, 1);
                    this.f4343h = qVar2;
                    this.f4344i = c0252k2;
                    this.f4345j = 1;
                    try {
                        Object objB = AbstractC0246e.b(c0252k2, new t(iVar3, iVar, c0252k2.f3828e.getValue(), c0252k2.f), Long.MIN_VALUE, c0242a, this);
                        if (objB != obj2) {
                            objB = l.f3281a;
                        }
                        if (objB == obj2) {
                            return obj2;
                        }
                        qVar = qVar2;
                        f = qVar.f5162d;
                    } catch (CancellationException unused) {
                        c0252k = c0252k2;
                        qVar = qVar2;
                        qVar.f5162d = ((Number) ((j) c0252k.f3827d.f).j(c0252k.f)).floatValue();
                    }
                } catch (CancellationException unused2) {
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0252k = this.f4344i;
            qVar = this.f4343h;
            try {
                p000a.a.V(obj);
            } catch (CancellationException unused3) {
                qVar.f5162d = ((Number) ((j) c0252k.f3827d.f).j(c0252k.f)).floatValue();
            }
            f = qVar.f5162d;
        }
        return new Float(f);
    }
}
