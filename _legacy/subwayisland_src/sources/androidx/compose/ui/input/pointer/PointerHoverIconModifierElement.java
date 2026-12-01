package androidx.compose.ui.input.pointer;

import O.n;
import p000a.a;
import p010d0.C0123a;
import p010d0.l;
import p010d0.m;
import p024j0.O;
import p050v.i;
import w1.t;

/* JADX INFO: loaded from: classes.dex */
public final class PointerHoverIconModifierElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2189a;

    public PointerHoverIconModifierElement(boolean z2) {
        this.f2189a = z2;
    }

    @Override // p024j0.O
    public final n e() {
        m mVar = new m();
        mVar.f2453q = this.f2189a;
        return mVar;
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
        if (!(obj instanceof PointerHoverIconModifierElement)) {
            return false;
        }
        PointerHoverIconModifierElement pointerHoverIconModifierElement = (PointerHoverIconModifierElement) obj;
        pointerHoverIconModifierElement.getClass();
        C0123a c0123a = i.f4973b;
        return c0123a.equals(c0123a) && this.f2189a == pointerHoverIconModifierElement.f2189a;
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
    @Override // p024j0.O
    public final void f(n nVar) {
        m mVar = (m) nVar;
        mVar.getClass();
        C0123a c0123a = i.f4973b;
        if (!c0123a.equals(c0123a) && mVar.f2454r) {
            mVar.w0();
        }
        boolean z2 = mVar.f2453q;
        boolean z3 = this.f2189a;
        if (z2 != z3) {
            mVar.f2453q = z3;
            if (z3) {
                if (mVar.f2454r) {
                    mVar.v0();
                    return;
                }
                return;
            }
            boolean z4 = mVar.f2454r;
            if (z4 && z4) {
                if (!z3) {
                    t tVar = new t();
                    a.Y(mVar, new l(tVar, 1));
                    m mVar2 = (m) tVar.f5165d;
                    if (mVar2 != null) {
                        mVar = mVar2;
                    }
                }
                mVar.v0();
            }
        }
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2189a) + (1008 * 31);
    }

    public final String toString() {
        return "PointerHoverIconModifierElement(icon=" + i.f4973b + ", overrideDescendants=" + this.f2189a + ')';
    }
}
