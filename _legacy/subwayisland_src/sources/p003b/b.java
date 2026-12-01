package p003b;

import android.window.BackEvent;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f2278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2279d;

    public b(BackEvent backEvent) {
        i.e(backEvent, "backEvent");
        a aVar = a.f2275a;
        float fD = aVar.d(backEvent);
        float fE = aVar.e(backEvent);
        float fB = aVar.b(backEvent);
        int iC = aVar.c(backEvent);
        this.f2276a = fD;
        this.f2277b = fE;
        this.f2278c = fB;
        this.f2279d = iC;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.f2276a + ", touchY=" + this.f2277b + ", progress=" + this.f2278c + ", swipeEdge=" + this.f2279d + '}';
    }
}
