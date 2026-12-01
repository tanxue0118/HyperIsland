package J0;

/* JADX INFO: loaded from: classes.dex */
public final class e extends p000a.a {
    @Override // p000a.a
    public final void H(f fVar, f fVar2) {
        fVar.f1222b = fVar2;
    }

    @Override // p000a.a
    public final void I(f fVar, Thread thread) {
        fVar.f1221a = thread;
    }

    @Override // p000a.a
    public final boolean g(g gVar, c cVar) {
        c cVar2 = c.f1213b;
        synchronized (gVar) {
            try {
                if (gVar.f1227b != cVar) {
                    return false;
                }
                gVar.f1227b = cVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000a.a
    public final boolean h(g gVar, Object obj, Object obj2) {
        synchronized (gVar) {
            try {
                if (gVar.f1226a != obj) {
                    return false;
                }
                gVar.f1226a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000a.a
    public final boolean i(g gVar, f fVar, f fVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f1228c != fVar) {
                    return false;
                }
                gVar.f1228c = fVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
