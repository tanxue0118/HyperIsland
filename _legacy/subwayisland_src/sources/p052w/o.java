package p052w;

import C.AbstractC0026n;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f5125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5126c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f5127d = null;

    public o(String str, String str2) {
        this.f5124a = str;
        this.f5125b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return i.a(this.f5124a, oVar.f5124a) && i.a(this.f5125b, oVar.f5125b) && this.f5126c == oVar.f5126c && i.a(this.f5127d, oVar.f5127d);
    }

    public final int hashCode() {
        int iC = AbstractC0026n.c((this.f5125b.hashCode() + (this.f5124a.hashCode() * 31)) * 31, 31, this.f5126c);
        e eVar = this.f5127d;
        return iC + (eVar == null ? 0 : eVar.hashCode());
    }

    public final String toString() {
        return "TextSubstitution(layoutCache=" + this.f5127d + ", isShowingSubstitution=" + this.f5126c + ')';
    }
}
