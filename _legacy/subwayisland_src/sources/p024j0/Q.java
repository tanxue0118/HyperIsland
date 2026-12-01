package p024j0;

import C.C0043w;
import E.d;
import O.a;
import O.m;
import O.n;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f3136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f3138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f3139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3140e;
    public final /* synthetic */ C0043w f;

    public Q(C0043w c0043w, n nVar, int i2, d dVar, d dVar2, boolean z2) {
        this.f = c0043w;
        this.f3136a = nVar;
        this.f3137b = i2;
        this.f3138c = dVar;
        this.f3139d = dVar2;
        this.f3140e = z2;
    }

    public final boolean a(int i2, int i3) {
        d dVar = this.f3138c;
        int i4 = this.f3137b;
        m mVar = (m) dVar.f706d[i2 + i4];
        m mVar2 = (m) this.f3139d.f706d[i4 + i3];
        S s2 = T.f3141a;
        return i.a(mVar, mVar2) || a.a(mVar, mVar2);
    }
}
