package I1;

import F1.AbstractC0054a;
import F1.AbstractC0077y;
import F1.f0;
import F1.l0;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final K1.u f1198a = new K1.u("NO_VALUE", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final K1.u f1199b = new K1.u("NONE", 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final K1.u f1200c = new K1.u("PENDING", 0);

    public static final void a(Object[] objArr, long j2, Object obj) {
        objArr[((int) j2) & (objArr.length - 1)] = obj;
    }

    public static final InterfaceC0084e b(InterfaceC0084e interfaceC0084e) {
        if (interfaceC0084e instanceof E) {
            return interfaceC0084e;
        }
        if (!(interfaceC0084e instanceof C0083d)) {
            return new C0083d(interfaceC0084e);
        }
        ((C0083d) interfaceC0084e).getClass();
        return interfaceC0084e;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0069 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0075 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x002f, B:24:0x0059, B:28:0x006d, B:30:0x0075, B:20:0x0048, B:23:0x004f), top: B:49:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x008c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0087 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(I1.InterfaceC0085f r7, H1.n r8, boolean r9, p1.c r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof I1.C0086g
            if (r0 == 0) goto L13
            r0 = r10
            I1.g r0 = (I1.C0086g) r0
            int r1 = r0.f1142l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1142l = r1
            goto L18
        L13:
            I1.g r0 = new I1.g
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f1141k
            o1.a r1 = o1.a.f4158d
            int r2 = r0.f1142l
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4c
            if (r2 == r5) goto L40
            if (r2 != r4) goto L38
            boolean r9 = r0.f1140j
            H1.a r7 = r0.f1139i
            H1.p r8 = r0.f1138h
            I1.f r2 = r0.f1137g
            p000a.a.V(r10)     // Catch: java.lang.Throwable -> L36
        L32:
            r6 = r2
            r2 = r7
            r7 = r6
            goto L59
        L36:
            r7 = move-exception
            goto L92
        L38:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L40:
            boolean r9 = r0.f1140j
            H1.a r7 = r0.f1139i
            H1.p r8 = r0.f1138h
            I1.f r2 = r0.f1137g
            p000a.a.V(r10)     // Catch: java.lang.Throwable -> L36
            goto L6d
        L4c:
            p000a.a.V(r10)
            H1.b r10 = r8.f1029g     // Catch: java.lang.Throwable -> L36
            r10.getClass()     // Catch: java.lang.Throwable -> L36
            H1.a r2 = new H1.a     // Catch: java.lang.Throwable -> L36
            r2.<init>(r10)     // Catch: java.lang.Throwable -> L36
        L59:
            r0.f1137g = r7     // Catch: java.lang.Throwable -> L36
            r0.f1138h = r8     // Catch: java.lang.Throwable -> L36
            r0.f1139i = r2     // Catch: java.lang.Throwable -> L36
            r0.f1140j = r9     // Catch: java.lang.Throwable -> L36
            r0.f1142l = r5     // Catch: java.lang.Throwable -> L36
            java.lang.Object r10 = r2.b(r0)     // Catch: java.lang.Throwable -> L36
            if (r10 != r1) goto L6a
            return r1
        L6a:
            r6 = r2
            r2 = r7
            r7 = r6
        L6d:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L36
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L36
            if (r10 == 0) goto L8a
            java.lang.Object r10 = r7.c()     // Catch: java.lang.Throwable -> L36
            r0.f1137g = r2     // Catch: java.lang.Throwable -> L36
            r0.f1138h = r8     // Catch: java.lang.Throwable -> L36
            r0.f1139i = r7     // Catch: java.lang.Throwable -> L36
            r0.f1140j = r9     // Catch: java.lang.Throwable -> L36
            r0.f1142l = r4     // Catch: java.lang.Throwable -> L36
            java.lang.Object r10 = r2.a(r10, r0)     // Catch: java.lang.Throwable -> L36
            if (r10 != r1) goto L32
            return r1
        L8a:
            if (r9 == 0) goto L8f
            r8.a(r3)
        L8f:
            j1.l r7 = p025j1.l.f3281a
            return r7
        L92:
            throw r7     // Catch: java.lang.Throwable -> L93
        L93:
            r10 = move-exception
            if (r9 == 0) goto Lac
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto L9d
            r3 = r7
            java.util.concurrent.CancellationException r3 = (java.util.concurrent.CancellationException) r3
        L9d:
            if (r3 != 0) goto La9
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            r3.<init>(r9)
            r3.initCause(r7)
        La9:
            r8.a(r3)
        Lac:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.w.c(I1.f, H1.n, boolean, p1.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x007c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x0068, please report this as an issue */
    public static final Object d(InterfaceC0084e interfaceC0084e, v1.e eVar, p1.c cVar) throws Throwable {
        o oVar;
        v1.e eVar2;
        w1.t tVar;
        J1.a e2;
        n nVar;
        if (cVar instanceof o) {
            oVar = (o) cVar;
            int i2 = oVar.f1167k;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oVar.f1167k = i2 - Integer.MIN_VALUE;
            } else {
                oVar = new o(cVar);
            }
        } else {
            oVar = new o(cVar);
        }
        Object obj = oVar.f1166j;
        Object obj2 = o1.a.f4158d;
        int i3 = oVar.f1167k;
        Object obj3 = J1.c.f1234b;
        if (i3 == 0) {
            p000a.a.V(obj);
            w1.t tVar2 = new w1.t();
            tVar2.f5165d = obj3;
            n nVar2 = new n(eVar, tVar2);
            try {
                oVar.f1163g = eVar;
                oVar.f1164h = tVar2;
                oVar.f1165i = nVar2;
                oVar.f1167k = 1;
                if (interfaceC0084e.f(nVar2, oVar) != obj2) {
                    eVar2 = eVar;
                    tVar = tVar2;
                    obj2 = tVar.f5165d;
                    if (obj2 == obj3) {
                        throw new NoSuchElementException("Expected at least one element matching the predicate " + eVar2);
                    }
                }
            } catch (J1.a e3) {
                eVar2 = eVar;
                tVar = tVar2;
                e2 = e3;
                nVar = nVar2;
                if (e2.f1229d != nVar) {
                    throw e2;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            nVar = oVar.f1165i;
            tVar = oVar.f1164h;
            eVar2 = oVar.f1163g;
            try {
                p000a.a.V(obj);
            } catch (J1.a e4) {
                e2 = e4;
                if (e2.f1229d != nVar) {
                    throw e2;
                }
            }
            obj2 = tVar.f5165d;
            if (obj2 == obj3) {
                throw new NoSuchElementException("Expected at least one element matching the predicate " + eVar2);
            }
        }
        return obj2;
    }

    public static final s e(A0.i iVar, K1.d dVar, D d2, Float f) {
        H1.f.f1023b.getClass();
        H1.e eVar = H1.e.f1021a;
        i iVar2 = new i(iVar, 1, p035n1.j.f4096d);
        G g2 = new G(f);
        int i2 = d2.equals(z.f1206a) ? 1 : 4;
        r rVar = new r(d2, (InterfaceC0084e) iVar2.f1145e, g2, f, null);
        p035n1.i iVarF = AbstractC0077y.f(dVar.y(), (p035n1.i) iVar2.f, true);
        M1.d dVar2 = F1.E.f771a;
        if (iVarF != dVar2 && iVarF.k(p035n1.e.f4095d) == null) {
            iVarF = iVarF.t(dVar2);
        }
        if (i2 == 0) {
            throw null;
        }
        AbstractC0054a f0Var = i2 == 2 ? new f0(iVarF, rVar) : new l0(iVarF, true);
        f0Var.g0(i2, f0Var, rVar);
        return new s(g2);
    }
}
