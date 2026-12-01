package w1;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends b implements f, C1.a, p025j1.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f5155j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5156k;

    public g(int i2, Class cls, String str, String str2, int i3) {
        this(i2, a.f5146d, cls, str, str2, i3);
    }

    @Override // w1.b
    public final C1.a a() {
        u.f5166a.getClass();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object] */
    public final boolean equals(Object obj) {
        ?? r4;
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            return this.f5149g.equals(gVar.f5149g) && this.f5150h.equals(gVar.f5150h) && this.f5156k == gVar.f5156k && this.f5155j == gVar.f5155j && i.a(this.f5148e, gVar.f5148e) && b().equals(gVar.b());
        }
        if (!(obj instanceof g)) {
            return false;
        }
        C1.a aVar = this.f5147d;
        if (aVar == null) {
            a();
            this.f5147d = this;
            this = this;
        } else {
            r4 = aVar;
        }
        return obj.equals(r4);
    }

    public final int hashCode() {
        b();
        return this.f5150h.hashCode() + ((this.f5149g.hashCode() + (b().hashCode() * 31)) * 31);
    }

    @Override // w1.f
    public final int i() {
        return this.f5155j;
    }

    public final String toString() {
        C1.a aVar = this.f5147d;
        if (aVar == null) {
            a();
            this.f5147d = this;
            aVar = this;
        }
        if (aVar != this) {
            return aVar.toString();
        }
        String str = this.f5149g;
        if ("<init>".equals(str)) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + str + " (Kotlin reflection is not available)";
    }

    public g(int i2, Object obj, Class cls, String str, String str2, int i3) {
        super(obj, cls, str, str2, (i3 & 1) == 1);
        this.f5155j = i2;
        this.f5156k = 0;
    }
}
