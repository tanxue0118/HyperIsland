package p019h1;

import C.C0006d;
import C.r;
import p025j1.l;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f2797e;
    public final /* synthetic */ int f;

    public /* synthetic */ F(int i2, int i3, String str) {
        this.f2796d = i3;
        this.f2797e = str;
        this.f = i2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        int i2 = this.f2796d;
        r rVar = (r) obj;
        ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                T.b(this.f2797e, rVar, C0006d.O(this.f | 1));
                break;
            default:
                T.i(this.f2797e, rVar, C0006d.O(this.f | 1));
                break;
        }
        return l.f3281a;
    }
}
