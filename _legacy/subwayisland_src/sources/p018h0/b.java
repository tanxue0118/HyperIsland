package p018h0;

import p028k1.w;
import v1.e;
import w1.g;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b extends g implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b f2739l = new b(2, w.class, "max", "max(II)I", 1);

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return Integer.valueOf(Math.max(((Number) obj).intValue(), ((Number) obj2).intValue()));
    }
}
