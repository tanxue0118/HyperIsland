package p019h1;

import C.r;
import androidx.compose.foundation.layout.b;
import p000a.a;
import p025j1.l;
import p045s0.F;
import p058z.AbstractC0369k;
import p058z.C0367i;
import p058z.G;
import p058z.L;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class M implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f2814e;

    public /* synthetic */ M(String str, int i2) {
        this.f2813d = i2;
        this.f2814e = str;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        switch (this.f2813d) {
            case 0:
                r rVar = (r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.y()) {
                    rVar.L();
                } else {
                    F f = ((L) rVar.k(p058z.M.f5581a)).f5577l;
                    G.b(this.f2814e, b.b(16), ((C0367i) rVar.k(AbstractC0369k.f5664a)).f5644s, 0L, null, null, null, 0L, null, null, a.w(19), 0, false, 0, 0, null, f, rVar, 48, 6, 64504);
                }
                break;
            default:
                r rVar2 = (r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.y()) {
                    rVar2.L();
                } else {
                    G.b(this.f2814e, null, ((C0367i) rVar2.k(AbstractC0369k.f5664a)).f5644s, 0L, null, null, null, 0L, null, null, a.w(19), 0, false, 0, 0, null, ((L) rVar2.k(p058z.M.f5581a)).f5577l, rVar2, 0, 6, 64506);
                }
                break;
        }
        return l.f3281a;
    }
}
