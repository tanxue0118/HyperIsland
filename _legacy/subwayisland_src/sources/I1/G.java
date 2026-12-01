package I1;

import F1.C0059f;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class G extends J1.b implements E, InterfaceC0084e, InterfaceC0085f, J1.p {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1123i = AtomicReferenceFieldUpdater.newUpdater(G.class, Object.class, "_state");
    private volatile Object _state;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1124h;

    public G(Object obj) {
        this._state = obj;
    }

    @Override // I1.InterfaceC0085f
    public final Object a(Object obj, p035n1.d dVar) {
        if (obj == null) {
            obj = J1.c.f1234b;
        }
        h(null, obj);
        return p025j1.l.f3281a;
    }

    @Override // J1.b
    public final J1.d c() {
        return new H();
    }

    @Override // J1.b
    public final J1.d[] d() {
        return new H[2];
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00e9 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:14:0x0034, B:31:0x007c, B:33:0x0084, B:36:0x008b, B:37:0x008f, B:39:0x0092, B:49:0x00b3, B:52:0x00c6, B:53:0x00de, B:59:0x00f2, B:56:0x00e9, B:58:0x00ef, B:41:0x0098, B:45:0x009f, B:21:0x004d), top: B:66:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:? A[LOOP:0: B:53:0x00de->B:73:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [I1.H] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2, types: [J1.d] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [I1.H, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7, types: [I1.H] */
    /* JADX WARN: Type inference failed for: r2v8, types: [I1.H] */
    /* JADX WARN: Type inference failed for: r8v1, types: [J1.b] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [I1.G] */
    /* JADX WARN: Type inference failed for: r8v5, types: [I1.G, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7, types: [I1.G] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00c5 -> B:31:0x007c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // I1.InterfaceC0084e
    public final java.lang.Object f(I1.InterfaceC0085f r14, p035n1.d r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.G.f(I1.f, n1.d):java.lang.Object");
    }

    @Override // I1.E
    public final Object getValue() {
        K1.u uVar = J1.c.f1234b;
        Object obj = f1123i.get(this);
        if (obj == uVar) {
            return null;
        }
        return obj;
    }

    public final boolean h(Object obj, Object obj2) {
        int i2;
        J1.d[] dVarArr;
        K1.u uVar;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1123i;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !w1.i.a(obj3, obj)) {
                return false;
            }
            if (w1.i.a(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i3 = this.f1124h;
            if ((i3 & 1) != 0) {
                this.f1124h = i3 + 2;
                return true;
            }
            int i4 = i3 + 1;
            this.f1124h = i4;
            J1.d[] dVarArr2 = this.f1230d;
            while (true) {
                H[] hArr = (H[]) dVarArr2;
                if (hArr != null) {
                    for (H h2 : hArr) {
                        if (h2 != null) {
                            while (true) {
                                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = H.f1125a;
                                Object obj4 = atomicReferenceFieldUpdater2.get(h2);
                                if (obj4 == null || obj4 == (uVar = w.f1200c)) {
                                    break;
                                }
                                K1.u uVar2 = w.f1199b;
                                if (obj4 != uVar2) {
                                    do {
                                        if (atomicReferenceFieldUpdater2.compareAndSet(h2, obj4, uVar2)) {
                                            ((C0059f) obj4).e(p025j1.l.f3281a);
                                            break;
                                        }
                                    } while (atomicReferenceFieldUpdater2.get(h2) == obj4);
                                } else {
                                    do {
                                        if (atomicReferenceFieldUpdater2.compareAndSet(h2, obj4, uVar)) {
                                            break;
                                        }
                                    } while (atomicReferenceFieldUpdater2.get(h2) == obj4);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i2 = this.f1124h;
                    if (i2 == i4) {
                        this.f1124h = i4 + 1;
                        return true;
                    }
                    dVarArr = this.f1230d;
                }
                dVarArr2 = dVarArr;
                i4 = i2;
            }
        }
    }

    @Override // J1.p
    public final InterfaceC0084e k(p035n1.i iVar, int i2, int i3) {
        if (((i2 < 0 || i2 >= 2) && i2 != -2) || i3 != 2) {
            return ((i2 == 0 || i2 == -3) && i3 == 1) ? this : new J1.i(this, iVar, i2, i3);
        }
        return this;
    }
}
