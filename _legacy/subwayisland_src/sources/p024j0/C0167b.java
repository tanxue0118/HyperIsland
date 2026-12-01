package p024j0;

import E0.b;
import H0.d;
import M.x;
import O.n;
import S.a;
import S.e;
import T.m;
import T.p;
import T.r;
import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import java.util.LinkedHashMap;
import java.util.Map;
import p010d0.q;
import p010d0.s;
import p010d0.v;
import p018h0.j;
import p018h0.o;
import p021i0.c;
import p027k0.C0234w;
import p028k1.w;
import p041q0.h;
import w1.i;

/* JADX INFO: renamed from: j0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0167b extends n implements InterfaceC0183s, InterfaceC0176k, k0, i0, c, g0, r, InterfaceC0177l, T.c, m, p, e0, a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public O.m f3182q;

    @Override // p024j0.r
    public final void A(j jVar) {
    }

    @Override // p024j0.InterfaceC0183s
    public final int E(K k2, p018h0.m mVar, int i2) {
        i.c(this.f3182q, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        throw new ClassCastException();
    }

    @Override // T.c
    public final void H(r rVar) {
        p000a.a.T("onFocusEvent called on wrong node");
        throw null;
    }

    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Object, java.util.List] */
    @Override // p024j0.i0
    public final void J(p010d0.i iVar, p010d0.j jVar, long j2) {
        boolean z2;
        O.m mVar = this.f3182q;
        i.c(mVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        x xVar = ((v) mVar).f2488d;
        ?? r9 = iVar.f2445a;
        v vVar = (v) xVar.f1455c;
        if (vVar.f2487c) {
            z2 = true;
            break;
        }
        int size = r9.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                z2 = false;
                break;
            }
            s sVar = (s) r9.get(i2);
            if (q.a(sVar) || q.c(sVar)) {
                z2 = true;
                break;
            }
            i2++;
        }
        int i3 = xVar.f1453a;
        p010d0.j jVar2 = p010d0.j.f;
        if (i3 != 3) {
            if (jVar == p010d0.j.f2449d && z2) {
                xVar.a(iVar);
            }
            if (jVar == jVar2 && !z2) {
                xVar.a(iVar);
            }
        }
        if (jVar == jVar2) {
            int size2 = r9.size();
            for (int i4 = 0; i4 < size2; i4++) {
                if (!q.c((s) r9.get(i4))) {
                    return;
                }
            }
            xVar.f1453a = 1;
            vVar.f2487c = false;
        }
    }

    @Override // p024j0.g0
    public final Object K(Object obj) {
        i.c(this.f3182q, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        throw new ClassCastException();
    }

    @Override // p024j0.InterfaceC0176k
    public final void L() {
        p000a.a.x(this);
    }

    @Override // p024j0.InterfaceC0183s
    public final int N(K k2, p018h0.m mVar, int i2) {
        i.c(this.f3182q, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        throw new ClassCastException();
    }

    @Override // p024j0.i0
    public final boolean P() {
        O.m mVar = this.f3182q;
        i.c(mVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((v) mVar).f2488d.getClass();
        return true;
    }

    @Override // p024j0.i0
    public final void Q() {
        O.m mVar = this.f3182q;
        i.c(mVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
    }

    @Override // p024j0.r
    public final void T(long j2) {
    }

    @Override // p024j0.k0
    public final void U(h hVar) {
        O.m mVar = this.f3182q;
        i.c(mVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) mVar;
        h hVar2 = new h();
        hVar2.f4543e = appendedSemanticsElement.f2197a;
        appendedSemanticsElement.f2198b.j(hVar2);
        i.c(hVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        if (hVar2.f4543e) {
            hVar.f4543e = true;
        }
        if (hVar2.f) {
            hVar.f = true;
        }
        for (Map.Entry entry : hVar2.f4542d.entrySet()) {
            p041q0.r rVar = (p041q0.r) entry.getKey();
            Object value = entry.getValue();
            LinkedHashMap linkedHashMap = hVar.f4542d;
            if (!linkedHashMap.containsKey(rVar)) {
                linkedHashMap.put(rVar, value);
            } else if (value instanceof p041q0.a) {
                Object obj = linkedHashMap.get(rVar);
                i.c(obj, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                p041q0.a aVar = (p041q0.a) obj;
                String str = aVar.f4507a;
                if (str == null) {
                    str = ((p041q0.a) value).f4507a;
                }
                p025j1.c cVar = aVar.f4508b;
                if (cVar == null) {
                    cVar = ((p041q0.a) value).f4508b;
                }
                linkedHashMap.put(rVar, new p041q0.a(str, cVar));
            }
        }
    }

    @Override // p024j0.InterfaceC0183s
    public final int Y(K k2, p018h0.m mVar, int i2) {
        i.c(this.f3182q, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        throw new ClassCastException();
    }

    @Override // S.a
    public final long a() {
        return w.Q(p000a.a.J(this, 128).f);
    }

    @Override // p024j0.InterfaceC0176k
    public final void b(B b2) {
        O.m mVar = this.f3182q;
        i.c(mVar, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        ((e) mVar).b(b2);
    }

    @Override // S.a
    public final b c() {
        return p000a.a.L(this).f3266u;
    }

    @Override // p024j0.e0
    public final boolean e() {
        return this.f1557p;
    }

    @Override // p024j0.InterfaceC0183s
    public final o g(p018h0.p pVar, p018h0.m mVar, long j2) {
        i.c(this.f3182q, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        throw new ClassCastException();
    }

    @Override // S.a
    public final E0.j getLayoutDirection() {
        return p000a.a.L(this).f3267v;
    }

    @Override // p021i0.c
    public final p021i0.a h() {
        return p021i0.a.f2911a;
    }

    @Override // p024j0.InterfaceC0177l
    public final void h0(X x2) {
        i.c(this.f3182q, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        throw new ClassCastException();
    }

    @Override // T.m
    public final void k(T.j jVar) {
        p000a.a.T("applyFocusProperties called on wrong node");
        throw null;
    }

    @Override // p024j0.i0
    public final void n() {
        O.m mVar = this.f3182q;
        i.c(mVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        x xVar = ((v) mVar).f2488d;
        if (xVar.f1453a == 2) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            motionEventObtain.setSource(0);
            v vVar = (v) xVar.f1455c;
            ((d) vVar.e()).j(motionEventObtain);
            motionEventObtain.recycle();
            xVar.f1453a = 1;
            vVar.f2487c = false;
        }
    }

    @Override // p024j0.InterfaceC0183s
    public final int o(K k2, p018h0.m mVar, int i2) {
        i.c(this.f3182q, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        throw new ClassCastException();
    }

    @Override // O.n
    public final void o0() {
        v0(true);
    }

    @Override // O.n
    public final void p0() {
        w0();
    }

    public final String toString() {
        return this.f3182q.toString();
    }

    public final void v0(boolean z2) {
        if (!this.f1557p) {
            p000a.a.T("initializeModifier called on unattached node");
            throw null;
        }
        O.m mVar = this.f3182q;
        if ((this.f & 4) != 0 && !z2) {
            p000a.a.J(this, 2).I0();
        }
        if ((this.f & 2) != 0) {
            l0 l0Var = (l0) p000a.a.L(this).f3271z.f551e;
            i.c(l0Var, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
            if (l0Var.f3210q) {
                X x2 = this.f1552k;
                i.b(x2);
                ((C0185u) x2).W0(this);
                c0 c0Var = x2.f3167G;
                if (c0Var != null) {
                    c0Var.invalidate();
                }
            }
            if (!z2) {
                p000a.a.J(this, 2).I0();
                p000a.a.L(this).x();
            }
        }
        int i2 = this.f;
        if ((i2 & 16) != 0 && (mVar instanceof v)) {
            ((v) mVar).f2488d.f1454b = this.f1552k;
        }
        if ((i2 & 8) != 0) {
            ((C0234w) p000a.a.M(this)).z();
        }
    }

    public final void w0() {
        if (!this.f1557p) {
            p000a.a.T("unInitializeModifier called on unattached node");
            throw null;
        }
        if ((this.f & 8) != 0) {
            ((C0234w) p000a.a.M(this)).z();
        }
    }
}
