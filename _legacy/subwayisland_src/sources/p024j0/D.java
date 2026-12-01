package p024j0;

import U.d;
import V.F;
import V.o;
import Y.c;
import java.util.NoSuchElementException;
import p010d0.h;
import p025j1.l;
import p027k0.AbstractC0191a;
import p027k0.ViewOnAttachStateChangeListenerC0240z;
import p033n.C0271o;
import p038p.C0294h;
import p038p.C0297k;
import p038p.E0;
import p038p.InterfaceC0288d;
import p044s.f;
import v1.a;
import w1.i;
import w1.j;
import w1.t;

/* JADX INFO: loaded from: classes.dex */
public final class D extends j implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3032e;
    public final /* synthetic */ Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f3033g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f3034h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D(Object obj, Object obj2, Object obj3, int i2) {
        super(0);
        this.f3032e = i2;
        this.f = obj;
        this.f3033g = obj2;
        this.f3034h = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008e  */
    /* JADX WARN: Code duplicated, block: B:33:0x009d  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a0  */
    /* JADX WARN: Type inference failed for: r3v12, types: [v1.a, w1.j] */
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
    @Override // v1.a
    public final Object d() {
        d dVarW0;
        l lVar = l.f3281a;
        Object obj = this.f;
        Object obj2 = this.f3034h;
        Object obj3 = this.f3033g;
        switch (this.f3032e) {
            case 0:
                F f = (F) obj;
                H h2 = f.f3054z;
                h2.f3088i = 0;
                E.d dVarT = h2.f3081a.t();
                int i2 = dVarT.f;
                if (i2 > 0) {
                    Object[] objArr = dVarT.f706d;
                    int i3 = 0;
                    do {
                        F f2 = ((C0190z) objArr[i3]).f3239A.f3097r;
                        i.b(f2);
                        f2.f3038j = f2.f3039k;
                        f2.f3039k = Integer.MAX_VALUE;
                        if (f2.f3040l == 2) {
                            f2.f3040l = 3;
                        }
                        i3++;
                    } while (i3 < i2);
                }
                H h3 = f.f3054z;
                E.d dVarT2 = h3.f3081a.t();
                int i4 = dVarT2.f;
                if (i4 > 0) {
                    Object[] objArr2 = dVarT2.f706d;
                    int i5 = 0;
                    do {
                        F f3 = ((C0190z) objArr2[i5]).f3239A.f3097r;
                        i.b(f3);
                        f3.f3047s.getClass();
                        i5++;
                    } while (i5 < i4);
                }
                C0180o c0180o = f.A().f3222M;
                H h4 = (H) obj2;
                if (c0180o != null) {
                    boolean z2 = c0180o.f3115k;
                    E.a aVar = (E.a) h4.f3081a.m();
                    int i6 = aVar.f701d.f;
                    for (int i7 = 0; i7 < i6; i7++) {
                        L lA0 = ((X) ((C0190z) aVar.get(i7)).f3271z.f550d).A0();
                        if (lA0 != null) {
                            lA0.f3115k = z2;
                        }
                    }
                }
                ((C0180o) obj3).l0().f();
                if (f.A().f3222M != null) {
                    E.a aVar2 = (E.a) h4.f3081a.m();
                    int i8 = aVar2.f701d.f;
                    for (int i9 = 0; i9 < i8; i9++) {
                        L lA1 = ((X) ((C0190z) aVar2.get(i9)).f3271z.f550d).A0();
                        if (lA1 != null) {
                            lA1.f3115k = false;
                        }
                    }
                }
                C0190z c0190z = h3.f3081a;
                E.d dVarT3 = c0190z.t();
                int i10 = dVarT3.f;
                if (i10 > 0) {
                    Object[] objArr3 = dVarT3.f706d;
                    int i11 = 0;
                    do {
                        F f4 = ((C0190z) objArr3[i11]).f3239A.f3097r;
                        i.b(f4);
                        int i12 = f4.f3038j;
                        int i13 = f4.f3039k;
                        if (i12 != i13 && i13 == Integer.MAX_VALUE) {
                            f4.Y();
                        }
                        i11++;
                    } while (i11 < i10);
                }
                E.d dVarT4 = c0190z.t();
                int i14 = dVarT4.f;
                if (i14 > 0) {
                    Object[] objArr4 = dVarT4.f706d;
                    int i15 = 0;
                    do {
                        F f5 = ((C0190z) objArr4[i15]).f3239A.f3097r;
                        i.b(f5);
                        A a2 = f5.f3047s;
                        a2.getClass();
                        a2.f3024c = false;
                        i15++;
                    } while (i15 < i14);
                }
                return lVar;
            case 1:
                F f6 = X.f3157H;
                ((X) obj).w0((o) obj3, (c) obj2);
                return lVar;
            case 2:
                AbstractC0191a abstractC0191a = (AbstractC0191a) obj;
                abstractC0191a.removeOnAttachStateChangeListener((ViewOnAttachStateChangeListenerC0240z) obj3);
                W.d dVar = (W.d) obj2;
                i.e(dVar, "listener");
                p004b0.c.D(abstractC0191a).f1695a.remove(dVar);
                return lVar;
            case 3:
                B b2 = (B) obj2;
                ((t) obj).f5165d = ((C0271o) obj3).f4029t.b(b2.f3029d.a(), b2.getLayoutDirection(), b2);
                return lVar;
            case 4:
                C0297k c0297k = (C0297k) obj;
                h hVar = c0297k.f4333u;
                while (hVar.f2444a.k()) {
                    E.d dVar2 = hVar.f2444a;
                    if (dVar2.j()) {
                        throw new NoSuchElementException("MutableVector is empty.");
                    }
                    d dVar3 = (d) ((C0294h) dVar2.f706d[dVar2.f - 1]).f4294a.d();
                    if (!(dVar3 == null ? true : c0297k.x0(dVar3, c0297k.f4337y))) {
                        if (c0297k.f4336x) {
                            dVarW0 = c0297k.w0();
                            if (dVarW0 == null && c0297k.x0(dVarW0, c0297k.f4337y)) {
                                c0297k.f4336x = false;
                            }
                        }
                        ((E0) obj3).f4201e = C0297k.v0(c0297k, (InterfaceC0288d) obj2);
                        return lVar;
                    }
                    ((C0294h) dVar2.m(dVar2.f - 1)).f4295b.e(lVar);
                }
                if (c0297k.f4336x) {
                    dVarW0 = c0297k.w0();
                    if (dVarW0 == null && c0297k.x0(dVarW0, c0297k.f4337y)) {
                        c0297k.f4336x = false;
                    }
                }
                ((E0) obj3).f4201e = C0297k.v0(c0297k, (InterfaceC0288d) obj2);
                return lVar;
            default:
                f fVar = (f) obj;
                d dVarV0 = f.v0(fVar, (X) obj3, (j) obj2);
                if (dVarV0 == null) {
                    return null;
                }
                C0297k c0297k2 = fVar.f4696q;
                if (E0.i.a(c0297k2.f4337y, 0L)) {
                    throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.");
                }
                return dVarV0.f(c0297k2.z0(dVarV0, c0297k2.f4337y) ^ (-9223372034707292160L));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public D(f fVar, X x2, a aVar) {
        super(0);
        this.f3032e = 5;
        this.f = fVar;
        this.f3033g = x2;
        this.f3034h = (j) aVar;
    }
}
