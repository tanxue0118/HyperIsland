package p058z;

import B.k;
import E0.e;
import V.q;
import com.subwayisland.XposedInit;
import v1.a;
import w1.j;

/* JADX INFO: renamed from: z.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0368j extends j implements a {
    public static final C0368j f = new C0368j(0, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0368j f5652g = new C0368j(0, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0368j f5653h = new C0368j(0, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0368j f5654i = new C0368j(0, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0368j f5655j = new C0368j(0, 4);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0368j f5656k = new C0368j(0, 5);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0368j f5657l = new C0368j(0, 6);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0368j f5658m = new C0368j(0, 7);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C0368j f5659n = new C0368j(0, 8);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C0368j f5660o = new C0368j(0, 9);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C0368j f5661p = new C0368j(0, 10);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C0368j f5662q = new C0368j(0, 11);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5663e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0368j(int i2, int i3) {
        super(i2);
        this.f5663e = i3;
    }

    @Override // v1.a
    public final Object d() {
        switch (this.f5663e) {
            case 0:
                return AbstractC0369k.c(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1);
            case 1:
                return Boolean.TRUE;
            case 2:
                return new q(q.f1770b);
            case 3:
                return Boolean.TRUE;
            case 4:
                return new e(48);
            case 5:
                return Boolean.FALSE;
            case 6:
                return new u();
            case 7:
                return Boolean.FALSE;
            case XposedInit.$stable /* 8 */:
                return new z();
            case 9:
                return new e(0);
            case 10:
                return k.f257a;
            default:
                return new L(null, null, null, null, null, null, null, 32767);
        }
    }
}
