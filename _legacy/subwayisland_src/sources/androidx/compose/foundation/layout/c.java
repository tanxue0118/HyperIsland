package androidx.compose.foundation.layout;

import C.C0;
import O.g;
import O.o;
import p036o.k;
import p054x.J;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FillElement f2112a = new FillElement(1.0f, 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final FillElement f2113b = new FillElement(1.0f, 3);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final WrapContentElement f2114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final WrapContentElement f2115d;

    static {
        g gVar = O.b.f1525h;
        f2114c = new WrapContentElement(3, false, new C0(9, gVar), gVar);
        g gVar2 = O.b.f1522d;
        f2115d = new WrapContentElement(3, false, new C0(9, gVar2), gVar2);
    }

    public static final o a(float f, float f2) {
        return new UnspecifiedConstraintsElement(f, f2);
    }

    public static final o b(o oVar, float f) {
        return oVar.d(new SizeElement(0.0f, f, 0.0f, f, 5));
    }

    public static final o c(o oVar, float f, float f2) {
        return oVar.d(new SizeElement(f, f2, f, f2, false));
    }

    public static o d(o oVar, float f, float f2, float f3, float f4, int i2) {
        return oVar.d(new SizeElement(f, (i2 & 2) != 0 ? Float.NaN : f2, (i2 & 4) != 0 ? Float.NaN : f3, (i2 & 8) != 0 ? Float.NaN : f4, false));
    }

    public static final o e(float f) {
        return new SizeElement(f, f, f, f, true);
    }

    public static final o f(o oVar) {
        float f = J.f5197a;
        float f2 = J.f5198b;
        return oVar.d(new SizeElement(f, f2, f, f2, true));
    }

    public static final o g(o oVar) {
        float f = k.f4131a;
        float f2 = k.f4133c;
        return oVar.d(new SizeElement(f, f2, k.f4132b, f2, true));
    }

    public static final o h(float f) {
        return new SizeElement(f, 0.0f, f, 0.0f, 10);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static o i(o oVar) {
        WrapContentElement wrapContentElement;
        g gVar = O.b.f1525h;
        if (gVar.equals(gVar)) {
            wrapContentElement = f2114c;
        } else {
            wrapContentElement = gVar.equals(O.b.f1522d) ? f2115d : new WrapContentElement(3, false, new C0(9, gVar), gVar);
        }
        return oVar.d(wrapContentElement);
    }
}
