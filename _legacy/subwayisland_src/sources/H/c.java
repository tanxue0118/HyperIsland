package H;

/* JADX INFO: loaded from: classes.dex */
public class c extends p028k1.f {
    public static final c f = new c(n.f904e, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f888e;

    public c(n nVar, int i2) {
        this.f887d = nVar;
        this.f888e = i2;
    }

    public final c a(Object obj, I.a aVar) {
        m mVarU = this.f887d.u(obj != null ? obj.hashCode() : 0, 0, obj, aVar);
        return mVarU == null ? this : new c((n) mVarU.f903b, this.f888e + mVarU.f902a);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f887d.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f887d.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }
}
