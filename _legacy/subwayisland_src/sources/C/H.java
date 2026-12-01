package C;

import F1.C0059f;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class H implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f327d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0059f f328e;
    public final /* synthetic */ v1.c f;

    public H(C0059f c0059f, C0033q0 c0033q0, v1.c cVar) {
        this.f328e = c0059f;
        this.f = cVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j2) throws IllegalAccessException, InvocationTargetException {
        Object objK;
        Object objK2;
        C0059f c0059f = this.f328e;
        v1.c cVar = this.f;
        switch (this.f327d) {
            case 0:
                I i2 = I.f329d;
                try {
                    objK2 = cVar.j(Long.valueOf(j2));
                } catch (Throwable th) {
                    objK2 = p000a.a.k(th);
                }
                c0059f.e(objK2);
                break;
            default:
                try {
                    objK = cVar.j(Long.valueOf(j2));
                } catch (Throwable th2) {
                    objK = p000a.a.k(th2);
                }
                c0059f.e(objK);
                break;
        }
    }

    public H(C0059f c0059f, v1.c cVar) {
        this.f328e = c0059f;
        this.f = cVar;
    }
}
