package p019h1;

import C.r;
import p000a.a;
import p025j1.l;
import p042r.E;
import p058z.G;
import v1.f;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class K implements f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f2810d;

    public K(boolean z2) {
        this.f2810d = z2;
    }

    @Override // v1.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        r rVar = (r) obj2;
        int iIntValue = ((Number) obj3).intValue();
        i.e((E) obj, "$this$Button");
        if ((iIntValue & 17) == 16 && rVar.y()) {
            rVar.L();
        } else {
            G.b(this.f2810d ? "管理通知使用权" : "去开启通知使用权", null, 0L, a.w(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar, 3072, 0, 131062);
        }
        return l.f3281a;
    }
}
