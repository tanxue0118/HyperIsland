package p018h0;

import p028k1.w;
import v1.e;
import w1.g;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a extends g implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f2738l = new a(2, w.class, "min", "min(II)I", 1);

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return Integer.valueOf(Math.min(((Number) obj).intValue(), ((Number) obj2).intValue()));
    }
}
