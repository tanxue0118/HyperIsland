package androidx.compose.foundation;

import C.Y0;
import O.j;
import O.o;
import p033n.Q;
import p033n.T;
import p033n.W;
import p040q.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y0 f2077a = new Y0(T.f);

    public static final o a(o oVar, i iVar, Q q2) {
        if (q2 == null) {
            return oVar;
        }
        return q2 instanceof W ? oVar.d(new IndicationModifierElement(iVar, (W) q2)) : oVar.d(new j(new B0.b(q2, 1, iVar)));
    }
}
