package p033n;

import A0.i;
import A0.o;
import U.a;
import U.f;
import V.K;
import X.b;
import X.d;
import X.g;
import p024j0.B;
import p025j1.l;
import v1.c;
import w1.j;

/* JADX INFO: renamed from: n.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0276u extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f4050e;
    public final /* synthetic */ K f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f4051g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f4052h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f4053i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f4054j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f4055k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ g f4056l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0276u(boolean z2, K k2, long j2, float f, float f2, long j3, long j4, g gVar) {
        super(1);
        this.f4050e = z2;
        this.f = k2;
        this.f4051g = j2;
        this.f4052h = f;
        this.f4053i = f2;
        this.f4054j = j3;
        this.f4055k = j4;
        this.f4056l = gVar;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        B b2 = (B) obj;
        b2.b();
        if (this.f4050e) {
            d.B(b2, this.f, 0L, 0L, this.f4051g, null, 246);
        } else {
            long j2 = this.f4051g;
            float fB = a.b(j2);
            float f = this.f4052h;
            if (fB < f) {
                float f2 = this.f4053i;
                b bVar = b2.f3029d;
                float fD = f.d(bVar.a());
                float f3 = this.f4053i;
                float f4 = fD - f3;
                float fB2 = f.b(bVar.a()) - f3;
                K k2 = this.f;
                long j3 = this.f4051g;
                o oVar = bVar.f1931e;
                long jI = oVar.i();
                oVar.f().i();
                try {
                    ((o) ((i) oVar.f40a).f33e).f().n(f2, f2, f4, fB2, 0);
                    d.B(b2, k2, 0L, 0L, j3, null, 246);
                } finally {
                    oVar.f().a();
                    oVar.r(jI);
                }
            } else {
                d.B(b2, this.f, this.f4054j, this.f4055k, AbstractC0274s.n(f, j2), this.f4056l, 208);
            }
        }
        return l.f3281a;
    }
}
