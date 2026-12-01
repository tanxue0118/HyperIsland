package I;

import D1.e;
import H.c;
import java.util.Iterator;
import p028k1.h;

/* JADX INFO: loaded from: classes.dex */
public final class b extends h implements F.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f1033g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f1034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f1035e;
    public final c f;

    static {
        J.b bVar = J.b.f1209a;
        f1033g = new b(bVar, bVar, c.f);
    }

    public b(Object obj, Object obj2, c cVar) {
        this.f1034d = obj;
        this.f1035e = obj2;
        this.f = cVar;
    }

    @Override // p028k1.a
    public final int a() {
        c cVar = this.f;
        cVar.getClass();
        return cVar.f888e;
    }

    @Override // p028k1.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new e(this.f1034d, this.f);
    }
}
