package p045s0;

import A0.d;
import C.AbstractC0026n;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f4785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4787c;

    public p(d dVar, int i2, int i3) {
        this.f4785a = dVar;
        this.f4786b = i2;
        this.f4787c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f4785a.equals(pVar.f4785a) && this.f4786b == pVar.f4786b && this.f4787c == pVar.f4787c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4787c) + AbstractC0026n.b(this.f4786b, this.f4785a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "ParagraphIntrinsicInfo(intrinsics=" + this.f4785a + ", startIndex=" + this.f4786b + ", endIndex=" + this.f4787c + ')';
    }
}
