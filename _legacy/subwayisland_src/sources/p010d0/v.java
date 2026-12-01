package p010d0;

import H0.d;
import M.x;
import O.m;
import v1.c;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class v implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f2485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x f2486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x f2488d;

    public v() {
        x xVar = new x();
        xVar.f1455c = this;
        xVar.f1453a = 1;
        this.f2488d = xVar;
    }

    public final c e() {
        d dVar = this.f2485a;
        if (dVar != null) {
            return dVar;
        }
        i.i("onTouchEvent");
        throw null;
    }
}
