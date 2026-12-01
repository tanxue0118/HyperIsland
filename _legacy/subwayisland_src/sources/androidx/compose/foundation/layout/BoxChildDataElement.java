package androidx.compose.foundation.layout;

import C.AbstractC0026n;
import O.g;
import O.n;
import p024j0.O;
import p042r.j;

/* JADX INFO: loaded from: classes.dex */
final class BoxChildDataElement extends O {
    @Override // p024j0.O
    public final n e() {
        j jVar = new j();
        jVar.f4632q = O.b.f1524g;
        return jVar;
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
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof BoxChildDataElement ? (BoxChildDataElement) obj : null) == null) {
            return false;
        }
        g gVar = O.b.f1524g;
        return gVar.equals(gVar);
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        ((j) nVar).f4632q = O.b.f1524g;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + AbstractC0026n.a(0.0f, Float.hashCode(-1.0f) * 31, 31);
    }
}
