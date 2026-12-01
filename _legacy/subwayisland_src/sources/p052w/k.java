package p052w;

import p018h0.j;
import p024j0.X;
import p045s0.C;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f5099c = new k(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f5100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f5101b;

    public k(j jVar, C c2) {
        this.f5100a = jVar;
        this.f5101b = c2;
    }

    public static k a(k kVar, X x2, C c2, int i2) {
        j jVar = x2;
        if ((i2 & 1) != 0) {
            jVar = kVar.f5100a;
        }
        if ((i2 & 2) != 0) {
            c2 = kVar.f5101b;
        }
        kVar.getClass();
        return new k(jVar, c2);
    }
}
