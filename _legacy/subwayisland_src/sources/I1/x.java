package I1;

import F1.C0059f;

/* JADX INFO: loaded from: classes.dex */
public final class x extends J1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f1201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0059f f1202b;

    @Override // J1.d
    public final boolean a(J1.b bVar) {
        v vVar = (v) bVar;
        if (this.f1201a >= 0) {
            return false;
        }
        long j2 = vVar.f1194l;
        if (j2 < vVar.f1195m) {
            vVar.f1195m = j2;
        }
        this.f1201a = j2;
        return true;
    }

    @Override // J1.d
    public final p035n1.d[] b(J1.b bVar) {
        long j2 = this.f1201a;
        this.f1201a = -1L;
        this.f1202b = null;
        return ((v) bVar).v(j2);
    }
}
