package androidx.compose.foundation;

import O.j;
import O.l;
import O.o;
import V.AbstractC0106m;
import V.I;
import V.y;
import p033n.C0279x;
import p033n.Q;
import p033n.W;
import p040q.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static o a(o oVar, y yVar) {
        return oVar.d(new BackgroundElement(0L, yVar, 1.0f, AbstractC0106m.f1767a, 1));
    }

    public static final o b(o oVar, long j2, I i2) {
        return oVar.d(new BackgroundElement(j2, null, 1.0f, i2, 2));
    }

    public static final o c(o oVar, i iVar, Q q2, boolean z2, String str, p041q0.e eVar, v1.a aVar) {
        o oVarD;
        if (q2 instanceof W) {
            oVarD = new ClickableElement(iVar, (W) q2, z2, str, eVar, aVar);
        } else if (q2 == null) {
            oVarD = new ClickableElement(iVar, null, z2, str, eVar, aVar);
        } else {
            l lVar = l.f1545a;
            oVarD = iVar != null ? d.a(lVar, iVar, q2).d(new ClickableElement(iVar, null, z2, str, eVar, aVar)) : O.a.b(lVar, new b(q2, z2, str, eVar, aVar));
        }
        return oVar.d(oVarD);
    }

    public static o d(o oVar, boolean z2, String str, v1.a aVar, int i2) {
        if ((i2 & 1) != 0) {
            z2 = true;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return oVar.d(new j(new C0279x(z2, str, null, aVar)));
    }
}
