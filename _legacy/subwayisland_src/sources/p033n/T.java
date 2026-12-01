package p033n;

import v1.a;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class T extends j implements a {
    public static final T f = new T(0, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final T f3918g = new T(0, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3919e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ T(int i2, int i3) {
        super(i2);
        this.f3919e = i3;
    }

    @Override // v1.a
    public final Object d() {
        switch (this.f3919e) {
            case 0:
                return E.f3885a;
            default:
                return new f0();
        }
    }
}
