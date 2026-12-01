package K;

import C.AbstractC0040u0;
import C.InterfaceC0038t0;
import C.a1;
import H.n;

/* JADX INFO: loaded from: classes.dex */
public final class d extends H.c implements InterfaceC0038t0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f1294g = new d(n.f904e, 0);

    @Override // H.c, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC0040u0) {
            return super.containsKey((AbstractC0040u0) obj);
        }
        return false;
    }

    @Override // p028k1.f, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof a1) {
            return super.containsValue((a1) obj);
        }
        return false;
    }

    @Override // H.c, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof AbstractC0040u0) {
            return (a1) super.get((AbstractC0040u0) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof AbstractC0040u0) ? obj2 : (a1) super.getOrDefault((AbstractC0040u0) obj, (a1) obj2);
    }
}
