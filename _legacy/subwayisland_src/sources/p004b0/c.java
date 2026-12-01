package p004b0;

import B1.b;
import B1.d;
import C.AbstractC0026n;
import D1.h;
import F1.AbstractC0077y;
import F1.C0066m;
import K1.r;
import O.n;
import U.f;
import U0.a;
import android.os.Trace;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import com.subwayisland.R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p024j0.C;
import p024j0.C0181p;
import p024j0.C0190z;
import p024j0.InterfaceC0173h;
import p024j0.k0;
import p028k1.k;
import p028k1.m;
import p028k1.t;
import p033n.AbstractC0278w;
import p041q0.l;
import v1.e;
import w1.i;
import w1.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f2348a = 66305;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f2349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f2350c;

    public static final boolean A(int i2, int i3) {
        return i2 == i3;
    }

    public static final String B(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    public static Set C() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.emptySet();
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.emptySet();
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.emptySet();
        }
    }

    public static final a D(View view) {
        a aVar = (a) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a();
        view.setTag(R.id.pooling_container_listener_holder_tag, aVar2);
        return aVar2;
    }

    public static final int E(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    public static final int F(int i2, int i3) {
        return (i2 >> i3) & 31;
    }

    public static final int G(int i2, int i3) {
        return (i2 >> i3) & 31;
    }

    public static final void H(k0 k0Var) {
        p000a.a.L(k0Var).y();
    }

    public static boolean I() {
        try {
            if (f2350c == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f2350c == null) {
                f2349b = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f2350c = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f2350c.invoke(null, Long.valueOf(f2349b))).booleanValue();
        } catch (Exception e2) {
            if (!(e2 instanceof InvocationTargetException)) {
                Log.v("Trace", "Unable to call isTagEnabled via reflection", e2);
                return false;
            }
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static final boolean J(C0190z c0190z) {
        if (c0190z.f != null) {
            C0190z c0190zQ = c0190z.q();
            if ((c0190zQ != null ? c0190zQ.f : null) == null) {
                return true;
            }
            c0190z.f3239A.getClass();
        }
        return false;
    }

    public static h K(e eVar) {
        h hVar = new h();
        hVar.f = AbstractC0278w.d(hVar, hVar, eVar);
        return hVar;
    }

    public static List L(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        i.d(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static final long M(long j2, int i2, int i3) {
        int iJ = E0.a.j(j2) + i2;
        if (iJ < 0) {
            iJ = 0;
        }
        int iH = E0.a.h(j2);
        if (iH != Integer.MAX_VALUE && (iH = iH + i2) < 0) {
            iH = 0;
        }
        int i4 = E0.a.i(j2) + i3;
        if (i4 < 0) {
            i4 = 0;
        }
        int iG = E0.a.g(j2);
        if (iG != Integer.MAX_VALUE) {
            int i5 = iG + i3;
            iG = i5 >= 0 ? i5 : 0;
        }
        return a(iJ, iH, i4, iG);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v0 ??, still in use, count: 1, list:
          (r8v0 ?? I:java.lang.Object) from 0x004f: INVOKE (r12v0 ?? I:C.r), (r8v0 ?? I:java.lang.Object) VIRTUAL call: C.r.Y(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public static final java.lang.Object N(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v0 ??, still in use, count: 1, list:
          (r8v0 ?? I:java.lang.Object) from 0x004f: INVOKE (r12v0 ?? I:C.r), (r8v0 ?? I:java.lang.Object) VIRTUAL call: C.r.Y(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r9v0 ??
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

    public static final View O(InterfaceC0173h interfaceC0173h) {
        if (((n) interfaceC0173h).f1546d.f1557p) {
            return (View) C.a(p000a.a.L(interfaceC0173h));
        }
        p000a.a.T("Cannot get View because the Modifier node is not currently attached.");
        throw null;
    }

    public static final long P(long j2) {
        int iRound = Math.round(U.c.d(j2));
        return (((long) Math.round(U.c.e(j2))) & 4294967295L) | (((long) iRound) << 32);
    }

    public static final Object Q(r rVar, r rVar2, e eVar) throws Throwable {
        Object c0066m;
        Object objV;
        try {
            w.d(2, eVar);
            c0066m = eVar.g(rVar2, rVar);
        } catch (Throwable th) {
            c0066m = new C0066m(th, false);
        }
        o1.a aVar = o1.a.f4158d;
        if (c0066m == aVar || (objV = rVar.V(c0066m)) == AbstractC0077y.f849e) {
            return aVar;
        }
        if (objV instanceof C0066m) {
            throw ((C0066m) objV).f830a;
        }
        return AbstractC0077y.t(objV);
    }

    public static b R(d dVar) {
        i.e(dVar, "<this>");
        return new b(dVar.f261d, dVar.f262e, dVar.f > 0 ? 2 : -2);
    }

    public static String S(int i2) {
        if (z(i2, 1)) {
            return "Hyphens.None";
        }
        if (z(i2, 2)) {
            return "Hyphens.Auto";
        }
        return z(i2, Integer.MIN_VALUE) ? "Hyphens.Unspecified" : "Invalid";
    }

    public static String T(int i2) {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("LineBreak(strategy=");
        int i3 = i2 & 255;
        String str3 = "Invalid";
        if (p028k1.w.y(i3, 1)) {
            str = "Strategy.Simple";
        } else if (p028k1.w.y(i3, 2)) {
            str = "Strategy.HighQuality";
        } else if (p028k1.w.y(i3, 3)) {
            str = "Strategy.Balanced";
        } else {
            str = p028k1.w.y(i3, 0) ? "Strategy.Unspecified" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", strictness=");
        int i4 = (i2 >> 8) & 255;
        if (p000a.a.m(i4, 1)) {
            str2 = "Strictness.None";
        } else if (p000a.a.m(i4, 2)) {
            str2 = "Strictness.Loose";
        } else if (p000a.a.m(i4, 3)) {
            str2 = "Strictness.Normal";
        } else if (p000a.a.m(i4, 4)) {
            str2 = "Strictness.Strict";
        } else {
            str2 = p000a.a.m(i4, 0) ? "Strictness.Unspecified" : "Invalid";
        }
        sb.append((Object) str2);
        sb.append(", wordBreak=");
        int i5 = (i2 >> 16) & 255;
        if (i5 == 1) {
            str3 = "WordBreak.None";
        } else if (i5 == 2) {
            str3 = "WordBreak.Phrase";
        } else if (i5 == 0) {
            str3 = "WordBreak.Unspecified";
        }
        sb.append((Object) str3);
        sb.append(')');
        return sb.toString();
    }

    public static final double U(long j2) {
        return ((j2 >>> 11) * ((double) 2048)) + (j2 & 2047);
    }

    public static d V(int i2, int i3) {
        if (i3 > Integer.MIN_VALUE) {
            return new d(i2, i3 - 1, 1);
        }
        d dVar = d.f266g;
        return d.f266g;
    }

    public static final long a(int i2, int i3, int i4, int i5) {
        boolean z2 = false;
        if (!(i3 >= i2)) {
            p000a.a.R("maxWidth(" + i3 + ") must be >= than minWidth(" + i2 + ')');
            throw null;
        }
        if (!(i5 >= i4)) {
            p000a.a.R("maxHeight(" + i5 + ") must be >= than minHeight(" + i4 + ')');
            throw null;
        }
        if (i2 >= 0 && i4 >= 0) {
            z2 = true;
        }
        if (z2) {
            return y(i2, i3, i4, i5);
        }
        p000a.a.R("minWidth(" + i2 + ") and minHeight(" + i4 + ") must be >= 0");
        throw null;
    }

    public static /* synthetic */ long b(int i2, int i3, int i4) {
        if ((i4 & 2) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        if ((i4 & 8) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        return a(0, i2, 0, i3);
    }

    public static final long c(float f, float f2) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        int i2 = U.a.f1676b;
        return jFloatToRawIntBits;
    }

    public static final long d(int i2, int i3) {
        return (((long) i3) & 4294967295L) | (((long) i2) << 32);
    }

    public static final U.d e(long j2, long j3) {
        return new U.d(U.c.d(j2), U.c.e(j2), f.d(j3) + U.c.d(j2), f.b(j3) + U.c.e(j2));
    }

    public static final long f(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final long g(float f, boolean z2) {
        return ((z2 ? 1L : 0L) & 4294967295L) | (((long) Float.floatToIntBits(f)) << 32);
    }

    public static final boolean h(R.e eVar, long j2) {
        if (!eVar.f1546d.f1557p) {
            return false;
        }
        C0181p c0181p = (C0181p) p000a.a.L(eVar).f3271z.f549c;
        if (!c0181p.f3221L.f1557p) {
            return false;
        }
        long j3 = c0181p.f;
        long jN = c0181p.n(0L);
        float fD = U.c.d(jN);
        float fE = U.c.e(jN);
        float f = ((int) (j3 >> 32)) + fD;
        float f2 = ((int) (j3 & 4294967295L)) + fE;
        float fD2 = U.c.d(j2);
        if (fD > fD2 || fD2 > f) {
            return false;
        }
        float fE2 = U.c.e(j2);
        return fE <= fE2 && fE2 <= f2;
    }

    public static final Object[] i(Object[] objArr, int i2, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        k.d0(objArr, objArr2, 0, i2, 6);
        k.b0(objArr, objArr2, i2 + 2, i2, objArr.length);
        objArr2[i2] = obj;
        objArr2[i2 + 1] = obj2;
        return objArr2;
    }

    public static final int j(int i2) {
        if (i2 < 8191) {
            return 262142;
        }
        if (i2 < 32767) {
            return 65534;
        }
        if (i2 < 65535) {
            return 32766;
        }
        if (i2 < 262143) {
            return 8190;
        }
        throw new IllegalArgumentException(AbstractC0026n.f("Can't represent a size of ", i2, " in Constraints"));
    }

    public static final Object[] k(Object[] objArr, int i2) {
        Object[] objArr2 = new Object[objArr.length - 2];
        k.d0(objArr, objArr2, 0, i2, 6);
        k.b0(objArr, objArr2, i2, i2 + 2, objArr.length);
        return objArr2;
    }

    public static final Object[] l(Object[] objArr, int i2) {
        Object[] objArr2 = new Object[objArr.length - 1];
        k.d0(objArr, objArr2, 0, i2, 6);
        k.b0(objArr, objArr2, i2, i2 + 1, objArr.length);
        return objArr2;
    }

    public static void m(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        i.e(th, "<this>");
        i.e(th2, "exception");
        if (th != th2) {
            Integer num = r1.a.f4679a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = q1.a.f4600a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static final int n(int i2) {
        if (i2 < 8191) {
            return 13;
        }
        if (i2 < 32767) {
            return 15;
        }
        if (i2 < 65535) {
            return 16;
        }
        return i2 < 262143 ? 18 : 255;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [k1.t] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    public static final boolean o(ArrayList arrayList) {
        ?? arrayList2;
        long j2;
        if (arrayList.size() < 2) {
            return true;
        }
        if (arrayList.size() == 0 || arrayList.size() == 1) {
            arrayList2 = t.f3712d;
        } else {
            arrayList2 = new ArrayList();
            Object obj = arrayList.get(0);
            int iX = m.X(arrayList);
            int i2 = 0;
            while (i2 < iX) {
                i2++;
                Object obj2 = arrayList.get(i2);
                l lVar = (l) obj2;
                l lVar2 = (l) obj;
                arrayList2.add(new U.c(p000a.a.b(Math.abs(U.c.d(lVar2.e().a()) - U.c.d(lVar.e().a())), Math.abs(U.c.e(lVar2.e().a()) - U.c.e(lVar.e().a())))));
                obj = obj2;
            }
        }
        if (arrayList2.size() == 1) {
            j2 = ((U.c) p028k1.l.g0(arrayList2)).f1681a;
        } else {
            if (arrayList2.isEmpty()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object objG0 = p028k1.l.g0(arrayList2);
            int iX2 = m.X(arrayList2);
            if (1 <= iX2) {
                int i3 = 1;
                while (true) {
                    objG0 = new U.c(U.c.h(((U.c) objG0).f1681a, ((U.c) arrayList2.get(i3)).f1681a));
                    if (i3 == iX2) {
                        break;
                    }
                    i3++;
                }
            }
            j2 = ((U.c) objG0).f1681a;
        }
        return U.c.e(j2) < U.c.d(j2);
    }

    public static float p(float f, float f2) {
        return f > f2 ? f2 : f;
    }

    public static double q(double d2, double d3, double d4) {
        if (d3 <= d4) {
            if (d2 < d3) {
                return d3;
            }
            return d2 > d4 ? d4 : d2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d4 + " is less than minimum " + d3 + '.');
    }

    public static float r(float f, float f2, float f3) {
        if (f2 <= f3) {
            if (f < f2) {
                return f2;
            }
            return f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    public static int s(int i2, int i3, int i4) {
        if (i3 <= i4) {
            if (i2 < i3) {
                return i3;
            }
            return i2 > i4 ? i4 : i2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i4 + " is less than minimum " + i3 + '.');
    }

    public static long t(long j2, long j3, long j4) {
        if (j3 <= j4) {
            if (j2 < j3) {
                return j3;
            }
            return j2 > j4 ? j4 : j2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j4 + " is less than minimum " + j3 + '.');
    }

    public static final long u(long j2, long j3) {
        return p028k1.w.b(s((int) (j3 >> 32), E0.a.j(j2), E0.a.h(j2)), s((int) (j3 & 4294967295L), E0.a.i(j2), E0.a.g(j2)));
    }

    public static final long v(long j2, long j3) {
        return a(s(E0.a.j(j3), E0.a.j(j2), E0.a.h(j2)), s(E0.a.h(j3), E0.a.j(j2), E0.a.h(j2)), s(E0.a.i(j3), E0.a.i(j2), E0.a.g(j2)), s(E0.a.g(j3), E0.a.i(j2), E0.a.g(j2)));
    }

    public static final int w(long j2, int i2) {
        return s(i2, E0.a.i(j2), E0.a.g(j2));
    }

    public static final int x(long j2, int i2) {
        return s(i2, E0.a.j(j2), E0.a.h(j2));
    }

    public static final long y(int i2, int i3, int i4, int i5) {
        int i6 = i5 == Integer.MAX_VALUE ? i4 : i5;
        int iN = n(i6);
        int i7 = i3 == Integer.MAX_VALUE ? i2 : i3;
        int iN2 = n(i7);
        if (iN + iN2 > 31) {
            throw new IllegalArgumentException("Can't represent a width of " + i7 + " and height of " + i6 + " in Constraints");
        }
        int i8 = i3 + 1;
        int i9 = i8 & (~(i8 >> 31));
        int i10 = i5 + 1;
        int i11 = i10 & (~(i10 >> 31));
        int i12 = 0;
        if (iN2 != 13) {
            if (iN2 == 18) {
                i12 = 3;
            } else if (iN2 == 15) {
                i12 = 1;
            } else if (iN2 == 16) {
                i12 = 2;
            }
        }
        int i13 = (((i12 & 2) >> 1) * 3) + ((i12 & 1) << 1);
        return (((long) i9) << 33) | ((long) i12) | (((long) i2) << 2) | (((long) i4) << (i13 + 15)) | (((long) i11) << (i13 + 46));
    }

    public static final boolean z(int i2, int i3) {
        return i2 == i3;
    }
}
