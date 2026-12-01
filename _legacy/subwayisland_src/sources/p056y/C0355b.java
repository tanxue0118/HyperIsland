package p056y;

import C.C0034r0;
import I1.i;
import V.AbstractC0096c;
import V.o;
import android.view.View;
import java.util.LinkedHashMap;
import p000a.a;
import p024j0.B;
import p027k0.X;
import p028k1.w;
import p040q.k;

/* JADX INFO: renamed from: y.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0355b extends w implements s {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public r f5412A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public t f5413B;

    @Override // O.n
    public final void p0() {
        r rVar = this.f5412A;
        if (rVar != null) {
            u();
            i iVar = rVar.f5460g;
            t tVar = (t) ((LinkedHashMap) iVar.f1145e).get(this);
            if (tVar != null) {
                tVar.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) iVar.f1145e;
                t tVar2 = (t) linkedHashMap.get(this);
                if (tVar2 != null) {
                }
                linkedHashMap.remove(this);
                rVar.f.add(tVar);
            }
        }
    }

    @Override // p056y.s
    public final void u() {
        this.f5413B = null;
        a.x(this);
    }

    @Override // p056y.w
    public final void v0(k kVar, long j2, float f) {
        r rVarA = this.f5412A;
        if (rVarA == null) {
            rVarA = A.a(A.b((View) w.u(this, X.f)));
            this.f5412A = rVarA;
            w1.i.b(rVarA);
        }
        t tVarA = rVarA.a(this);
        int iN = w.N(f);
        long jV = this.f5475t.v();
        h hVar = (h) this.f5476u.d();
        tVarA.b(kVar, this.f5473r, j2, iN, jV, hVar.f5430d, new C0034r0(24, this));
        this.f5413B = tVarA;
        a.x(this);
    }

    @Override // p056y.w
    public final void w0(B b2) {
        o oVarF = b2.f3029d.f1931e.f();
        t tVar = this.f5413B;
        if (tVar != null) {
            tVar.e(this.f5479x, this.f5475t.v(), ((h) this.f5476u.d()).f5430d);
            tVar.draw(AbstractC0096c.a(oVarF));
        }
    }

    @Override // p056y.w
    public final void y0(k kVar) {
        t tVar = this.f5413B;
        if (tVar != null) {
            tVar.d();
        }
    }
}
