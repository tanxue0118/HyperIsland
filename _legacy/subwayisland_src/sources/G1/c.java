package G1;

import F1.AbstractC0071s;
import F1.AbstractC0077y;
import F1.C0059f;
import K1.h;
import M1.l;
import java.lang.reflect.InvocationTargetException;
import p035n1.j;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f878d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f879e;
    public final /* synthetic */ AbstractC0071s f;

    public c(C0059f c0059f, d dVar) {
        this.f879e = c0059f;
        this.f = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, InvocationTargetException {
        h hVar;
        switch (this.f878d) {
            case 0:
                ((C0059f) this.f879e).E((d) this.f);
                break;
            default:
                int i2 = 0;
                do {
                    try {
                        this.f879e.run();
                    } catch (Throwable th) {
                        AbstractC0077y.j(th, j.f4096d);
                    }
                    hVar = (h) this.f;
                    Runnable runnableH = hVar.h();
                    if (runnableH != null) {
                        this.f879e = runnableH;
                        i2++;
                    }
                    break;
                } while (i2 < 16);
                l lVar = hVar.f;
                lVar.getClass();
                lVar.f(hVar, this);
                break;
        }
    }

    public c(h hVar, Runnable runnable) {
        this.f = hVar;
        this.f879e = runnable;
    }
}
