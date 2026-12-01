package p019h1;

import C.C0006d;
import C.r;
import p022i1.b;
import p025j1.c;
import p025j1.l;
import v1.a;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f2805e;
    public final /* synthetic */ int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f2806g;

    public /* synthetic */ I(boolean z2, c cVar, int i2, int i3) {
        this.f2804d = i3;
        this.f2805e = z2;
        this.f2806g = cVar;
        this.f = i2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        r rVar = (r) obj;
        Integer num = (Integer) obj2;
        switch (this.f2804d) {
            case 0:
                num.intValue();
                T.a(this.f2805e, (a) this.f2806g, rVar, C0006d.O(this.f | 1));
                break;
            default:
                num.getClass();
                int iO = C0006d.O(this.f | 1);
                b.a(this.f2805e, (K.a) this.f2806g, rVar, iO);
                break;
        }
        return l.f3281a;
    }
}
