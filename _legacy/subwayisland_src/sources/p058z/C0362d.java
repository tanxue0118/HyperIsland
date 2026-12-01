package p058z;

import A.b;
import F1.InterfaceC0075w;
import o1.a;
import p025j1.l;
import p030m.C0245d;
import p030m.K;
import p035n1.d;
import p040q.f;
import p040q.h;
import p040q.k;
import p1.i;
import v1.e;

/* JADX INFO: renamed from: z.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0362d extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5592h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0245d f5593i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f5594j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f5595k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0363e f5596l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ h f5597m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0362d(C0245d c0245d, float f, boolean z2, C0363e c0363e, h hVar, d dVar) {
        super(2, dVar);
        this.f5593i = c0245d;
        this.f5594j = f;
        this.f5595k = z2;
        this.f5596l = c0363e;
        this.f5597m = hVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new C0362d(this.f5593i, this.f5594j, this.f5595k, this.f5596l, this.f5597m, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0362d) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008d A[PHI: r4
  0x008d: PHI (r4v4 m.K) = (r4v3 m.K), (r4v3 m.K), (r4v3 m.K), (r4v5 m.K), (r4v5 m.K), (r4v5 m.K), (r4v5 m.K) binds: [B:43:0x00a4, B:46:0x00a9, B:52:0x00b5, B:30:0x008b, B:33:0x0091, B:36:0x0096, B:39:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        h dVar;
        K k2;
        Object objD;
        a aVar = a.f4158d;
        int i2 = this.f5592h;
        l lVar = l.f3281a;
        if (i2 == 0) {
            p000a.a.V(obj);
            C0245d c0245d = this.f5593i;
            float f = ((E0.e) c0245d.f3804e.getValue()).f723d;
            float f2 = this.f5594j;
            if (!E0.e.a(f, f2)) {
                if (this.f5595k) {
                    float f3 = ((E0.e) c0245d.f3804e.getValue()).f723d;
                    C0363e c0363e = this.f5596l;
                    K k3 = null;
                    if (E0.e.a(f3, c0363e.f5599b)) {
                        dVar = new k(0L);
                    } else if (E0.e.a(f3, c0363e.f5601d)) {
                        dVar = new f();
                    } else {
                        dVar = E0.e.a(f3, c0363e.f5600c) ? new p040q.d() : null;
                    }
                    this.f5592h = 2;
                    K k4 = b.f1a;
                    h hVar = this.f5597m;
                    if (hVar != null) {
                        boolean z2 = hVar instanceof k;
                        k2 = b.f1a;
                        if (z2 || (hVar instanceof p040q.b) || (hVar instanceof f) || (hVar instanceof p040q.d)) {
                            k3 = k2;
                        }
                    } else if (dVar != null) {
                        boolean z3 = dVar instanceof k;
                        k2 = b.f2b;
                        if (z3 || (dVar instanceof p040q.b)) {
                            k3 = k2;
                        } else if (dVar instanceof f) {
                            k3 = b.f3c;
                        } else if (dVar instanceof p040q.d) {
                            k3 = k2;
                        }
                    }
                    if (k3 == null ? (objD = c0245d.d(new E0.e(f2), this)) != aVar : (objD = C0245d.b(c0245d, new E0.e(f2), k3, this)) != aVar) {
                        objD = lVar;
                    }
                    if (objD == aVar) {
                        return aVar;
                    }
                } else {
                    E0.e eVar = new E0.e(f2);
                    this.f5592h = 1;
                    if (c0245d.d(eVar, this) == aVar) {
                        return aVar;
                    }
                }
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
        }
        return lVar;
    }
}
