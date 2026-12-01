package p052w;

import C.AbstractC0026n;
import p045s0.C0325e;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0325e f5102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0325e f5103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5104c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f5105d = null;

    public l(C0325e c0325e, C0325e c0325e2) {
        this.f5102a = c0325e;
        this.f5103b = c0325e2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return i.a(this.f5102a, lVar.f5102a) && i.a(this.f5103b, lVar.f5103b) && this.f5104c == lVar.f5104c && i.a(this.f5105d, lVar.f5105d);
    }

    public final int hashCode() {
        int iC = AbstractC0026n.c((this.f5103b.hashCode() + (this.f5102a.hashCode() * 31)) * 31, 31, this.f5104c);
        d dVar = this.f5105d;
        return iC + (dVar == null ? 0 : dVar.hashCode());
    }

    public final String toString() {
        return "TextSubstitutionValue(original=" + ((Object) this.f5102a) + ", substitution=" + ((Object) this.f5103b) + ", isShowingSubstitution=" + this.f5104c + ", layoutCache=" + this.f5105d + ')';
    }
}
