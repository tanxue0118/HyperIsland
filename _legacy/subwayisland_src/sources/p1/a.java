package p1;

import A0.o;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements p035n1.d, d, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p035n1.d f4492d;

    public a(p035n1.d dVar) {
        this.f4492d = dVar;
    }

    public p035n1.d b(Object obj, p035n1.d dVar) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public StackTraceElement c() {
        int iIntValue;
        String strC;
        e eVar = (e) getClass().getAnnotation(e.class);
        String str = null;
        if (eVar == null) {
            return null;
        }
        int iV = eVar.v();
        if (iV > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + iV + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i2 = iIntValue >= 0 ? eVar.l()[iIntValue] : -1;
        o oVar = f.f4496b;
        o oVar2 = f.f4495a;
        if (oVar == null) {
            try {
                o oVar3 = new o(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                f.f4496b = oVar3;
                oVar = oVar3;
            } catch (Exception unused2) {
                f.f4496b = oVar2;
                oVar = oVar2;
            }
        }
        if (oVar != oVar2) {
            Method method = (Method) oVar.f40a;
            Object objInvoke = method != null ? method.invoke(getClass(), null) : null;
            if (objInvoke != null) {
                Method method2 = (Method) oVar.f41b;
                Object objInvoke2 = method2 != null ? method2.invoke(objInvoke, null) : null;
                if (objInvoke2 != null) {
                    Method method3 = (Method) oVar.f42c;
                    Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
                    if (objInvoke3 instanceof String) {
                        str = (String) objInvoke3;
                    }
                }
            }
        }
        if (str == null) {
            strC = eVar.c();
        } else {
            strC = str + '/' + eVar.c();
        }
        return new StackTraceElement(strC, eVar.m(), eVar.f(), i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // p035n1.d
    public final void e(Object obj) {
        ?? r2 = this;
        while (true) {
            a aVar = (a) r2;
            p035n1.d dVar = aVar.f4492d;
            w1.i.b(dVar);
            try {
                obj = aVar.k(obj);
                if (obj == o1.a.f4158d) {
                    return;
                }
            } catch (Throwable th) {
                obj = p000a.a.k(th);
            }
            aVar.l();
            if (!(dVar instanceof a)) {
                dVar.e(obj);
                return;
            }
            r2 = dVar;
        }
    }

    public abstract Object k(Object obj);

    public void l() {
    }

    public d q() {
        p035n1.d dVar = this.f4492d;
        if (dVar instanceof d) {
            return (d) dVar;
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object objC = c();
        if (objC == null) {
            objC = getClass().getName();
        }
        sb.append(objC);
        return sb.toString();
    }
}
