package p042r;

import C.C0024m;
import C.r;
import O.b;
import O.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f4654a = new s(AbstractC0320i.f4630b);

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
    public static final s a(InterfaceC0318g interfaceC0318g, r rVar, int i2) {
        e eVar = b.f1533p;
        if (interfaceC0318g.equals(AbstractC0320i.f4630b) && eVar.equals(eVar)) {
            rVar.Q(345962472);
            rVar.q(false);
            return f4654a;
        }
        rVar.Q(346016319);
        boolean z2 = true;
        if ((((i2 & 14) ^ 6) <= 4 || !rVar.f(interfaceC0318g)) && (i2 & 6) != 4) {
            z2 = false;
        }
        boolean zF = rVar.f(eVar) | z2;
        Object objH = rVar.H();
        if (zF || objH == C0024m.f475a) {
            objH = new s(interfaceC0318g);
            rVar.Y(objH);
        }
        s sVar = (s) objH;
        rVar.q(false);
        return sVar;
    }
}
