package p054x;

import E0.g;
import E0.h;
import E0.j;
import I0.z;
import O.d;
import U.c;
import p000a.a;

/* JADX INFO: renamed from: x.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0339k implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f5309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f5310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f5311c = 0;

    public C0339k(d dVar, A a2) {
        this.f5309a = dVar;
        this.f5310b = a2;
    }

    @Override // I0.z
    public final long a(h hVar, long j2, j jVar, long j3) {
        long j4 = ((c) this.f5310b.f5167a.d()).f1681a;
        if (!a.A(j4)) {
            j4 = this.f5311c;
        }
        this.f5311c = j4;
        return g.b(g.b(p004b0.c.d(hVar.f727a, hVar.f728b), p004b0.c.P(j4)), this.f5309a.a(j3, 0L, jVar));
    }
}
