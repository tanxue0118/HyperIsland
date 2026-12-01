package p055x0;

import C.AbstractC0026n;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f5381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f5382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f5385e;

    public s(r rVar, l lVar, int i2, int i3, Object obj) {
        this.f5381a = rVar;
        this.f5382b = lVar;
        this.f5383c = i2;
        this.f5384d = i3;
        this.f5385e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return i.a(this.f5381a, sVar.f5381a) && i.a(this.f5382b, sVar.f5382b) && j.a(this.f5383c, sVar.f5383c) && k.a(this.f5384d, sVar.f5384d) && i.a(this.f5385e, sVar.f5385e);
    }

    public final int hashCode() {
        r rVar = this.f5381a;
        int iB = AbstractC0026n.b(this.f5384d, AbstractC0026n.b(this.f5383c, (((rVar == null ? 0 : rVar.hashCode()) * 31) + this.f5382b.f5373d) * 31, 31), 31);
        Object obj = this.f5385e;
        return iB + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TypefaceRequest(fontFamily=");
        sb.append(this.f5381a);
        sb.append(", fontWeight=");
        sb.append(this.f5382b);
        sb.append(", fontStyle=");
        int i2 = this.f5383c;
        if (j.a(i2, 0)) {
            str = "Normal";
        } else {
            str = j.a(i2, 1) ? "Italic" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", fontSynthesis=");
        sb.append((Object) k.b(this.f5384d));
        sb.append(", resourceLoaderCacheKey=");
        sb.append(this.f5385e);
        sb.append(')');
        return sb.toString();
    }
}
