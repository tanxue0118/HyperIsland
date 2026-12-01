package p019h1;

import C.C0006d;
import C.r;
import p025j1.l;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2799e;

    public /* synthetic */ G(int i2, int i3) {
        this.f2798d = i3;
        this.f2799e = i2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        r rVar = (r) obj;
        Integer num = (Integer) obj2;
        switch (this.f2798d) {
            case 0:
                num.intValue();
                T.m(C0006d.O(this.f2799e | 1), rVar);
                break;
            case 1:
                num.getClass();
                T.d(C0006d.O(this.f2799e | 1), rVar);
                break;
            case 2:
                num.intValue();
                T.c(C0006d.O(this.f2799e | 1), rVar);
                break;
            default:
                num.getClass();
                T.e(C0006d.O(this.f2799e | 1), rVar);
                break;
        }
        return l.f3281a;
    }
}
