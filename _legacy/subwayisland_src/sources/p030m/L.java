package p030m;

import E0.e;
import v1.c;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class L extends j implements c {
    public static final L f = new L(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final L f3780g = new L(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final L f3781h = new L(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final L f3782i = new L(1, 3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3783e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ L(int i2, int i3) {
        super(i2);
        this.f3783e = i3;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f3783e) {
            case 0:
                return new C0253l(((e) obj).f723d);
            case 1:
                return new e(((C0253l) obj).f3832a);
            case 2:
                return new C0253l(((Number) obj).floatValue());
            default:
                return Float.valueOf(((C0253l) obj).f3832a);
        }
    }
}
