package p052w;

import A0.c;
import p018h0.j;
import p050v.q;
import p054x.C0345q;
import p054x.C0350w;
import p054x.b0;
import p054x.d0;
import p054x.e0;
import p054x.r;

/* JADX INFO: loaded from: classes.dex */
public final class i implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f5090a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f5091b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f5092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f5093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f5094e;

    public i(g gVar, b0 b0Var, long j2) {
        this.f5092c = gVar;
        this.f5093d = b0Var;
        this.f5094e = j2;
    }

    @Override // p050v.q
    public final void a() {
        C0350w c0350w;
        b0 b0Var = this.f5093d;
        if (!e0.a(b0Var, this.f5094e) || (c0350w = ((d0) b0Var).f5283h) == null) {
            return;
        }
        c0350w.d();
    }

    @Override // p050v.q
    public final void b() {
    }

    @Override // p050v.q
    public final void c(long j2) {
        j jVar = (j) this.f5092c.d();
        b0 b0Var = this.f5093d;
        if (jVar != null) {
            if (!jVar.F()) {
                return;
            }
            C0345q c0345q = r.f5337e;
            c cVar = ((d0) b0Var).f;
            if (cVar != null) {
                cVar.a(Boolean.TRUE, jVar, new U.c(j2), c0345q);
            }
            this.f5090a = j2;
        }
        if (e0.a(b0Var, this.f5094e)) {
            this.f5091b = 0L;
        }
    }

    @Override // p050v.q
    public final void d(long j2) {
        j jVar = (j) this.f5092c.d();
        if (jVar == null || !jVar.F()) {
            return;
        }
        b0 b0Var = this.f5093d;
        if (e0.a(b0Var, this.f5094e)) {
            long jH = U.c.h(this.f5091b, j2);
            this.f5091b = jH;
            long jH2 = U.c.h(this.f5090a, jH);
            if (((d0) b0Var).b(jVar, jH2, this.f5090a, r.f5337e, true)) {
                this.f5090a = jH2;
                this.f5091b = 0L;
            }
        }
    }

    @Override // p050v.q
    public final void e() {
    }

    @Override // p050v.q
    public final void onCancel() {
        C0350w c0350w;
        b0 b0Var = this.f5093d;
        if (!e0.a(b0Var, this.f5094e) || (c0350w = ((d0) b0Var).f5283h) == null) {
            return;
        }
        c0350w.d();
    }
}
