package p032m1;

import C.C0024m;
import E0.c;
import O.j;
import O.o;
import java.io.Closeable;
import o1.a;
import p010d0.D;
import p025j1.l;
import p028k1.t;
import p033n.i0;
import p033n.n0;
import p038p.L;
import p041q0.h;
import p041q0.r;
import p045s0.C0321a;
import p045s0.F;
import p050v.i;
import p055x0.d;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static C0321a a(String str, F f, long j2, c cVar, d dVar, int i2) {
        t tVar = t.f3712d;
        return new C0321a(new A0.d(str, f, tVar, tVar, dVar, cVar), i2, false, j2);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0049  */
    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0034 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:22:0x0053
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(p010d0.B r8, p1.a r9) {
        /*
            boolean r0 = r9 instanceof p036o.d
            if (r0 == 0) goto L13
            r0 = r9
            o.d r0 = (p036o.d) r0
            int r1 = r0.f4118i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4118i = r1
            goto L18
        L13:
            o.d r0 = new o.d
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f4117h
            o1.a r1 = o1.a.f4158d
            int r2 = r0.f4118i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            d0.B r8 = r0.f4116g
            p000a.a.V(r9)
            goto L41
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            p000a.a.V(r9)
        L34:
            r0.f4116g = r8
            r0.f4118i = r3
            d0.j r9 = p010d0.j.f2450e
            java.lang.Object r9 = r8.b(r9, r0)
            if (r9 != r1) goto L41
            goto L6e
        L41:
            d0.i r9 = (p010d0.i) r9
            int r2 = r9.f2447c
            r2 = r2 & 66
            if (r2 == 0) goto L34
            java.lang.Object r9 = r9.f2445a
            int r2 = r9.size()
            r4 = 0
            r5 = r4
        L51:
            if (r5 >= r2) goto L6a
            java.lang.Object r6 = r9.get(r5)
            d0.s r6 = (p010d0.s) r6
            boolean r7 = r6.b()
            if (r7 != 0) goto L34
            boolean r7 = r6.f2466h
            if (r7 != 0) goto L34
            boolean r6 = r6.f2463d
            if (r6 == 0) goto L34
            int r5 = r5 + 1
            goto L51
        L6a:
            java.lang.Object r1 = r9.get(r4)
        L6e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p032m1.b.b(d0.B, p1.a):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x006f A[LOOP:0: B:22:0x0062->B:26:0x006f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x004c A[EDGE_INSN: B:31:0x004c->B:18:0x004c BREAK  A[LOOP:0: B:22:0x0062->B:26:0x006f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0056 -> B:21:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(p010d0.B r7, p1.a r8) {
        /*
            boolean r0 = r8 instanceof p038p.K
            if (r0 == 0) goto L13
            r0 = r8
            p.K r0 = (p038p.K) r0
            int r1 = r0.f4229i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4229i = r1
            goto L18
        L13:
            p.K r0 = new p.K
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f4228h
            o1.a r1 = o1.a.f4158d
            int r2 = r0.f4229i
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            d0.B r7 = r0.f4227g
            p000a.a.V(r8)
            goto L59
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            p000a.a.V(r8)
            d0.D r8 = r7.f2411h
            d0.i r8 = r8.f2419v
            java.lang.Object r8 = r8.f2445a
            int r2 = r8.size()
            r5 = r4
        L40:
            if (r5 >= r2) goto L75
            java.lang.Object r6 = r8.get(r5)
            d0.s r6 = (p010d0.s) r6
            boolean r6 = r6.f2463d
            if (r6 == 0) goto L72
        L4c:
            d0.j r8 = p010d0.j.f
            r0.f4227g = r7
            r0.f4229i = r3
            java.lang.Object r8 = r7.b(r8, r0)
            if (r8 != r1) goto L59
            return r1
        L59:
            d0.i r8 = (p010d0.i) r8
            java.lang.Object r8 = r8.f2445a
            int r2 = r8.size()
            r5 = r4
        L62:
            if (r5 >= r2) goto L75
            java.lang.Object r6 = r8.get(r5)
            d0.s r6 = (p010d0.s) r6
            boolean r6 = r6.f2463d
            if (r6 == 0) goto L6f
            goto L4c
        L6f:
            int r5 = r5 + 1
            goto L62
        L72:
            int r5 = r5 + 1
            goto L40
        L75:
            j1.l r7 = p025j1.l.f3281a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p032m1.b.c(d0.B, p1.a):java.lang.Object");
    }

    public static final Object d(D d2, e eVar, p035n1.d dVar) {
        Object objV0 = d2.v0(new L(dVar.w(), eVar, null), dVar);
        return objV0 == a.f4158d ? objV0 : l.f3281a;
    }

    public static final void e(Closeable closeable, Throwable th) {
        if (th == null) {
            closeable.close();
            return;
        }
        try {
            closeable.close();
        } catch (Throwable th2) {
            p004b0.c.m(th, th2);
        }
    }

    public static int f(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static final boolean g(int i2, int i3) {
        return i2 == i3;
    }

    public static final long h(long j2, boolean z2, int i2, float f) {
        int iH = ((z2 || p000a.a.n(i2, 2)) && E0.a.d(j2)) ? E0.a.h(j2) : Integer.MAX_VALUE;
        if (E0.a.j(j2) != iH) {
            iH = p004b0.c.s(i.c(f), E0.a.j(j2), iH);
        }
        int iG = E0.a.g(j2);
        int iMin = Math.min(0, 262142);
        int iMin2 = iH == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(iH, 262142);
        int iJ = p004b0.c.j(iMin2 == Integer.MAX_VALUE ? iMin : iMin2);
        return p004b0.c.a(iMin, iMin2, Math.min(iJ, 0), iG != Integer.MAX_VALUE ? Math.min(iJ, iG) : Integer.MAX_VALUE);
    }

    public static final Object i(h hVar, r rVar) {
        Object obj = hVar.f4542d.get(rVar);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    public static boolean j(int i2) {
        int type = Character.getType(i2);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final n0 k(C.r rVar) {
        Object[] objArr = new Object[0];
        I1.i iVar = n0.f4018i;
        boolean zD = rVar.d(0);
        Object objH = rVar.H();
        if (zD || objH == C0024m.f475a) {
            objH = new i0(0);
            rVar.Y(objH);
        }
        return (n0) p004b0.c.N(objArr, iVar, (v1.a) objH, rVar, 0, 4);
    }

    public static o l(o oVar, n0 n0Var) {
        return oVar.d(new j(new androidx.compose.foundation.e(n0Var, false, null, true)));
    }
}
