package p039p0;

import C.C0005c0;
import C.C0006d;
import C.C0029o0;
import E.d;
import E0.h;
import F1.AbstractC0077y;
import V.AbstractC0106m;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.ScrollCaptureTarget;
import android.view.View;
import java.util.function.Consumer;
import p024j0.X;
import p028k1.w;
import p032m1.a;
import p033n.AbstractC0274s;
import p035n1.i;
import p041q0.m;
import v1.c;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0029o0 f4487a = C0006d.E(Boolean.FALSE, C0005c0.f448i);

    /* JADX WARN: Type inference failed for: r10v3, types: [java.io.Serializable, v1.c[]] */
    public final void a(View view, m mVar, i iVar, Consumer<ScrollCaptureTarget> consumer) {
        d dVar = new d(new m[16]);
        AbstractC0274s.o(mVar.a(), 0, new k(dVar));
        dVar.o(new a(0, new c[]{d.f4465g, d.f4466h}));
        m mVar2 = (m) (dVar.j() ? null : dVar.f706d[dVar.f - 1]);
        if (mVar2 == null) {
            return;
        }
        K1.d dVarA = AbstractC0077y.a(iVar);
        p041q0.l lVar = mVar2.f4488a;
        h hVar = mVar2.f4490c;
        f fVar = new f(lVar, hVar, dVarA, this);
        X x2 = mVar2.f4491d;
        U.d dVarN = w.A(x2).N(x2, true);
        long jD = p004b0.c.d(hVar.f727a, hVar.f728b);
        ScrollCaptureTarget scrollCaptureTargetD = Q.a.d(view, new Rect(Math.round(dVarN.f1683a), Math.round(dVarN.f1684b), Math.round(dVarN.f1685c), Math.round(dVarN.f1686d)), new Point((int) (jD >> 32), (int) (jD & 4294967295L)), fVar);
        scrollCaptureTargetD.setScrollBounds(AbstractC0106m.x(hVar));
        consumer.accept(scrollCaptureTargetD);
    }
}
