package Q;

import H1.i;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.lifecycle.InterfaceC0112e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p023j.C0163g;
import p023j.j;
import p023j.s;
import p023j.t;
import p024j0.C0190z;
import p024j0.X;
import p027k0.C0;
import p027k0.C0234w;
import p027k0.P;
import p028k1.w;
import p041q0.g;
import p041q0.h;
import p041q0.l;
import p041q0.o;
import p041q0.r;
import p045s0.B;
import p045s0.C;
import p045s0.C0325e;

/* JADX INFO: loaded from: classes.dex */
public final class e implements InterfaceC0112e, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0234w f1583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final T.e f1584e;
    public p034n0.d f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s f1585g = new s();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final t f1586h = new t();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f1587i = 100;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1588j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1589k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0163g f1590l = new C0163g();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final H1.b f1591m = i.a(1, 0, 6);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Handler f1592n = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public s f1593o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f1594p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final s f1595q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C0 f1596r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1597s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final H0.a f1598t;

    public e(C0234w c0234w, T.e eVar) {
        this.f1583d = c0234w;
        this.f1584e = eVar;
        s sVar = j.f2967a;
        w1.i.c(sVar, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f1593o = sVar;
        this.f1595q = new s();
        l lVarA = c0234w.getSemanticsOwner().a();
        w1.i.c(sVar, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f1596r = new C0(lVarA, sVar);
        this.f1598t = new H0.a(2, this);
    }

    @Override // androidx.lifecycle.InterfaceC0112e
    public final void b(androidx.lifecycle.t tVar) {
        l(this.f1583d.getSemanticsOwner().a());
        h();
        this.f = null;
    }

    @Override // androidx.lifecycle.InterfaceC0112e
    public final void c(androidx.lifecycle.t tVar) {
        this.f = (p034n0.d) this.f1584e.d();
        k(this.f1583d.getSemanticsOwner().a());
        h();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0060 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0069 A[Catch: all -> 0x0076, TryCatch #1 {all -> 0x0076, blocks: (B:24:0x0054, B:27:0x0061, B:29:0x0069, B:31:0x0072, B:34:0x007a, B:36:0x007e, B:37:0x0087, B:23:0x004a), top: B:45:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0072 A[Catch: all -> 0x0076, TryCatch #1 {all -> 0x0076, blocks: (B:24:0x0054, B:27:0x0061, B:29:0x0069, B:31:0x0072, B:34:0x007a, B:36:0x007e, B:37:0x0087, B:23:0x004a), top: B:45:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:36:0x007e A[Catch: all -> 0x0076, TryCatch #1 {all -> 0x0076, blocks: (B:24:0x0054, B:27:0x0061, B:29:0x0069, B:31:0x0072, B:34:0x007a, B:36:0x007e, B:37:0x0087, B:23:0x004a), top: B:45:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:39:0x009a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0098 -> B:24:0x0054). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(p1.c r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof Q.d
            if (r0 == 0) goto L13
            r0 = r9
            Q.d r0 = (Q.d) r0
            int r1 = r0.f1582k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1582k = r1
            goto L18
        L13:
            Q.d r0 = new Q.d
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f1580i
            o1.a r1 = o1.a.f4158d
            int r2 = r0.f1582k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L47
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            H1.a r8 = r0.f1579h
            Q.e r2 = r0.f1578g
            p000a.a.V(r9)     // Catch: java.lang.Throwable -> L31
            r7 = r2
            r2 = r8
            r8 = r7
            goto L54
        L31:
            r8 = move-exception
            goto La3
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3c:
            H1.a r8 = r0.f1579h
            Q.e r2 = r0.f1578g
            p000a.a.V(r9)     // Catch: java.lang.Throwable -> L31
            r7 = r2
            r2 = r8
            r8 = r7
            goto L61
        L47:
            p000a.a.V(r9)
            H1.b r9 = r8.f1591m     // Catch: java.lang.Throwable -> L76
            r9.getClass()     // Catch: java.lang.Throwable -> L76
            H1.a r2 = new H1.a     // Catch: java.lang.Throwable -> L76
            r2.<init>(r9)     // Catch: java.lang.Throwable -> L76
        L54:
            r0.f1578g = r8     // Catch: java.lang.Throwable -> L76
            r0.f1579h = r2     // Catch: java.lang.Throwable -> L76
            r0.f1582k = r4     // Catch: java.lang.Throwable -> L76
            java.lang.Object r9 = r2.b(r0)     // Catch: java.lang.Throwable -> L76
            if (r9 != r1) goto L61
            return r1
        L61:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L76
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L76
            if (r9 == 0) goto L9b
            r2.c()     // Catch: java.lang.Throwable -> L76
            boolean r9 = r8.g()     // Catch: java.lang.Throwable -> L76
            if (r9 == 0) goto L7a
            r8.h()     // Catch: java.lang.Throwable -> L76
            goto L7a
        L76:
            r9 = move-exception
            r2 = r8
            r8 = r9
            goto La3
        L7a:
            boolean r9 = r8.f1597s     // Catch: java.lang.Throwable -> L76
            if (r9 != 0) goto L87
            r8.f1597s = r4     // Catch: java.lang.Throwable -> L76
            android.os.Handler r9 = r8.f1592n     // Catch: java.lang.Throwable -> L76
            H0.a r5 = r8.f1598t     // Catch: java.lang.Throwable -> L76
            r9.post(r5)     // Catch: java.lang.Throwable -> L76
        L87:
            j.g r9 = r8.f1590l     // Catch: java.lang.Throwable -> L76
            r9.clear()     // Catch: java.lang.Throwable -> L76
            long r5 = r8.f1587i     // Catch: java.lang.Throwable -> L76
            r0.f1578g = r8     // Catch: java.lang.Throwable -> L76
            r0.f1579h = r2     // Catch: java.lang.Throwable -> L76
            r0.f1582k = r3     // Catch: java.lang.Throwable -> L76
            java.lang.Object r9 = F1.AbstractC0077y.d(r5, r0)     // Catch: java.lang.Throwable -> L76
            if (r9 != r1) goto L54
            return r1
        L9b:
            j.g r8 = r8.f1590l
            r8.clear()
            j1.l r8 = p025j1.l.f3281a
            return r8
        La3:
            j.g r9 = r2.f1590l
            r9.clear()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Q.e.e(p1.c):java.lang.Object");
    }

    public final s f() {
        if (this.f1589k) {
            this.f1589k = false;
            this.f1593o = P.h(this.f1583d.getSemanticsOwner());
            this.f1594p = System.currentTimeMillis();
        }
        return this.f1593o;
    }

    public final boolean g() {
        return this.f != null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x006a A[LOOP:0: B:10:0x0029->B:21:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x006e A[EDGE_INSN: B:68:0x006e->B:22:0x006e BREAK  A[LOOP:0: B:10:0x0029->B:21:0x006a], SYNTHETIC] */
    public final void h() {
        String str;
        p034n0.d dVar = this.f;
        if (dVar == null) {
            return;
        }
        s sVar = this.f1585g;
        int i2 = sVar.f2989e;
        ContentCaptureSession contentCaptureSession = dVar.f4087a;
        char c2 = 7;
        int i3 = 0;
        View view = dVar.f4088b;
        if (i2 != 0) {
            ArrayList arrayList = new ArrayList();
            Object[] objArr = sVar.f2987c;
            long[] jArr = sVar.f2985a;
            int length = jArr.length - 2;
            str = "TREAT_AS_VIEW_TREE_APPEARED";
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j2 = jArr[i4];
                    if ((((~j2) << c2) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        for (int i6 = 0; i6 < i5; i6++) {
                            if ((j2 & 255) < 128) {
                                arrayList.add((p034n0.i) objArr[(i4 << 3) + i6]);
                            }
                            j2 >>= 8;
                        }
                        if (i5 != 8) {
                            break;
                        }
                        if (i4 != length) {
                            break;
                        }
                        i4++;
                        c2 = 7;
                    } else if (i4 != length) {
                        break;
                        break;
                    } else {
                        i4++;
                        c2 = 7;
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                arrayList2.add(((p034n0.i) arrayList.get(i7)).f4089a);
            }
            if (Build.VERSION.SDK_INT >= 34) {
                p034n0.c.a(contentCaptureSession, arrayList2);
            } else {
                ViewStructure viewStructureB = p034n0.b.b(contentCaptureSession, view);
                p034n0.a.a(viewStructureB).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                p034n0.b.d(contentCaptureSession, viewStructureB);
                for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                    p034n0.b.d(contentCaptureSession, (ViewStructure) arrayList2.get(i8));
                }
                ViewStructure viewStructureB2 = p034n0.b.b(contentCaptureSession, view);
                p034n0.a.a(viewStructureB2).putBoolean(str, true);
                p034n0.b.d(contentCaptureSession, viewStructureB2);
            }
            sVar.a();
        } else {
            str = "TREAT_AS_VIEW_TREE_APPEARED";
        }
        t tVar = this.f1586h;
        if (tVar.f2993d != 0) {
            ArrayList arrayList3 = new ArrayList();
            int[] iArr = tVar.f2991b;
            long[] jArr2 = tVar.f2990a;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i9 = 0;
                while (true) {
                    long j3 = jArr2[i9];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i10 = 8 - ((~(i9 - length2)) >>> 31);
                        for (int i11 = 0; i11 < i10; i11++) {
                            if ((j3 & 255) < 128) {
                                arrayList3.add(Integer.valueOf(iArr[(i9 << 3) + i11]));
                            }
                            j3 >>= 8;
                        }
                        if (i10 != 8) {
                            break;
                        }
                    }
                    if (i9 == length2) {
                        break;
                    } else {
                        i9++;
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int size2 = arrayList3.size();
            for (int i12 = 0; i12 < size2; i12++) {
                arrayList4.add(Long.valueOf(((Number) arrayList3.get(i12)).intValue()));
            }
            long[] jArr3 = new long[arrayList4.size()];
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                jArr3[i3] = ((Number) it.next()).longValue();
                i3++;
            }
            if (Build.VERSION.SDK_INT >= 34) {
                p034n0.b.f(contentCaptureSession, p034n0.e.a(view), jArr3);
            } else {
                ViewStructure viewStructureB3 = p034n0.b.b(contentCaptureSession, view);
                p034n0.a.a(viewStructureB3).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                p034n0.b.d(contentCaptureSession, viewStructureB3);
                p034n0.b.f(contentCaptureSession, p034n0.e.a(view), jArr3);
                ViewStructure viewStructureB4 = p034n0.b.b(contentCaptureSession, view);
                p034n0.a.a(viewStructureB4).putBoolean(str, true);
                p034n0.b.d(contentCaptureSession, viewStructureB4);
            }
            tVar.b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0091 A[LOOP:1: B:14:0x0044->B:29:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x0094 A[EDGE_INSN: B:48:0x0094->B:30:0x0094 BREAK  A[LOOP:1: B:14:0x0044->B:29:0x0091], SYNTHETIC] */
    public final void i(l lVar, C0 c2) {
        List listH = l.h(lVar, true, 4);
        int size = listH.size();
        for (int i2 = 0; i2 < size; i2++) {
            l lVar2 = (l) listH.get(i2);
            if (f().b(lVar2.f4552g) && !c2.f3305b.c(lVar2.f4552g)) {
                k(lVar2);
            }
        }
        s sVar = this.f1595q;
        int[] iArr = sVar.f2986b;
        long[] jArr = sVar.f2985a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j2 = jArr[i3];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j2) < 128) {
                            int i6 = iArr[(i3 << 3) + i5];
                            if (!f().b(i6)) {
                                s sVar2 = this.f1585g;
                                if (sVar2.c(i6)) {
                                    sVar2.g(i6);
                                } else {
                                    this.f1586h.a(i6);
                                }
                            }
                        }
                        j2 >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 != length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        List listH2 = l.h(lVar, true, 4);
        int size2 = listH2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            l lVar3 = (l) listH2.get(i7);
            if (f().b(lVar3.f4552g)) {
                int i8 = lVar3.f4552g;
                if (sVar.b(i8)) {
                    Object objE = sVar.e(i8);
                    if (objE == null) {
                        p000a.a.U("node not present in pruned tree before this change");
                        throw null;
                    }
                    i(lVar3, (C0) objE);
                } else {
                    continue;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a5 A[LOOP:1: B:18:0x0058->B:36:0x00a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a0 A[EDGE_INSN: B:53:0x00a0->B:34:0x00a0 BREAK  A[LOOP:1: B:18:0x0058->B:36:0x00a5], SYNTHETIC] */
    public final void j(l lVar, C0 c2) {
        t tVar = new t();
        List listH = l.h(lVar, true, 4);
        int size = listH.size();
        int i2 = 0;
        while (true) {
            H1.b bVar = this.f1591m;
            p025j1.l lVar2 = p025j1.l.f3281a;
            C0163g c0163g = this.f1590l;
            C0190z c0190z = lVar.f4549c;
            if (i2 >= size) {
                t tVar2 = c2.f3305b;
                int[] iArr = tVar2.f2991b;
                long[] jArr = tVar2.f2990a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            int i4 = 8;
                            int i5 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i6 = 0; i6 < i5; i6++) {
                                if ((j2 & 255) < 128) {
                                    if (!tVar.c(iArr[(i3 << 3) + i6])) {
                                        if (c0163g.add(c0190z)) {
                                            bVar.x(lVar2);
                                            return;
                                        }
                                        return;
                                    }
                                    i4 = 8;
                                }
                                j2 >>= i4;
                            }
                            if (i5 != i4) {
                                break;
                            } else if (i3 != length) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                List listH2 = l.h(lVar, true, 4);
                int size2 = listH2.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    l lVar3 = (l) listH2.get(i7);
                    if (f().b(lVar3.f4552g)) {
                        Object objE = this.f1595q.e(lVar3.f4552g);
                        if (objE == null) {
                            p000a.a.U("node not present in pruned tree before this change");
                            throw null;
                        }
                        j(lVar3, (C0) objE);
                    }
                }
                return;
            }
            l lVar4 = (l) listH.get(i2);
            if (f().b(lVar4.f4552g)) {
                t tVar3 = c2.f3305b;
                int i8 = lVar4.f4552g;
                if (!tVar3.c(i8)) {
                    if (c0163g.add(c0190z)) {
                        bVar.x(lVar2);
                        return;
                    }
                    return;
                }
                tVar.a(i8);
            }
            i2++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0096 A[PHI: r8
  0x0096: PHI (r8v6 android.view.autofill.AutofillId) = (r8v5 android.view.autofill.AutofillId), (r8v51 android.view.autofill.AutofillId) binds: [B:36:0x0083, B:38:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00da  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:66:0x0103  */
    /* JADX WARN: Code duplicated, block: B:69:0x0108  */
    /* JADX WARN: Code duplicated, block: B:72:0x0117  */
    /* JADX WARN: Code duplicated, block: B:80:0x012d  */
    /* JADX WARN: Code duplicated, block: B:88:0x015f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0162  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void k(l lVar) {
        v1.c cVar;
        int iNumberOfTrailingZeros;
        ViewStructure viewStructureC;
        p034n0.i iVar;
        r rVar;
        h hVar;
        LinkedHashMap linkedHashMap;
        Bundle bundleA;
        Object obj;
        String str;
        Object obj2;
        List list;
        Object obj3;
        C0325e c0325e;
        Object obj4;
        List list2;
        Object obj5;
        p041q0.e eVar;
        C cJ;
        l lVarJ;
        U.d dVarN;
        X xC;
        X x2;
        String strS;
        v1.c cVar2;
        if (g()) {
            h hVar2 = lVar.f4550d;
            r rVar2 = o.f4590v;
            LinkedHashMap linkedHashMap2 = hVar2.f4542d;
            Object obj6 = linkedHashMap2.get(rVar2);
            p034n0.i iVar2 = null;
            iVar2 = null;
            iVar2 = null;
            if (obj6 == null) {
                obj6 = null;
            }
            Boolean bool = (Boolean) obj6;
            int i2 = 1;
            if (this.f1588j == 1 && w1.i.a(bool, Boolean.TRUE)) {
                Object obj7 = linkedHashMap2.get(g.f4526j);
                if (obj7 == null) {
                    obj7 = null;
                }
                p041q0.a aVar = (p041q0.a) obj7;
                if (aVar != null && (cVar2 = (v1.c) aVar.f4508b) != null) {
                }
            } else if (this.f1588j == 2 && w1.i.a(bool, Boolean.FALSE)) {
                Object obj8 = linkedHashMap2.get(g.f4526j);
                if (obj8 == null) {
                    obj8 = null;
                }
                p041q0.a aVar2 = (p041q0.a) obj8;
                if (aVar2 != null && (cVar = (v1.c) aVar2.f4508b) != null) {
                }
            }
            p034n0.d dVar = this.f;
            int i3 = lVar.f4552g;
            if (dVar != null) {
                AutofillId autofillIdA = p034n0.e.a(this.f1583d);
                l lVarJ2 = lVar.j();
                ContentCaptureSession contentCaptureSession = dVar.f4087a;
                if (lVarJ2 != null) {
                    autofillIdA = p034n0.b.a(contentCaptureSession, p034n0.e.a(dVar.f4088b), lVarJ2.f4552g);
                    if (autofillIdA != null) {
                        viewStructureC = p034n0.b.c(contentCaptureSession, autofillIdA, i3);
                        iVar = new p034n0.i(viewStructureC);
                        rVar = o.f4566A;
                        hVar = lVar.f4550d;
                        linkedHashMap = hVar.f4542d;
                        if (!linkedHashMap.containsKey(rVar)) {
                            bundleA = p034n0.h.a(viewStructureC);
                            if (bundleA != null) {
                                bundleA.putLong("android.view.contentcapture.EventTimestamp", this.f1594p);
                            }
                            obj = linkedHashMap.get(o.f4587s);
                            if (obj == null) {
                                obj = null;
                            }
                            str = (String) obj;
                            if (str != null) {
                                viewStructureC.setId(i3, null, null, str);
                            }
                            obj2 = linkedHashMap.get(o.f4588t);
                            if (obj2 == null) {
                                obj2 = null;
                            }
                            list = (List) obj2;
                            if (list != null) {
                                p034n0.h.b(viewStructureC, "android.widget.TextView");
                                p034n0.h.e(viewStructureC, w.z(list, "\n"));
                            }
                            obj3 = linkedHashMap.get(o.f4591w);
                            if (obj3 == null) {
                                obj3 = null;
                            }
                            c0325e = (C0325e) obj3;
                            if (c0325e != null) {
                                p034n0.h.b(viewStructureC, "android.widget.EditText");
                                p034n0.h.e(viewStructureC, c0325e);
                            }
                            obj4 = linkedHashMap.get(o.f4570a);
                            if (obj4 == null) {
                                obj4 = null;
                            }
                            list2 = (List) obj4;
                            if (list2 != null) {
                                p034n0.h.c(viewStructureC, w.z(list2, "\n"));
                            }
                            obj5 = linkedHashMap.get(o.f4586r);
                            if (obj5 == null) {
                                obj5 = null;
                            }
                            eVar = (p041q0.e) obj5;
                            if (eVar != null && (strS = P.s(eVar.f4514a)) != null) {
                                p034n0.h.b(viewStructureC, strS);
                            }
                            cJ = P.j(hVar);
                            if (cJ != null) {
                                B b2 = cJ.f4712a;
                                float fC = E0.l.c(b2.f4704b.f4725a.f4865b);
                                E0.b bVar = b2.f4708g;
                                p034n0.h.f(viewStructureC, bVar.C() * bVar.c() * fC, 0, 0, 0);
                            }
                            lVarJ = lVar.j();
                            dVarN = U.d.f1682e;
                            if (lVarJ != null && (xC = lVar.c()) != null) {
                                x2 = xC.C0().f1557p ? xC : null;
                                if (x2 != null) {
                                    dVarN = p000a.a.J(lVarJ.f4547a, 8).N(x2, true);
                                }
                            }
                            p034n0.h.d(viewStructureC, (int) dVarN.f1683a, (int) dVarN.f1684b, 0, 0, (int) dVarN.c(), (int) dVarN.b());
                            iVar2 = iVar;
                        }
                    }
                } else {
                    viewStructureC = p034n0.b.c(contentCaptureSession, autofillIdA, i3);
                    iVar = new p034n0.i(viewStructureC);
                    rVar = o.f4566A;
                    hVar = lVar.f4550d;
                    linkedHashMap = hVar.f4542d;
                    if (!linkedHashMap.containsKey(rVar)) {
                        bundleA = p034n0.h.a(viewStructureC);
                        if (bundleA != null) {
                            bundleA.putLong("android.view.contentcapture.EventTimestamp", this.f1594p);
                        }
                        obj = linkedHashMap.get(o.f4587s);
                        if (obj == null) {
                            obj = null;
                        }
                        str = (String) obj;
                        if (str != null) {
                            viewStructureC.setId(i3, null, null, str);
                        }
                        obj2 = linkedHashMap.get(o.f4588t);
                        if (obj2 == null) {
                            obj2 = null;
                        }
                        list = (List) obj2;
                        if (list != null) {
                            p034n0.h.b(viewStructureC, "android.widget.TextView");
                            p034n0.h.e(viewStructureC, w.z(list, "\n"));
                        }
                        obj3 = linkedHashMap.get(o.f4591w);
                        if (obj3 == null) {
                            obj3 = null;
                        }
                        c0325e = (C0325e) obj3;
                        if (c0325e != null) {
                            p034n0.h.b(viewStructureC, "android.widget.EditText");
                            p034n0.h.e(viewStructureC, c0325e);
                        }
                        obj4 = linkedHashMap.get(o.f4570a);
                        if (obj4 == null) {
                            obj4 = null;
                        }
                        list2 = (List) obj4;
                        if (list2 != null) {
                            p034n0.h.c(viewStructureC, w.z(list2, "\n"));
                        }
                        obj5 = linkedHashMap.get(o.f4586r);
                        if (obj5 == null) {
                            obj5 = null;
                        }
                        eVar = (p041q0.e) obj5;
                        if (eVar != null) {
                            p034n0.h.b(viewStructureC, strS);
                        }
                        cJ = P.j(hVar);
                        if (cJ != null) {
                            B b3 = cJ.f4712a;
                            float fC2 = E0.l.c(b3.f4704b.f4725a.f4865b);
                            E0.b bVar2 = b3.f4708g;
                            p034n0.h.f(viewStructureC, bVar2.C() * bVar2.c() * fC2, 0, 0, 0);
                        }
                        lVarJ = lVar.j();
                        dVarN = U.d.f1682e;
                        if (lVarJ != null) {
                            if (xC.C0().f1557p) {
                            }
                            if (x2 != null) {
                                dVarN = p000a.a.J(lVarJ.f4547a, 8).N(x2, true);
                            }
                        }
                        p034n0.h.d(viewStructureC, (int) dVarN.f1683a, (int) dVarN.f1684b, 0, 0, (int) dVarN.c(), (int) dVarN.b());
                        iVar2 = iVar;
                    }
                }
            }
            if (iVar2 != null) {
                t tVar = this.f1586h;
                if (tVar.c(i3)) {
                    int iHashCode = Integer.hashCode(i3) * (-862048943);
                    int i4 = iHashCode ^ (iHashCode << 16);
                    int i5 = i4 & 127;
                    int i6 = tVar.f2992c;
                    int i7 = (i4 >>> 7) & i6;
                    int i8 = 0;
                    loop0: while (true) {
                        long[] jArr = tVar.f2990a;
                        int i9 = i7 >> 3;
                        int i10 = (i7 & 7) << 3;
                        long j2 = (((-i10) >> 63) & (jArr[i9 + i2] << (64 - i10))) | (jArr[i9] >>> i10);
                        long j3 = (((long) i5) * 72340172838076673L) ^ j2;
                        for (long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                            iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j4) >> 3) + i7) & i6;
                            if (tVar.f2991b[iNumberOfTrailingZeros] == i3) {
                                break loop0;
                            }
                        }
                        if ((j2 & ((~j2) << 6) & (-9187201950435737472L)) != 0) {
                            iNumberOfTrailingZeros = -1;
                            break;
                        } else {
                            i8 += 8;
                            i7 = (i7 + i8) & i6;
                            i2 = 1;
                        }
                    }
                    if (iNumberOfTrailingZeros >= 0) {
                        tVar.f(iNumberOfTrailingZeros);
                    }
                } else {
                    this.f1585g.h(i3, iVar2);
                }
            }
            List listH = l.h(lVar, true, 4);
            int size = listH.size();
            for (int i11 = 0; i11 < size; i11++) {
                k((l) listH.get(i11));
            }
        }
    }

    public final void l(l lVar) {
        if (g()) {
            int i2 = lVar.f4552g;
            s sVar = this.f1585g;
            if (sVar.c(i2)) {
                sVar.g(i2);
            } else {
                this.f1586h.a(i2);
            }
            List listH = l.h(lVar, true, 4);
            int size = listH.size();
            for (int i3 = 0; i3 < size; i3++) {
                l((l) listH.get(i3));
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f1592n.removeCallbacks(this.f1598t);
        this.f = null;
    }
}
