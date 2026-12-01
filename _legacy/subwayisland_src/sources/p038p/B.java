package p038p;

import o1.a;
import p010d0.D;
import p010d0.i;
import p010d0.k;
import p010d0.r;
import p010d0.s;
import p1.c;
import w1.t;

/* JADX INFO: loaded from: classes.dex */
public abstract class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f4171a = ((float) 0.125d) / 18;

    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX WARN: Code duplicated, block: B:27:0x0082 A[LOOP:0: B:23:0x006e->B:27:0x0082, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x0086 A[EDGE_INSN: B:54:0x0086->B:29:0x0086 BREAK  A[LOOP:0: B:23:0x006e->B:27:0x0082], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x005f -> B:22:0x0064). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(p010d0.B r17, long r18, p1.c r20) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p038p.B.a(d0.B, long, p1.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.List] */
    public static final Object b(p010d0.B b2, long j2, c cVar) {
        C0307v c0307v;
        Object obj;
        s sVar;
        t tVar;
        if (cVar instanceof C0307v) {
            c0307v = (C0307v) cVar;
            int i2 = c0307v.f4408j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0307v.f4408j = i2 - Integer.MIN_VALUE;
            } else {
                c0307v = new C0307v(cVar);
            }
        } else {
            c0307v = new C0307v(cVar);
        }
        Object obj2 = c0307v.f4407i;
        Object obj3 = a.f4158d;
        int i3 = c0307v.f4408j;
        if (i3 == 0) {
            p000a.a.V(obj2);
            if (d(b2.f2411h.f2419v, j2)) {
                return null;
            }
            D d2 = b2.f2411h;
            ?? r2 = d2.f2419v.f2445a;
            int size = r2.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    obj = null;
                    break;
                }
                obj = r2.get(i4);
                if (r.a(((s) obj).f2460a, j2)) {
                    break;
                }
                i4++;
            }
            sVar = (s) obj;
            if (sVar == null) {
                return null;
            }
            t tVar2 = new t();
            t tVar3 = new t();
            tVar3.f5165d = sVar;
            d2.getClass();
            long jA = p000a.a.L(d2).f3268w.a();
            try {
                C0308w c0308w = new C0308w(tVar3, tVar2, null);
                c0307v.f4405g = sVar;
                c0307v.f4406h = tVar2;
                c0307v.f4408j = 1;
                if (b2.g(jA, c0308w, c0307v) == obj3) {
                    return obj3;
                }
                return null;
            } catch (k unused) {
                tVar = tVar2;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tVar = c0307v.f4406h;
            sVar = c0307v.f4405g;
            try {
                p000a.a.V(obj2);
                return null;
            } catch (k unused2) {
            }
        }
        s sVar2 = (s) tVar.f5165d;
        return sVar2 == null ? sVar : sVar2;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x004c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(p010d0.B r4, long r5, v1.c r7, p1.c r8) {
        /*
            boolean r0 = r8 instanceof p038p.A
            if (r0 == 0) goto L13
            r0 = r8
            p.A r0 = (p038p.A) r0
            int r1 = r0.f4169j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4169j = r1
            goto L18
        L13:
            p.A r0 = new p.A
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f4168i
            o1.a r1 = o1.a.f4158d
            int r2 = r0.f4169j
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            v1.c r4 = r0.f4167h
            d0.B r5 = r0.f4166g
            p000a.a.V(r8)
            r7 = r4
            r4 = r5
            goto L45
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            p000a.a.V(r8)
        L38:
            r0.f4166g = r4
            r0.f4167h = r7
            r0.f4169j = r3
            java.lang.Object r8 = a(r4, r5, r0)
            if (r8 != r1) goto L45
            return r1
        L45:
            d0.s r8 = (p010d0.s) r8
            if (r8 != 0) goto L4c
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L4c:
            boolean r5 = p010d0.q.c(r8)
            if (r5 == 0) goto L55
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L55:
            r7.j(r8)
            long r5 = r8.f2460a
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: p038p.B.c(d0.B, long, v1.c, p1.c):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.util.List] */
    public static final boolean d(i iVar, long j2) {
        Object obj;
        ?? r6 = iVar.f2445a;
        int size = r6.size();
        boolean z2 = false;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = r6.get(i2);
            if (r.a(((s) obj).f2460a, j2)) {
                break;
            }
            i2++;
        }
        s sVar = (s) obj;
        if (sVar != null && sVar.f2463d) {
            z2 = true;
        }
        return true ^ z2;
    }
}
