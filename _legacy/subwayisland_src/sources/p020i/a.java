package p020i;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f2900h = new HashMap();

    @Override // p020i.f
    public final c a(Object obj) {
        return (c) this.f2900h.get(obj);
    }

    @Override // p020i.f
    public final Object b(Object obj) {
        Object objB = super.b(obj);
        this.f2900h.remove(obj);
        return objB;
    }
}
