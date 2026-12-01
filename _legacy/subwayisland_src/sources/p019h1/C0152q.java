package p019h1;

import C.C0006d;
import C.r;
import K.a;
import O.o;
import p025j1.l;
import v1.e;

/* JADX INFO: renamed from: h1.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0152q implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2876e;
    public final /* synthetic */ int f;

    public /* synthetic */ C0152q(int i2, int i3, Object obj) {
        this.f2875d = i3;
        this.f2876e = obj;
        this.f = i2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        int i2 = this.f2875d;
        r rVar = (r) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                AbstractC0142g.a((a) this.f2876e, rVar, C0006d.O(this.f | 1));
                break;
            case 1:
                T.h((a) this.f2876e, rVar, C0006d.O(this.f | 1));
                break;
            default:
                AbstractC0142g.d((o) this.f2876e, rVar, C0006d.O(this.f | 1));
                break;
        }
        return l.f3281a;
    }
}
