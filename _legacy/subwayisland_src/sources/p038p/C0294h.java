package p038p;

import F1.AbstractC0074v;
import F1.C0059f;
import p028k1.w;
import p044s.b;
import w1.i;

/* JADX INFO: renamed from: p.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0294h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f4294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0059f f4295b;

    public C0294h(b bVar, C0059f c0059f) {
        this.f4294a = bVar;
        this.f4295b = c0059f;
    }

    public final String toString() {
        C0059f c0059f = this.f4295b;
        if (c0059f.f817h.k(AbstractC0074v.f844e) != null) {
            throw new ClassCastException();
        }
        StringBuilder sb = new StringBuilder("Request@");
        int iHashCode = hashCode();
        w.o(16);
        String string = Integer.toString(iHashCode, 16);
        i.d(string, "toString(this, checkRadix(radix))");
        sb.append(string);
        sb.append("(currentBounds()=");
        sb.append(this.f4294a.d());
        sb.append(", continuation=");
        sb.append(c0059f);
        sb.append(')');
        return sb.toString();
    }
}
