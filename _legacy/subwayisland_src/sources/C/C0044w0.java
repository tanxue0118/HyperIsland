package C;

/* JADX INFO: renamed from: C.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0044w0 extends w1.j implements v1.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f555e;
    public final /* synthetic */ int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f556g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f557h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0044w0(int i2, int i3, Object obj, Object obj2) {
        super(1);
        this.f555e = i3;
        this.f556g = obj;
        this.f = i2;
        this.f557h = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c4  */
    @Override // v1.c
    public final Object j(Object obj) {
        InterfaceC0037t interfaceC0037t;
        InterfaceC0037t interfaceC0037t2;
        int i2;
        switch (this.f555e) {
            case 0:
                InterfaceC0037t interfaceC0037t3 = (InterfaceC0037t) obj;
                C0046x0 c0046x0 = (C0046x0) this.f556g;
                int i3 = c0046x0.f579e;
                int i4 = this.f;
                if (i3 == i4) {
                    p023j.y yVar = c0046x0.f;
                    p023j.y yVar2 = (p023j.y) this.f557h;
                    if (w1.i.a(yVar2, yVar) && (interfaceC0037t3 instanceof C0045x)) {
                        long[] jArr = yVar2.f3015a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i5 = 0;
                            while (true) {
                                long j2 = jArr[i5];
                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i6 = 8;
                                    int i7 = 8 - ((~(i5 - length)) >>> 31);
                                    int i8 = 0;
                                    while (i8 < i7) {
                                        if ((255 & j2) < 128) {
                                            int i9 = (i5 << 3) + i8;
                                            Object obj2 = yVar2.f3016b[i9];
                                            boolean z2 = yVar2.f3017c[i9] != i4;
                                            if (z2) {
                                                C0045x c0045x = (C0045x) interfaceC0037t3;
                                                c0045x.f563j.y(obj2, c0046x0);
                                                if (obj2 instanceof L) {
                                                    L l2 = (L) obj2;
                                                    interfaceC0037t2 = interfaceC0037t3;
                                                    if (!((p023j.A) c0045x.f563j.f33e).b(l2)) {
                                                        c0045x.f566m.z(l2);
                                                    }
                                                    p023j.A a2 = c0046x0.f580g;
                                                    if (a2 != null) {
                                                        a2.g(obj2);
                                                    }
                                                } else {
                                                    interfaceC0037t2 = interfaceC0037t3;
                                                }
                                            } else {
                                                interfaceC0037t2 = interfaceC0037t3;
                                            }
                                            if (z2) {
                                                yVar2.e(i9);
                                            }
                                            i2 = 8;
                                        } else {
                                            interfaceC0037t2 = interfaceC0037t3;
                                            i2 = i6;
                                        }
                                        j2 >>= i2;
                                        i8++;
                                        i6 = i2;
                                        interfaceC0037t3 = interfaceC0037t2;
                                    }
                                    interfaceC0037t = interfaceC0037t3;
                                    if (i7 == i6) {
                                    }
                                } else {
                                    interfaceC0037t = interfaceC0037t3;
                                }
                                if (i5 != length) {
                                    i5++;
                                    interfaceC0037t3 = interfaceC0037t;
                                }
                            }
                        }
                    }
                }
                break;
            default:
                p018h0.u uVar = (p018h0.u) obj;
                p033n.o0 o0Var = (p033n.o0) this.f556g;
                int iF = o0Var.f4034q.f();
                int i10 = this.f;
                int iS = p004b0.c.s(iF, 0, i10);
                int i11 = o0Var.f4035r ? iS - i10 : -iS;
                boolean z3 = o0Var.f4036s;
                int i12 = z3 ? 0 : i11;
                if (!z3) {
                    i11 = 0;
                }
                p018h0.v vVar = (p018h0.v) this.f557h;
                uVar.f2759a = true;
                p018h0.u.g(uVar, vVar, i12, i11);
                uVar.f2759a = false;
                break;
        }
        return p025j1.l.f3281a;
    }
}
