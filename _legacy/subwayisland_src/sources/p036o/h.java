package p036o;

import E0.j;
import I0.z;
import p004b0.c;
import p033n.AbstractC0274s;

/* JADX INFO: loaded from: classes.dex */
public final class h implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4125a;

    public h(long j2) {
        this.f4125a = j2;
    }

    @Override // I0.z
    public final long a(E0.h hVar, long j2, j jVar, long j3) {
        int i2 = hVar.f727a;
        long j4 = this.f4125a;
        return c.d(AbstractC0274s.c(i2 + ((int) (j4 >> 32)), (int) (j3 >> 32), (int) (j2 >> 32), jVar == j.f732d), AbstractC0274s.c(hVar.f728b + ((int) (j4 & 4294967295L)), (int) (j3 & 4294967295L), (int) (j2 & 4294967295L), true));
    }
}
