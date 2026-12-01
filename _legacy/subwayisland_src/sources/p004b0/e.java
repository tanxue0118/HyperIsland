package p004b0;

import O.n;
import android.view.KeyEvent;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class e extends n implements d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public j f2351q;

    /* JADX WARN: Type inference failed for: r1v1, types: [v1.c, w1.j] */
    @Override // p004b0.d
    public final boolean F(KeyEvent keyEvent) {
        ?? r2 = this.f2351q;
        if (r2 != 0) {
            return ((Boolean) r2.j(new b(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // p004b0.d
    public final boolean p(KeyEvent keyEvent) {
        return false;
    }
}
