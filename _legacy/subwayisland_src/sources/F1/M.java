package F1;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public abstract class M extends AbstractC0071s {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f783i = 0;
    public long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p028k1.j f785h;

    public abstract void A();

    public final void h(boolean z2) {
        long j2 = this.f - (z2 ? 4294967296L : 1L);
        this.f = j2;
        if (j2 <= 0 && this.f784g) {
            A();
        }
    }

    public final void q(D d2) {
        p028k1.j jVar = this.f785h;
        if (jVar == null) {
            jVar = new p028k1.j();
            this.f785h = jVar;
        }
        jVar.addLast(d2);
    }

    public abstract Thread r();

    public final void u(boolean z2) {
        this.f = (z2 ? 4294967296L : 1L) + this.f;
        if (z2) {
            return;
        }
        this.f784g = true;
    }

    public final boolean w() {
        return this.f >= 4294967296L;
    }

    public abstract long x();

    public final boolean y() throws IllegalAccessException, InvocationTargetException {
        p028k1.j jVar = this.f785h;
        if (jVar == null) {
            return false;
        }
        D d2 = (D) (jVar.isEmpty() ? null : jVar.removeFirst());
        if (d2 == null) {
            return false;
        }
        d2.run();
        return true;
    }

    public void z(long j2, J j3) {
        RunnableC0078z.f854m.E(j2, j3);
    }
}
