package p003b;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import v1.a;
import v1.c;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class q implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f2325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f2326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f2327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f2328d;

    public q(c cVar, c cVar2, a aVar, a aVar2) {
        this.f2325a = cVar;
        this.f2326b = cVar2;
        this.f2327c = aVar;
        this.f2328d = aVar2;
    }

    public final void onBackCancelled() {
        this.f2328d.d();
    }

    public final void onBackInvoked() {
        this.f2327c.d();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        i.e(backEvent, "backEvent");
        this.f2326b.j(new b(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        i.e(backEvent, "backEvent");
        this.f2325a.j(new b(backEvent));
    }
}
