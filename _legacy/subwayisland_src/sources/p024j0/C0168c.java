package p024j0;

import T.j;
import p000a.a;

/* JADX INFO: renamed from: j0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0168c implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0168c f3185a = new C0168c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f3186b;

    @Override // T.j
    public final boolean a() {
        Boolean bool = f3186b;
        if (bool != null) {
            return bool.booleanValue();
        }
        a.U("canFocus is read before it is written");
        throw null;
    }

    @Override // T.j
    public final void c(boolean z2) {
        f3186b = Boolean.valueOf(z2);
    }
}
