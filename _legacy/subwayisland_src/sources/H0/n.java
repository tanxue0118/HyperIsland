package H0;

import F1.C0068o;
import p024j0.C0190z;

/* JADX INFO: loaded from: classes.dex */
public final class n extends w1.j implements v1.e {
    public static final n f = new n(2, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final n f964g = new n(2, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final n f965h = new n(2, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final n f966i = new n(2, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final n f967j = new n(2, 4);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final n f968k = new n(2, 5);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final n f969l = new n(2, 6);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f970e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(int i2, int i3) {
        super(i2);
        this.f970e = i3;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        int i2;
        switch (this.f970e) {
            case 0:
                androidx.compose.ui.viewinterop.a.c((C0190z) obj).setUpdateBlock((v1.c) obj2);
                return p025j1.l.f3281a;
            case 1:
                androidx.compose.ui.viewinterop.a.c((C0190z) obj).setReleaseBlock((v1.c) obj2);
                return p025j1.l.f3281a;
            case 2:
                androidx.compose.ui.viewinterop.a.c((C0190z) obj).setModifier((O.o) obj2);
                return p025j1.l.f3281a;
            case 3:
                androidx.compose.ui.viewinterop.a.c((C0190z) obj).setDensity((E0.b) obj2);
                return p025j1.l.f3281a;
            case 4:
                androidx.compose.ui.viewinterop.a.c((C0190z) obj).setLifecycleOwner((androidx.lifecycle.t) obj2);
                return p025j1.l.f3281a;
            case 5:
                androidx.compose.ui.viewinterop.a.c((C0190z) obj).setSavedStateRegistryOwner((p005b1.f) obj2);
                return p025j1.l.f3281a;
            default:
                t tVarC = androidx.compose.ui.viewinterop.a.c((C0190z) obj);
                int iOrdinal = ((E0.j) obj2).ordinal();
                if (iOrdinal != 0) {
                    i2 = 1;
                    if (iOrdinal != 1) {
                        throw new C0068o();
                    }
                } else {
                    i2 = 0;
                }
                tVarC.setLayoutDirection(i2);
                return p025j1.l.f3281a;
        }
    }
}
