package O;

/* JADX INFO: loaded from: classes.dex */
public final class h extends w1.j implements v1.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f1540e = new h(2);

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        String str = (String) obj;
        m mVar = (m) obj2;
        if (str.length() == 0) {
            return mVar.toString();
        }
        return str + ", " + mVar;
    }
}
