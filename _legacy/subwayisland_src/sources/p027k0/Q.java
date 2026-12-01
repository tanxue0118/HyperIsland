package p027k0;

import F1.AbstractC0077y;
import F1.E;
import K1.n;
import M1.d;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import com.subwayisland.XposedInit;
import p033n.AbstractC0274s;
import v1.a;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends j implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3423e;
    public static final Q f = new Q(0, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Q f3403g = new Q(0, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Q f3404h = new Q(0, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Q f3405i = new Q(0, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Q f3406j = new Q(0, 4);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Q f3407k = new Q(0, 5);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Q f3408l = new Q(0, 6);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Q f3409m = new Q(0, 7);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Q f3410n = new Q(0, 8);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Q f3411o = new Q(0, 9);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Q f3412p = new Q(0, 10);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Q f3413q = new Q(0, 11);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Q f3414r = new Q(0, 12);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Q f3415s = new Q(0, 13);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Q f3416t = new Q(0, 14);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Q f3417u = new Q(0, 15);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Q f3418v = new Q(0, 16);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Q f3419w = new Q(0, 17);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Q f3420x = new Q(0, 18);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Q f3421y = new Q(0, 19);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Q f3422z = new Q(0, 20);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final Q f3397A = new Q(0, 21);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final Q f3398B = new Q(0, 22);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final Q f3399C = new Q(0, 23);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final Q f3400D = new Q(0, 24);

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final Q f3401E = new Q(0, 25);

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final Q f3402F = new Q(0, 26);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Q(int i2, int i3) {
        super(i2);
        this.f3423e = i3;
    }

    @Override // v1.a
    public final Object d() {
        Choreographer choreographer;
        switch (this.f3423e) {
            case 0:
                X.b("LocalConfiguration");
                throw null;
            case 1:
                X.b("LocalContext");
                throw null;
            case 2:
                X.b("LocalImageVectorCache");
                throw null;
            case 3:
                X.b("LocalResourceIdCache");
                throw null;
            case 4:
                X.b("LocalSavedStateRegistryOwner");
                throw null;
            case 5:
                X.b("LocalView");
                throw null;
            case 6:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    d dVar = E.f771a;
                    choreographer = (Choreographer) AbstractC0077y.r(n.f1331a, new Z(2, null));
                }
                C0196c0 c0196c0 = new C0196c0(choreographer, Handler.createAsync(Looper.getMainLooper()));
                return AbstractC0274s.k(c0196c0, c0196c0.f3501o);
            case 7:
            case XposedInit.$stable /* 8 */:
                return null;
            case 9:
                AbstractC0214l0.b("LocalAutofillTree");
                throw null;
            case 10:
                AbstractC0214l0.b("LocalClipboardManager");
                throw null;
            case 11:
                AbstractC0214l0.b("LocalDensity");
                throw null;
            case 12:
                AbstractC0214l0.b("LocalFocusManager");
                throw null;
            case 13:
                AbstractC0214l0.b("LocalFontFamilyResolver");
                throw null;
            case 14:
                AbstractC0214l0.b("LocalFontLoader");
                throw null;
            case 15:
                AbstractC0214l0.b("LocalGraphicsContext");
                throw null;
            case 16:
                AbstractC0214l0.b("LocalHapticFeedback");
                throw null;
            case 17:
                AbstractC0214l0.b("LocalInputManager");
                throw null;
            case 18:
                AbstractC0214l0.b("LocalLayoutDirection");
                throw null;
            case 19:
                return null;
            case 20:
                return Boolean.FALSE;
            case 21:
            case 22:
                return null;
            case 23:
                AbstractC0214l0.b("LocalTextToolbar");
                throw null;
            case 24:
                AbstractC0214l0.b("LocalUriHandler");
                throw null;
            case 25:
                AbstractC0214l0.b("LocalViewConfiguration");
                throw null;
            default:
                AbstractC0214l0.b("LocalWindowInfo");
                throw null;
        }
    }
}
