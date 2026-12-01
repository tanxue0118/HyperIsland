package p058z;

import C.AbstractC0026n;
import E0.e;
import V.q;
import p024j0.InterfaceC0173h;
import p033n.W;
import p040q.i;

/* JADX INFO: loaded from: classes.dex */
public final class x implements W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5689c;

    public x(boolean z2, float f, long j2) {
        this.f5687a = z2;
        this.f5688b = f;
        this.f5689c = j2;
    }

    @Override // p033n.W
    public final InterfaceC0173h b(i iVar) {
        A0.i iVar2 = new A0.i(26, this);
        return new o(iVar, this.f5687a, this.f5688b, iVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        if (this.f5687a == xVar.f5687a && e.a(this.f5688b, xVar.f5688b) && w1.i.a(null, null)) {
            return q.c(this.f5689c, xVar.f5689c);
        }
        return false;
    }

    public final int hashCode() {
        int iA = AbstractC0026n.a(this.f5688b, Boolean.hashCode(this.f5687a) * 31, 961);
        int i2 = q.f1775h;
        return Long.hashCode(this.f5689c) + iA;
    }
}
