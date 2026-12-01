package p038p;

import C.C0006d;
import C.InterfaceC0038t0;
import C.Y0;
import android.content.Context;
import p010d0.q;
import p010d0.s;
import p027k0.X;
import v1.c;
import w1.j;

/* JADX INFO: renamed from: p.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0290e extends j implements c {
    public static final C0290e f = new C0290e(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0290e f4280g = new C0290e(1, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4281e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0290e(int i2, int i3) {
        super(i2);
        this.f4281e = i3;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f4281e) {
            case 0:
                InterfaceC0038t0 interfaceC0038t0 = (InterfaceC0038t0) obj;
                Y0 y1 = X.f3447b;
                interfaceC0038t0.getClass();
                if (((Context) C0006d.F(interfaceC0038t0, y1)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    return AbstractC0293g.f4289b;
                }
                InterfaceC0288d.f4276a.getClass();
                return C0286c.f4273c;
            default:
                return Boolean.valueOf(!q.e(((s) obj).f2467i, 2));
        }
    }
}
