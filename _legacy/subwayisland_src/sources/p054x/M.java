package p054x;

import p000a.a;
import p030m.C0254m;
import v1.c;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class M extends j implements c {
    public static final M f = new M(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final M f5210g = new M(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final M f5211h = new M(1, 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5212e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ M(int i2, int i3) {
        super(i2);
        this.f5212e = i3;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f5212e) {
            case 0:
                long j2 = ((U.c) obj).f1681a;
                return a.A(j2) ? new C0254m(U.c.d(j2), U.c.e(j2)) : P.f5220a;
            case 1:
                C0254m c0254m = (C0254m) obj;
                return new U.c(a.b(c0254m.f3833a, c0254m.f3834b));
            default:
                return new d0(((Number) obj).longValue());
        }
    }
}
