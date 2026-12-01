package p035n1;

import java.io.Serializable;
import v1.e;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class c implements i, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f4093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f4094e;

    public c(g gVar, i iVar) {
        i.e(iVar, "left");
        i.e(gVar, "element");
        this.f4093d = iVar;
        this.f4094e = gVar;
    }

    public final boolean equals(Object obj) {
        boolean zA;
        if (this != obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            cVar.getClass();
            int i2 = 2;
            c cVar2 = cVar;
            int i3 = 2;
            while (true) {
                i iVar = cVar2.f4093d;
                cVar2 = iVar instanceof c ? (c) iVar : null;
                if (cVar2 == null) {
                    break;
                }
                i3++;
            }
            c cVar3 = this;
            while (true) {
                i iVar2 = cVar3.f4093d;
                cVar3 = iVar2 instanceof c ? (c) iVar2 : null;
                if (cVar3 == null) {
                    break;
                }
                i2++;
            }
            if (i3 != i2) {
                return false;
            }
            while (true) {
                g gVar = this.f4094e;
                if (!i.a(cVar.k(gVar.getKey()), gVar)) {
                    zA = false;
                    break;
                }
                i iVar3 = this.f4093d;
                if (!(iVar3 instanceof c)) {
                    i.c(iVar3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                    g gVar2 = (g) iVar3;
                    zA = i.a(cVar.k(gVar2.getKey()), gVar2);
                    break;
                }
                this = (c) iVar3;
            }
            if (!zA) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.f4094e.hashCode() + this.f4093d.hashCode();
    }

    @Override // p035n1.i
    public final g k(h hVar) {
        i.e(hVar, "key");
        while (true) {
            g gVarK = this.f4094e.k(hVar);
            if (gVarK != null) {
                return gVarK;
            }
            i iVar = this.f4093d;
            if (!(iVar instanceof c)) {
                return iVar.k(hVar);
            }
            this = (c) iVar;
        }
    }

    @Override // p035n1.i
    public final i o(h hVar) {
        i.e(hVar, "key");
        g gVar = this.f4094e;
        g gVarK = gVar.k(hVar);
        i iVar = this.f4093d;
        if (gVarK != null) {
            return iVar;
        }
        i iVarO = iVar.o(hVar);
        if (iVarO == iVar) {
            return this;
        }
        return iVarO == j.f4096d ? gVar : new c(gVar, iVarO);
    }

    @Override // p035n1.i
    public final Object s(Object obj, e eVar) {
        return eVar.g(this.f4093d.s(obj, eVar), this.f4094e);
    }

    @Override // p035n1.i
    public final i t(i iVar) {
        i.e(iVar, "context");
        return iVar == j.f4096d ? this : (i) iVar.s(this, b.f4091g);
    }

    public final String toString() {
        return "[" + ((String) s("", b.f)) + ']';
    }
}
