package w1;

/* JADX INFO: loaded from: classes.dex */
public abstract class o extends b implements C1.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f5160j;

    public o(Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.f5160j = false;
    }

    public final C1.a c() {
        if (this.f5160j) {
            return this;
        }
        C1.a aVarA = this.f5147d;
        if (aVarA == null) {
            aVarA = a();
            this.f5147d = aVarA;
        }
        return aVarA;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            return b().equals(oVar.b()) && this.f5149g.equals(oVar.f5149g) && this.f5150h.equals(oVar.f5150h) && i.a(this.f5148e, oVar.f5148e);
        }
        if (obj instanceof C1.c) {
            return obj.equals(c());
        }
        return false;
    }

    public final int hashCode() {
        return this.f5150h.hashCode() + ((this.f5149g.hashCode() + (b().hashCode() * 31)) * 31);
    }

    public final String toString() {
        C1.a aVarC = c();
        if (aVarC != this) {
            return aVarC.toString();
        }
        return "property " + this.f5149g + " (Kotlin reflection is not available)";
    }
}
