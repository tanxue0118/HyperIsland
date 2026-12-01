package C;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class F0 extends p1.i implements v1.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f294i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public List f295j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p023j.D f296k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p023j.D f297l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p023j.D f298m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Set f299n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p023j.D f300o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f301p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public /* synthetic */ InterfaceC0007d0 f302q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ G0 f303r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F0(G0 g0, p035n1.d dVar) {
        super(3, dVar);
        this.f303r = g0;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0083 A[Catch: all -> 0x0029, LOOP:1: B:12:0x0041->B:23:0x0083, LOOP_END, TryCatch #0 {all -> 0x0029, blocks: (B:4:0x000b, B:6:0x0018, B:9:0x002c, B:12:0x0041, B:14:0x004c, B:16:0x0058, B:18:0x0062, B:19:0x0072, B:23:0x0083, B:24:0x008c, B:27:0x0099, B:29:0x00a8, B:31:0x00b4, B:33:0x00be, B:34:0x00c8, B:38:0x00d4, B:39:0x00d7, B:42:0x00e7, B:44:0x00f6, B:46:0x0102, B:48:0x010c, B:49:0x011c, B:55:0x0138, B:56:0x013b), top: B:61:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d4 A[Catch: all -> 0x0029, LOOP:3: B:27:0x0099->B:38:0x00d4, LOOP_END, TryCatch #0 {all -> 0x0029, blocks: (B:4:0x000b, B:6:0x0018, B:9:0x002c, B:12:0x0041, B:14:0x004c, B:16:0x0058, B:18:0x0062, B:19:0x0072, B:23:0x0083, B:24:0x008c, B:27:0x0099, B:29:0x00a8, B:31:0x00b4, B:33:0x00be, B:34:0x00c8, B:38:0x00d4, B:39:0x00d7, B:42:0x00e7, B:44:0x00f6, B:46:0x0102, B:48:0x010c, B:49:0x011c, B:55:0x0138, B:56:0x013b), top: B:61:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:65:0x008c A[EDGE_INSN: B:65:0x008c->B:24:0x008c BREAK  A[LOOP:1: B:12:0x0041->B:23:0x0083], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00d7 A[EDGE_INSN: B:70:0x00d7->B:39:0x00d7 BREAK  A[LOOP:3: B:27:0x0099->B:38:0x00d4], SYNTHETIC] */
    public static final void m(G0 g0, List list, List list2, List list3, p023j.D d2, p023j.D d3, p023j.D d4, p023j.D d5) {
        synchronized (g0.f308b) {
            try {
                list.clear();
                list2.clear();
                int size = list3.size();
                for (int i2 = 0; i2 < size; i2++) {
                    C0045x c0045x = (C0045x) list3.get(i2);
                    c0045x.a();
                    g0.B(c0045x);
                }
                list3.clear();
                Object[] objArr = d2.f2939b;
                long[] jArr = d2.f2938a;
                int length = jArr.length - 2;
                long j2 = -9187201950435737472L;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j3 = jArr[i3];
                        long[] jArr2 = jArr;
                        if ((((~j3) << 7) & j3 & j2) != j2) {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((j3 & 255) < 128) {
                                    C0045x c0045x2 = (C0045x) objArr[(i3 << 3) + i5];
                                    c0045x2.a();
                                    g0.B(c0045x2);
                                }
                                j3 >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            }
                            if (i3 != length) {
                                break;
                            }
                            i3++;
                            jArr = jArr2;
                            j2 = -9187201950435737472L;
                        } else if (i3 != length) {
                            break;
                            break;
                        } else {
                            i3++;
                            jArr = jArr2;
                            j2 = -9187201950435737472L;
                        }
                    }
                }
                d2.b();
                Object[] objArr2 = d3.f2939b;
                long[] jArr3 = d3.f2938a;
                int length2 = jArr3.length - 2;
                if (length2 >= 0) {
                    int i6 = 0;
                    while (true) {
                        long j4 = jArr3[i6];
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i6 != length2) {
                                break;
                                break;
                            }
                            i6++;
                        } else {
                            int i7 = 8 - ((~(i6 - length2)) >>> 31);
                            for (int i8 = 0; i8 < i7; i8++) {
                                if ((j4 & 255) < 128) {
                                    ((C0045x) objArr2[(i6 << 3) + i8]).g();
                                }
                                j4 >>= 8;
                            }
                            if (i7 != 8) {
                                break;
                            } else if (i6 != length2) {
                                break;
                            } else {
                                i6++;
                            }
                        }
                    }
                }
                d3.b();
                d4.b();
                Object[] objArr3 = d5.f2939b;
                long[] jArr4 = d5.f2938a;
                int length3 = jArr4.length - 2;
                if (length3 >= 0) {
                    int i9 = 0;
                    while (true) {
                        long j5 = jArr4[i9];
                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i10 = 8 - ((~(i9 - length3)) >>> 31);
                            for (int i11 = 0; i11 < i10; i11++) {
                                if ((j5 & 255) < 128) {
                                    C0045x c0045x3 = (C0045x) objArr3[(i9 << 3) + i11];
                                    c0045x3.a();
                                    g0.B(c0045x3);
                                }
                                j5 >>= 8;
                            }
                            if (i10 != 8) {
                                break;
                            }
                        }
                        if (i9 == length3) {
                            break;
                        } else {
                            i9++;
                        }
                    }
                }
                d5.b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void n(List list, G0 g0) {
        list.clear();
        synchronized (g0.f308b) {
            try {
                ArrayList arrayList = g0.f315j;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    list.add((AbstractC0013g0) arrayList.get(i2));
                }
                g0.f315j.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // v1.f
    public final Object f(Object obj, Object obj2, Object obj3) throws Throwable {
        F0 f1 = new F0(this.f303r, (p035n1.d) obj3);
        f1.f302q = (InterfaceC0007d0) obj2;
        f1.k(p025j1.l.f3281a);
        return o1.a.f4158d;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0096 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:17:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:21:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:22:0x00cd A[Catch: all -> 0x00e4, TRY_LEAVE, TryCatch #0 {, blocks: (B:19:0x00c5, B:22:0x00cd), top: B:68:0x00c5 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00eb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:42:0x0148 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x0149  */
    /* JADX WARN: Code duplicated, block: B:67:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0149 -> B:44:0x0150). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x01fd -> B:64:0x01f8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p1.a
    public final java.lang.Object k(java.lang.Object r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C.F0.k(java.lang.Object):java.lang.Object");
    }
}
