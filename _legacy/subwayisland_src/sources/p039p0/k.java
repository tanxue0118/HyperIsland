package p039p0;

import E.d;
import java.io.Serializable;
import p025j1.l;
import v1.c;
import w1.f;
import w1.u;
import w1.v;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements c, f, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f4486d;

    public k(d dVar) {
        this.f4486d = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        kVar.getClass();
        return this.f4486d.equals(kVar.f4486d) && d.class.equals(d.class);
    }

    public final int hashCode() {
        return ((((((((((d.class.hashCode() + (this.f4486d.hashCode() * 31)) * 31) + 96417) * 31) + 1636195860) * 31) + 1237) * 31) + 1) * 31) + 4;
    }

    @Override // w1.f
    public final int i() {
        return 1;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        this.f4486d.b((m) obj);
        return l.f3281a;
    }

    public final String toString() {
        u.f5166a.getClass();
        return v.a(this);
    }
}
