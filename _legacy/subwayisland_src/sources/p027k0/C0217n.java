package p027k0;

import p024j0.C0190z;
import p025j1.l;
import p041q0.h;
import p041q0.o;
import v1.c;
import w1.j;

/* JADX INFO: renamed from: k0.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0217n extends j implements c {
    public static final C0217n f = new C0217n(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0217n f3559g = new C0217n(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0217n f3560h = new C0217n(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0217n f3561i = new C0217n(1, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0217n f3562j = new C0217n(1, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3563e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0217n(int i2, int i3) {
        super(i2);
        this.f3563e = i3;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    @Override // v1.c
    public final Object j(Object obj) {
        boolean z2;
        switch (this.f3563e) {
            case 0:
                return l.f3281a;
            case 1:
                return Boolean.TRUE;
            case 2:
                return Boolean.FALSE;
            case 3:
                h hVarN = ((C0190z) obj).n();
                if (hVarN != null) {
                    if (hVarN.f4543e) {
                        z2 = hVarN.f4542d.containsKey(o.f4591w);
                    }
                }
                return Boolean.valueOf(z2);
            default:
                return Boolean.valueOf(P.g(obj));
        }
    }
}
