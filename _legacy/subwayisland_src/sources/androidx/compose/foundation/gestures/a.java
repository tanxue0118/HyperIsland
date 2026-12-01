package androidx.compose.foundation.gestures;

import I1.i;
import O.o;
import p033n.h0;
import p038p.InterfaceC0288d;
import p038p.M;
import p038p.T;
import p038p.U;
import p038p.V;
import p038p.W;
import p038p.X;
import p038p.j0;
import p038p.q0;
import p1.c;
import w1.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final U f2088a = new U();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T f2089b = new T();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final V f2090c = new V();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(q0 q0Var, long j2, c cVar) throws Throwable {
        W w2;
        q qVar;
        if (cVar instanceof W) {
            w2 = (W) cVar;
            int i2 = w2.f4251j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                w2.f4251j = i2 - Integer.MIN_VALUE;
            } else {
                w2 = new W(cVar);
            }
        } else {
            w2 = new W(cVar);
        }
        Object obj = w2.f4250i;
        o1.a aVar = o1.a.f4158d;
        int i3 = w2.f4251j;
        if (i3 == 0) {
            p000a.a.V(obj);
            qVar = new q();
            X x2 = new X(q0Var, j2, qVar, null);
            w2.f4248g = q0Var;
            w2.f4249h = qVar;
            w2.f4251j = 1;
            if (q0Var.e(1, x2, w2) == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q qVar2 = w2.f4249h;
            q0 q0Var2 = w2.f4248g;
            p000a.a.V(obj);
            qVar = qVar2;
            q0Var = q0Var2;
        }
        return new U.c(q0Var.g(qVar.f5162d));
    }

    public static final o b(o oVar, j0 j0Var, M m2, h0 h0Var, boolean z2, boolean z3, i iVar, p040q.i iVar2, InterfaceC0288d interfaceC0288d) {
        return oVar.d(new ScrollableElement(iVar, h0Var, interfaceC0288d, m2, j0Var, iVar2, z2, z3));
    }
}
