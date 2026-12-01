package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f2235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p005b1.e f2236b;

    public L(Application application, p005b1.f fVar, Bundle bundle) {
        w1.i.e(fVar, "owner");
        p003b.l lVar = (p003b.l) fVar;
        this.f2236b = (p005b1.e) lVar.f2304g.f1672c;
        this.f2235a = lVar.f2302d;
        if (application == null) {
            new M(null);
            return;
        }
        if (M.f2237a == null) {
            M.f2237a = new M(application);
        }
        w1.i.b(M.f2237a);
    }
}
