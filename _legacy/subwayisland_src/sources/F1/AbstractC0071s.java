package F1;

/* JADX INFO: renamed from: F1.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0071s extends p035n1.a implements p035n1.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r f840e = new r(p035n1.e.f4095d, C0070q.f836e);

    public AbstractC0071s() {
        super(p035n1.e.f4095d);
    }

    public abstract void f(p035n1.i iVar, Runnable runnable);

    public boolean g() {
        return !(this instanceof q0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [n1.g] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r4v2, types: [v1.c, w1.j] */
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
    @Override // p035n1.a, p035n1.i
    public final p035n1.g k(p035n1.h hVar) {
        ?? r3;
        w1.i.e(hVar, "key");
        if (hVar instanceof r) {
            r rVar = (r) hVar;
            p035n1.h hVar2 = this.f4090d;
            if (hVar2 != rVar && rVar.f838e != hVar2) {
                return null;
            }
            p035n1.g gVar = (p035n1.g) rVar.f837d.j(this);
            r3 = gVar;
            if (gVar == null) {
                return null;
            }
        } else if (p035n1.e.f4095d != hVar) {
            this = this;
            r3 = 0;
        }
        this = this;
        return r3;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [v1.c, w1.j] */
    @Override // p035n1.a, p035n1.i
    public final p035n1.i o(p035n1.h hVar) {
        w1.i.e(hVar, "key");
        boolean z2 = hVar instanceof r;
        p035n1.j jVar = p035n1.j.f4096d;
        if (z2) {
            r rVar = (r) hVar;
            p035n1.h hVar2 = this.f4090d;
            if ((hVar2 != rVar && rVar.f838e != hVar2) || ((p035n1.g) rVar.f837d.j(this)) == null) {
                return this;
            }
        } else if (p035n1.e.f4095d != hVar) {
            return this;
        }
        return jVar;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0077y.g(this);
    }
}
