package C;

import android.os.Trace;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p024j0.C0167b;
import p024j0.C0181p;
import p024j0.C0185u;
import p024j0.C0190z;
import p024j0.InterfaceC0183s;

/* JADX INFO: renamed from: C.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0043w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f551e;
    public Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f552g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f553h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f554i;

    public C0043w(C0190z c0190z) {
        this.f547a = 1;
        this.f548b = c0190z;
        C0181p c0181p = new C0181p(c0190z);
        this.f549c = c0181p;
        this.f550d = c0181p;
        p024j0.l0 l0Var = c0181p.f3221L;
        this.f551e = l0Var;
        this.f = l0Var;
    }

    public static final void a(C0043w c0043w, O.n nVar, p024j0.X x2) {
        c0043w.getClass();
        for (O.n nVar2 = nVar.f1549h; nVar2 != null; nVar2 = nVar2.f1549h) {
            if (nVar2 == p024j0.T.f3141a) {
                C0190z c0190zQ = ((C0190z) c0043w.f548b).q();
                x2.f3170q = c0190zQ != null ? (C0181p) c0190zQ.f3271z.f549c : null;
                c0043w.f550d = x2;
                return;
            } else {
                if ((nVar2.f & 2) != 0) {
                    return;
                }
                nVar2.u0(x2);
            }
        }
    }

    public static O.n b(O.m mVar, O.n nVar) {
        O.n nVarE;
        if (mVar instanceof p024j0.O) {
            nVarE = ((p024j0.O) mVar).e();
            nVarE.f = p024j0.Y.g(nVarE);
        } else {
            C0167b c0167b = new C0167b();
            c0167b.f = p024j0.Y.e(mVar);
            c0167b.f3182q = mVar;
            new HashSet();
            nVarE = c0167b;
        }
        if (nVarE.f1557p) {
            p000a.a.T("A ModifierNodeElement cannot return an already attached node from create() ");
            throw null;
        }
        nVarE.f1553l = true;
        O.n nVar2 = nVar.f1550i;
        if (nVar2 != null) {
            nVar2.f1549h = nVarE;
            nVarE.f1550i = nVar2;
        }
        nVar.f1550i = nVarE;
        nVarE.f1549h = nVar;
        return nVarE;
    }

    public static O.n c(O.n nVar) {
        boolean z2 = nVar.f1557p;
        if (z2) {
            p023j.y yVar = p024j0.Y.f3180a;
            if (!z2) {
                p000a.a.T("autoInvalidateRemovedNode called on unattached node");
                throw null;
            }
            p024j0.Y.b(nVar, -1, 2);
            nVar.s0();
            nVar.n0();
        }
        O.n nVar2 = nVar.f1550i;
        O.n nVar3 = nVar.f1549h;
        if (nVar2 != null) {
            nVar2.f1549h = nVar3;
            nVar.f1550i = null;
        }
        if (nVar3 != null) {
            nVar3.f1550i = nVar2;
            nVar.f1549h = null;
        }
        w1.i.b(nVar3);
        return nVar3;
    }

    public static void k(O.m mVar, O.m mVar2, O.n nVar) {
        if ((mVar instanceof p024j0.O) && (mVar2 instanceof p024j0.O)) {
            p024j0.S s2 = p024j0.T.f3141a;
            w1.i.c(nVar, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
            ((p024j0.O) mVar2).f(nVar);
            if (nVar.f1557p) {
                p024j0.Y.d(nVar);
                return;
            } else {
                nVar.f1554m = true;
                return;
            }
        }
        if (!(nVar instanceof C0167b)) {
            throw new IllegalStateException("Unknown Modifier.Node type");
        }
        C0167b c0167b = (C0167b) nVar;
        if (c0167b.f1557p) {
            c0167b.w0();
        }
        c0167b.f3182q = mVar2;
        c0167b.f = p024j0.Y.e(mVar2);
        if (c0167b.f1557p) {
            c0167b.v0(false);
        }
        if (nVar.f1557p) {
            p024j0.Y.d(nVar);
        } else {
            nVar.f1554m = true;
        }
    }

    public void d() {
        p023j.C c2 = (p023j.C) this.f548b;
        if (c2.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = c2.iterator();
            while (((D1.h) ((D1.e) it).f688e).hasNext()) {
                H0 h2 = (H0) ((D1.h) ((D1.e) it).f688e).next();
                ((D1.e) it).remove();
                h2.d();
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public void e() {
        g(Integer.MIN_VALUE);
        ArrayList arrayList = (ArrayList) this.f550d;
        boolean zIsEmpty = arrayList.isEmpty();
        p023j.C c2 = (p023j.C) this.f548b;
        if (!zIsEmpty) {
            Trace.beginSection("Compose:onForgotten");
            try {
                p023j.D d2 = (p023j.D) this.f552g;
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (-1 >= size) {
                        break;
                    }
                    Object obj = arrayList.get(size);
                    if (obj instanceof H0) {
                        c2.remove(obj);
                        ((H0) obj).a();
                    }
                    if (obj instanceof InterfaceC0020k) {
                        if (d2 == null || !d2.c(obj)) {
                            ((InterfaceC0020k) obj).a();
                        } else {
                            ((InterfaceC0020k) obj).b();
                        }
                    }
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        ArrayList arrayList2 = (ArrayList) this.f549c;
        if (arrayList2.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:onRemembered");
        try {
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                H0 h2 = (H0) arrayList2.get(i2);
                c2.remove(h2);
                h2.b();
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public boolean f(int i2) {
        return (((O.n) this.f).f1548g & i2) != 0;
    }

    public void g(int i2) {
        ArrayList arrayList = (ArrayList) this.f;
        if (arrayList.isEmpty()) {
            return;
        }
        int i3 = 0;
        ArrayList arrayListZ = null;
        int i4 = 0;
        p023j.r rVar = null;
        p023j.r rVar2 = null;
        while (true) {
            p023j.r rVar3 = (p023j.r) this.f554i;
            if (i4 >= rVar3.f2984b) {
                break;
            }
            if (i2 <= rVar3.b(i4)) {
                Object objRemove = arrayList.remove(i4);
                int iC = rVar3.c(i4);
                int iC2 = ((p023j.r) this.f553h).c(i4);
                if (arrayListZ == null) {
                    arrayListZ = p028k1.m.Z(objRemove);
                    rVar2 = new p023j.r();
                    rVar2.a(iC);
                    rVar = new p023j.r();
                    rVar.a(iC2);
                } else {
                    w1.i.c(rVar, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                    w1.i.c(rVar2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                    arrayListZ.add(objRemove);
                    rVar2.a(iC);
                    rVar.a(iC2);
                }
            } else {
                i4++;
            }
        }
        if (arrayListZ != null) {
            w1.i.c(rVar, "null cannot be cast to non-null type androidx.collection.MutableIntList");
            w1.i.c(rVar2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
            int size = arrayListZ.size() - 1;
            while (i3 < size) {
                int i5 = i3 + 1;
                int size2 = arrayListZ.size();
                for (int i6 = i5; i6 < size2; i6++) {
                    int iB = rVar2.b(i3);
                    int iB2 = rVar2.b(i6);
                    if (iB < iB2 || (iB2 == iB && rVar.b(i3) < rVar.b(i6))) {
                        Object obj = arrayListZ.get(i3);
                        arrayListZ.set(i3, arrayListZ.get(i6));
                        arrayListZ.set(i6, obj);
                        int iB3 = rVar.b(i3);
                        rVar.d(i3, rVar.b(i6));
                        rVar.d(i6, iB3);
                        int iB4 = rVar2.b(i3);
                        rVar2.d(i3, rVar2.b(i6));
                        rVar2.d(i6, iB4);
                    }
                }
                i3 = i5;
            }
            ((ArrayList) this.f550d).addAll(arrayListZ);
        }
    }

    public void h(Object obj, int i2, int i3, int i4) {
        g(i2);
        if (i4 < 0 || i4 >= i2) {
            ((ArrayList) this.f550d).add(obj);
            return;
        }
        ((ArrayList) this.f).add(obj);
        ((p023j.r) this.f553h).a(i3);
        ((p023j.r) this.f554i).a(i4);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v13 ??, still in use, count: 1, list:
          (r11v13 ?? I:java.lang.Object) from 0x0020: IPUT (r11v13 ?? I:java.lang.Object), (r29v0 'this' ?? I:C.w A[IMMUTABLE_TYPE, THIS]) C.w.i java.lang.Object
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public void i(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v13 ??, still in use, count: 1, list:
          (r11v13 ?? I:java.lang.Object) from 0x0020: IPUT (r11v13 ?? I:java.lang.Object), (r29v0 'this' ?? I:C.w A[IMMUTABLE_TYPE, THIS]) C.w.i java.lang.Object
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r30v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
        */

    public void j() {
        C0190z c0190z;
        C0185u c0185u;
        p024j0.c0 c0Var;
        O.n nVar = ((p024j0.l0) this.f551e).f1549h;
        p024j0.X x2 = (C0181p) this.f549c;
        while (true) {
            c0190z = (C0190z) this.f548b;
            if (nVar == null) {
                break;
            }
            InterfaceC0183s interfaceC0183sF = p000a.a.f(nVar);
            if (interfaceC0183sF != null) {
                p024j0.X x3 = nVar.f1552k;
                if (x3 != null) {
                    c0185u = (C0185u) x3;
                    InterfaceC0183s interfaceC0183s = c0185u.f3233L;
                    c0185u.W0(interfaceC0183sF);
                    if (interfaceC0183s != nVar && (c0Var = c0185u.f3167G) != null) {
                        c0Var.invalidate();
                    }
                } else {
                    c0185u = new C0185u(c0190z, interfaceC0183sF);
                    nVar.u0(c0185u);
                }
                x2.f3170q = c0185u;
                c0185u.f3169p = x2;
                x2 = c0185u;
            } else {
                nVar.u0(x2);
            }
            nVar = nVar.f1549h;
        }
        C0190z c0190zQ = c0190z.q();
        x2.f3170q = c0190zQ != null ? (C0181p) c0190zQ.f3271z.f549c : null;
        this.f550d = x2;
    }

    public String toString() {
        switch (this.f547a) {
            case 1:
                StringBuilder sb = new StringBuilder("[");
                O.n nVar = (O.n) this.f;
                p024j0.l0 l0Var = (p024j0.l0) this.f551e;
                if (nVar == l0Var) {
                    sb.append("]");
                } else {
                    while (nVar != null && nVar != l0Var) {
                        sb.append(String.valueOf(nVar));
                        if (nVar.f1550i == l0Var) {
                            sb.append("]");
                        } else {
                            sb.append(",");
                            nVar = nVar.f1550i;
                        }
                    }
                }
                String string = sb.toString();
                w1.i.d(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            default:
                return super.toString();
        }
    }

    public C0043w(p023j.C c2) {
        this.f547a = 0;
        this.f548b = c2;
        this.f549c = new ArrayList();
        this.f550d = new ArrayList();
        this.f551e = new ArrayList();
        this.f = new ArrayList();
        this.f553h = new p023j.r();
        this.f554i = new p023j.r();
    }
}
