package p042r;

import E0.a;
import java.util.List;
import p018h0.n;
import p018h0.o;
import p018h0.p;
import p028k1.u;

/* JADX INFO: loaded from: classes.dex */
public final class l implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f4636b = new l(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f4637c = new l(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4638a;

    public /* synthetic */ l(int i2) {
        this.f4638a = i2;
    }

    @Override // p018h0.n
    public final o e(p pVar, List list, long j2) {
        switch (this.f4638a) {
            case 0:
                return pVar.b0(a.j(j2), a.i(j2), u.f3713d, k.f);
            default:
                return pVar.b0(a.f(j2) ? a.h(j2) : 0, a.e(j2) ? a.g(j2) : 0, u.f3713d, k.f4634h);
        }
    }
}
