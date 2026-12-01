package K1;

import C.AbstractC0026n;
import F1.AbstractC0071s;
import F1.AbstractC0077y;
import F1.C0066m;
import F1.C0067n;
import F1.C0068o;
import F1.C0072t;
import F1.InterfaceC0073u;
import F1.M;
import F1.V;
import F1.n0;
import F1.o0;
import F1.r0;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f1300a = new u("NO_DECISION", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u f1301b = new u("CLOSED", 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f1302c = new u("UNDEFINED", 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f1303d = new u("REUSABLE_CLAIMED", 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u f1304e = new u("CONDITION_FALSE", 0);
    public static final u f = new u("NO_THREAD_ELEMENTS", 0);

    public static final C0068o a(v1.c cVar, Object obj, C0068o c0068o) throws IllegalAccessException, InvocationTargetException {
        try {
            cVar.j(obj);
        } catch (Throwable th) {
            if (c0068o == null || c0068o.getCause() == th) {
                return new C0068o("Exception in undelivered element handler for " + obj, th);
            }
            p004b0.c.m(c0068o, th);
        }
        return c0068o;
    }

    public static final Object b(s sVar, long j2, v1.e eVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            if (sVar.f >= j2 && !sVar.c()) {
                return sVar;
            }
            Object obj = c.f1306d.get(sVar);
            u uVar = f1301b;
            if (obj == uVar) {
                return uVar;
            }
            s sVar2 = (s) ((c) obj);
            if (sVar2 == null) {
                sVar2 = (s) eVar.g(Long.valueOf(sVar.f + 1), sVar);
                do {
                    atomicReferenceFieldUpdater = c.f1306d;
                    if (atomicReferenceFieldUpdater.compareAndSet(sVar, null, sVar2)) {
                        if (sVar.c()) {
                            sVar.d();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(sVar) == null);
            }
            sVar = sVar2;
        }
    }

    public static final s c(Object obj) {
        if (obj != f1301b) {
            return (s) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    public static final void d(Throwable th, p035n1.i iVar) throws IllegalAccessException, InvocationTargetException {
        Throwable runtimeException;
        Iterator it = e.f1309a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC0073u) it.next()).m(th, iVar);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    p004b0.c.m(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            p004b0.c.m(th, new f(iVar));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static final boolean e(Object obj) {
        return obj == f1301b;
    }

    public static final Object f(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void g(p035n1.i iVar, Object obj) {
        if (obj == f) {
            return;
        }
        if (!(obj instanceof y)) {
            Object objS = iVar.s(null, w.f1339g);
            w1.i.c(objS, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            AbstractC0026n.m(objS);
            throw null;
        }
        y yVar = (y) obj;
        n0[] n0VarArr = yVar.f1345b;
        int length = n0VarArr.length - 1;
        if (length < 0) {
            return;
        }
        n0 n0Var = n0VarArr[length];
        w1.i.b(null);
        Object obj2 = yVar.f1344a[length];
        throw null;
    }

    public static final void h(p035n1.d dVar, Object obj, v1.c cVar) {
        Object c0066m;
        if (!(dVar instanceof g)) {
            dVar.e(obj);
            return;
        }
        g gVar = (g) dVar;
        Throwable thA = p025j1.i.a(obj);
        if (thA == null) {
            c0066m = cVar != null ? new C0067n(obj, cVar) : obj;
        } else {
            c0066m = new C0066m(thA, false);
        }
        p1.c cVar2 = gVar.f1313h;
        cVar2.w();
        AbstractC0071s abstractC0071s = gVar.f1312g;
        if (abstractC0071s.g()) {
            gVar.f1314i = c0066m;
            gVar.f = 1;
            abstractC0071s.f(cVar2.w(), gVar);
            return;
        }
        M mA = o0.a();
        if (mA.w()) {
            gVar.f1314i = c0066m;
            gVar.f = 1;
            mA.q(gVar);
            return;
        }
        mA.u(true);
        try {
            V v2 = (V) cVar2.w().k(C0072t.f843e);
            if (v2 == null || v2.b()) {
                Object obj2 = gVar.f1315j;
                p035n1.i iVarW = cVar2.w();
                Object objM = m(iVarW, obj2);
                r0 r0VarU = objM != f ? AbstractC0077y.u(cVar2, iVarW, objM) : null;
                try {
                    cVar2.e(obj);
                    if (r0VarU == null || r0VarU.h0()) {
                        g(iVarW, objM);
                    }
                } catch (Throwable th) {
                    if (r0VarU == null || r0VarU.h0()) {
                        g(iVarW, objM);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionI = v2.i();
                gVar.b(c0066m, cancellationExceptionI);
                gVar.e(p000a.a.k(cancellationExceptionI));
            }
            while (mA.y()) {
            }
        } catch (Throwable th2) {
            try {
                gVar.g(th2, null);
            } finally {
                mA.h(true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0055  */
    /* JADX WARN: Code duplicated, block: B:28:0x0060  */
    /* JADX WARN: Code duplicated, block: B:30:0x0064  */
    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:0x0070 A[PHI: r18
  0x0070: PHI (r18v2 long) = (r18v1 long), (r18v4 long) binds: [B:29:0x0062, B:33:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x007a A[LOOP:0: B:24:0x0053->B:38:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0082  */
    /* JADX WARN: Code duplicated, block: B:42:0x0088  */
    /* JADX WARN: Code duplicated, block: B:57:0x0020 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0020 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0020 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0020 A[SYNTHETIC] */
    public static final long j(String str, long j2, long j3, long j4) {
        String property;
        int i2;
        long j5;
        long j6;
        Long lValueOf;
        Long l2;
        int iDigit;
        long j7;
        long j8;
        long j9;
        int i3 = v.f1338a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j2;
        }
        p028k1.w.o(10);
        int length = property.length();
        if (length != 0) {
            int i4 = 0;
            char cCharAt = property.charAt(0);
            long j10 = -9223372036854775807L;
            if (w1.i.f(cCharAt, 48) < 0) {
                if (length != 1) {
                    if (cCharAt == '+') {
                        i2 = 0;
                        i4 = 1;
                        j5 = 0;
                        j6 = -256204778801521550L;
                        while (true) {
                            if (i4 >= length) {
                                if (i2 != 0) {
                                    lValueOf = Long.valueOf(j5);
                                } else {
                                    lValueOf = Long.valueOf(-j5);
                                }
                                l2 = lValueOf;
                                break;
                            }
                            iDigit = Character.digit((int) property.charAt(i4), 10);
                            if (iDigit >= 0) {
                                if (j5 >= j6) {
                                    j7 = j5 * ((long) 10);
                                    j8 = iDigit;
                                    if (j7 < j10 + j8) {
                                        j5 = j7 - j8;
                                        i4++;
                                    }
                                } else if (j6 == -256204778801521550L) {
                                    j6 = j10 / ((long) 10);
                                    if (j5 >= j6) {
                                        j7 = j5 * ((long) 10);
                                        j8 = iDigit;
                                        if (j7 < j10 + j8) {
                                            j5 = j7 - j8;
                                            i4++;
                                        }
                                    }
                                }
                            }
                        }
                    } else if (cCharAt == '-') {
                        j10 = Long.MIN_VALUE;
                        i4 = 1;
                        i2 = i4;
                        j5 = 0;
                        j6 = -256204778801521550L;
                        while (true) {
                            if (i4 >= length) {
                                if (i2 != 0) {
                                    lValueOf = Long.valueOf(j5);
                                } else {
                                    lValueOf = Long.valueOf(-j5);
                                }
                                l2 = lValueOf;
                                break;
                            }
                            iDigit = Character.digit((int) property.charAt(i4), 10);
                            if (iDigit >= 0) {
                                if (j5 >= j6) {
                                    j7 = j5 * ((long) 10);
                                    j8 = iDigit;
                                    if (j7 < j10 + j8) {
                                        j5 = j7 - j8;
                                        i4++;
                                    }
                                } else if (j6 == -256204778801521550L) {
                                    j6 = j10 / ((long) 10);
                                    if (j5 >= j6) {
                                        j7 = j5 * ((long) 10);
                                        j8 = iDigit;
                                        if (j7 < j10 + j8) {
                                            j5 = j7 - j8;
                                            i4++;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        break;
                    }
                }
            } else {
                i2 = i4;
                j5 = 0;
                j6 = -256204778801521550L;
                while (true) {
                    if (i4 >= length) {
                        if (i2 != 0) {
                            lValueOf = Long.valueOf(j5);
                        } else {
                            lValueOf = Long.valueOf(-j5);
                        }
                        l2 = lValueOf;
                        break;
                    }
                    iDigit = Character.digit((int) property.charAt(i4), 10);
                    if (iDigit >= 0) {
                        if (j5 >= j6) {
                            j7 = j5 * ((long) 10);
                            j8 = iDigit;
                            if (j7 < j10 + j8) {
                                j5 = j7 - j8;
                                i4++;
                            }
                        } else if (j6 == -256204778801521550L) {
                            j6 = j10 / ((long) 10);
                            if (j5 >= j6) {
                                j7 = j5 * ((long) 10);
                                j8 = iDigit;
                                if (j7 < j10 + j8) {
                                    j5 = j7 - j8;
                                    i4++;
                                }
                            }
                        }
                    }
                }
            }
            l2 = null;
            break;
        } else {
            l2 = null;
            break;
        }
        if (l2 == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = l2.longValue();
        if (j3 <= jLongValue) {
            j9 = j4;
            if (jLongValue <= j9) {
                return jLongValue;
            }
        } else {
            j9 = j4;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j3 + ".." + j9 + ", but is '" + jLongValue + '\'').toString());
    }

    public static int k(String str, int i2, int i3, int i4, int i5) {
        if ((i5 & 4) != 0) {
            i3 = 1;
        }
        if ((i5 & 8) != 0) {
            i4 = Integer.MAX_VALUE;
        }
        return (int) j(str, i2, i3, i4);
    }

    public static final Object l(p035n1.i iVar) {
        Object objS = iVar.s(0, w.f);
        w1.i.b(objS);
        return objS;
    }

    public static final Object m(p035n1.i iVar, Object obj) {
        if (obj == null) {
            obj = l(iVar);
        }
        if (obj == 0) {
            return f;
        }
        if (obj instanceof Integer) {
            return iVar.s(new y(((Number) obj).intValue(), iVar), w.f1340h);
        }
        AbstractC0026n.m(obj);
        throw null;
    }
}
