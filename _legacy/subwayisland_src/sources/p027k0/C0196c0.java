package p027k0;

import C.C0033q0;
import F1.AbstractC0071s;
import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;
import p025j1.j;
import p028k1.w;
import p035n1.i;

/* JADX INFO: renamed from: k0.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0196c0 extends AbstractC0071s {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final j f3491p = w.G(Q.f3408l);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C0192a0 f3492q = new C0192a0(0);
    public final Choreographer f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f3493g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3498l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3499m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0033q0 f3501o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f3494h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p028k1.j f3495i = new p028k1.j();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f3496j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f3497k = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ChoreographerFrameCallbackC0194b0 f3500n = new ChoreographerFrameCallbackC0194b0(this);

    public C0196c0(Choreographer choreographer, Handler handler) {
        this.f = choreographer;
        this.f3493g = handler;
        this.f3501o = new C0033q0(choreographer, this);
    }

    public static final void h(C0196c0 c0196c0) {
        Runnable runnable;
        boolean z2;
        do {
            synchronized (c0196c0.f3494h) {
                p028k1.j jVar = c0196c0.f3495i;
                runnable = (Runnable) (jVar.isEmpty() ? null : jVar.removeFirst());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (c0196c0.f3494h) {
                    p028k1.j jVar2 = c0196c0.f3495i;
                    runnable = (Runnable) (jVar2.isEmpty() ? null : jVar2.removeFirst());
                }
            }
            synchronized (c0196c0.f3494h) {
                if (c0196c0.f3495i.isEmpty()) {
                    z2 = false;
                    c0196c0.f3498l = false;
                } else {
                    z2 = true;
                }
            }
        } while (z2);
    }

    @Override // F1.AbstractC0071s
    public final void f(i iVar, Runnable runnable) {
        synchronized (this.f3494h) {
            this.f3495i.addLast(runnable);
            if (!this.f3498l) {
                this.f3498l = true;
                this.f3493g.post(this.f3500n);
                if (!this.f3499m) {
                    this.f3499m = true;
                    this.f.postFrameCallback(this.f3500n);
                }
            }
        }
    }
}
