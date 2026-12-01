package androidx.compose.ui.input.pointer;

import O.n;
import java.util.Arrays;
import p010d0.D;
import p024j0.O;
import p052w.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class SuspendPointerInputElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f2192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f2193d;

    public SuspendPointerInputElement(Object obj, i iVar, e eVar, int i2) {
        iVar = (i2 & 2) != 0 ? null : iVar;
        this.f2190a = obj;
        this.f2191b = iVar;
        this.f2192c = null;
        this.f2193d = eVar;
    }

    @Override // p024j0.O
    public final n e() {
        return new D(this.f2190a, this.f2191b, this.f2192c, this.f2193d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuspendPointerInputElement)) {
            return false;
        }
        SuspendPointerInputElement suspendPointerInputElement = (SuspendPointerInputElement) obj;
        if (!w1.i.a(this.f2190a, suspendPointerInputElement.f2190a) || !w1.i.a(this.f2191b, suspendPointerInputElement.f2191b)) {
            return false;
        }
        Object[] objArr = this.f2192c;
        if (objArr != null) {
            Object[] objArr2 = suspendPointerInputElement.f2192c;
            if (objArr2 == null || !Arrays.equals(objArr, objArr2)) {
                return false;
            }
        } else if (suspendPointerInputElement.f2192c != null) {
            return false;
        }
        return this.f2193d == suspendPointerInputElement.f2193d;
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        D d2 = (D) nVar;
        Object obj = d2.f2414q;
        Object obj2 = this.f2190a;
        boolean z2 = !w1.i.a(obj, obj2);
        d2.f2414q = obj2;
        Object obj3 = d2.f2415r;
        Object obj4 = this.f2191b;
        if (!w1.i.a(obj3, obj4)) {
            z2 = true;
        }
        d2.f2415r = obj4;
        Object[] objArr = d2.f2416s;
        Object[] objArr2 = this.f2192c;
        if (objArr != null && objArr2 == null) {
            z2 = true;
        }
        if (objArr == null && objArr2 != null) {
            z2 = true;
        }
        boolean z3 = (objArr == null || objArr2 == null || Arrays.equals(objArr2, objArr)) ? z2 : true;
        d2.f2416s = objArr2;
        if (z3) {
            d2.x0();
        }
        d2.f2417t = this.f2193d;
    }

    public final int hashCode() {
        Object obj = this.f2190a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f2191b;
        int iHashCode2 = (iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object[] objArr = this.f2192c;
        return this.f2193d.hashCode() + ((iHashCode2 + (objArr != null ? Arrays.hashCode(objArr) : 0)) * 31);
    }
}
