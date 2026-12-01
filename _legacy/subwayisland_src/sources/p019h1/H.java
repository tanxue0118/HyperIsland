package p019h1;

import C.C0006d;
import C.r;
import p025j1.l;
import v1.a;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2800d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f2801e;
    public final /* synthetic */ int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f2802g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f2803h;

    public /* synthetic */ H(String str, V v2, a aVar, int i2) {
        this.f2802g = str;
        this.f2803h = v2;
        this.f2801e = aVar;
        this.f = i2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        int i2 = this.f2800d;
        r rVar = (r) obj;
        ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                T.j(this.f2801e, (a) this.f2802g, (a) this.f2803h, rVar, C0006d.O(this.f | 1));
                break;
            default:
                T.l((String) this.f2802g, (V) this.f2803h, this.f2801e, rVar, C0006d.O(this.f | 1));
                break;
        }
        return l.f3281a;
    }

    public /* synthetic */ H(a aVar, a aVar2, a aVar3, int i2) {
        this.f2801e = aVar;
        this.f2802g = aVar2;
        this.f2803h = aVar3;
        this.f = i2;
    }
}
