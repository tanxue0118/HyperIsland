package p035n1;

import v1.e;
import w1.i;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class b extends j implements e {
    public static final b f = new b(2, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f4091g = new b(2, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4092e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i2, int i3) {
        super(i2);
        this.f4092e = i3;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        c cVar;
        switch (this.f4092e) {
            case 0:
                String str = (String) obj;
                g gVar = (g) obj2;
                i.e(str, "acc");
                i.e(gVar, "element");
                if (str.length() == 0) {
                    return gVar.toString();
                }
                return str + ", " + gVar;
            default:
                i iVar = (i) obj;
                g gVar2 = (g) obj2;
                i.e(iVar, "acc");
                i.e(gVar2, "element");
                i iVarO = iVar.o(gVar2.getKey());
                j jVar = j.f4096d;
                if (iVarO == jVar) {
                    return gVar2;
                }
                e eVar = e.f4095d;
                f fVar = (f) iVarO.k(eVar);
                if (fVar == null) {
                    cVar = new c(gVar2, iVarO);
                } else {
                    i iVarO2 = iVarO.o(eVar);
                    if (iVarO2 == jVar) {
                        return new c(fVar, gVar2);
                    }
                    cVar = new c(fVar, new c(gVar2, iVarO2));
                }
                return cVar;
        }
    }
}
